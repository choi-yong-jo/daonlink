package com.exam.pjt.core.config.was.filter.wrapper;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.http.MediaType;

import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.logs.LogUtils;

import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RequestWrapper extends HttpServletRequestWrapper {

    private Map<String, String[]> rsMap = null;
    private String sBody = "";

    public RequestWrapper(HttpServletRequest request) {
        super(request);
        init();
    }


    /**
     * 요청된 Parameter 값 확인 및 Log 출력
     */
    @SuppressWarnings({ "unchecked", "static-access", "unlikely-arg-type" })
    public void init()
    {
        String sOperation = LogUtils.getOperation( RequestWrapper.class , "init");

        // Content type 정보 추출
        String sContextType = ConvertUtils.toStr( super.getContentType() );

        try {

            // application/json
            if( sContextType.startsWith( MediaType.APPLICATION_JSON_VALUE ) )
            {
                sBody = ConvertUtils.convertToString( super.getInputStream() );
                String sLogJson = LogUtils.getJsonLog( sBody );

                log.info("request parameters " + sContextType + " : \n" + sLogJson );
            }
            else if( sContextType.startsWith( MediaType.APPLICATION_FORM_URLENCODED_VALUE ) )	// application/x-www-form-urlencoded
            {

                if( rsMap == null )
                {
                    Map<String, String[]> mTemp = new LinkedHashMap<String, String[]>();

                    Enumeration<String> cEnumeration = super.getParameterNames();

                    JSONObject json = new JSONObject();
                    while (cEnumeration.hasMoreElements())
                    {
                        String sKey = String.valueOf( cEnumeration.nextElement() );
                        String[] sValue = super.getParameterValues( sKey );

//                        for( int i=0; i<sValue.length; i++ )
//                        {
//                            log.info(sOperation + "sValue["+sValue[i]+"]");
//                            sValue[i] = HtmlUtils.htmlEscape( sValue[i] );
//                        }

                        if( sValue.length == 1 )
                        {
                            json.put( sKey , sValue[0]);
                        }
                        else
                        {
                            JSONArray jsonArray = new JSONArray();
                            for( String sStr : sValue )
                            {
                                jsonArray.add( sStr );
                            }
                            json.put( sKey , jsonArray );
                        }

                        mTemp.put( sKey , sValue );
                    }

                    rsMap =  Collections.unmodifiableMap( mTemp );
                    sBody = new JSONObject().toJSONString( rsMap );

                    String sLogJson = LogUtils.getJsonLog( json.toJSONString() );
                    log.info("request parameters : \n" + sLogJson );
                }
            }
        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
        }
    }


    @Override
    public ServletInputStream getInputStream() throws IOException {
        final ByteArrayInputStream bais = new ByteArrayInputStream( this.sBody.getBytes() );
        ServletInputStream sis = new ServletInputStream() {
            @Override
            public int read() throws IOException {
                return bais.read();
            }

            @Override
            public boolean isFinished() {
                return false;
            }

            @Override
            public boolean isReady() {
                return false;
            }

            @Override
            public void setReadListener(ReadListener listener) {
            }
        };

        return sis;
    }

    @Override
    public BufferedReader getReader() throws IOException {
        return new BufferedReader( new InputStreamReader( this.getInputStream() ) );
    }

    @Override
    public Map<String, String[]> getParameterMap() {
        return rsMap;
    }

    @Override
    public Enumeration<String> getParameterNames() {

        List<String> cList = new ArrayList<String>();

        Set<String> cSet = rsMap.keySet();
        Iterator<String> cIterator = cSet.iterator();
        while ( cIterator.hasNext() ) {
            String sKey = cIterator.next();
            cList.add( sKey );
        }

        return Collections.enumeration( cList );
    }

    /**
     * @create 2024.10.17
     * @description HttpServletRequest getParameter
     * @history
     * 2024.10.17 | kys | 최초작성
     */
    @Override
    public String getParameter( String sName ) {

        // if( StringUtils.isNull( rsMap ) ) return null;

        String[] sValues =  rsMap.get( sName );
        return sValues != null && sValues.length > 0 ? sValues[0] : null;
    }

    @Override
    public String[] getParameterValues(String sName) {

        if (this.rsMap == null) {
            return super.getParameterValues(sName);  // 또는 새로운 Map 초기화
        }
        Object value = this.rsMap.get(sName);
        if (value == null) {
            return null;
        }
        if (value instanceof String[]) {
            return (String[]) value;
        }
        if (value instanceof String) {
            return new String[] {(String) value};
        }
        return null;

    }

}
