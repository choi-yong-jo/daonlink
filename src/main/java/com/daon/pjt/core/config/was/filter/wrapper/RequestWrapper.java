package com.daon.pjt.core.config.was.filter.wrapper;

import com.daon.pjt.biz.common.jwt.BizJwtToken;
import com.daon.pjt.biz.common.jwt.dto.BizJwtTokenDTO;
import com.daon.pjt.biz.common.jwt.impl.BizJwtTokenImpl;
import com.daon.pjt.core.config.security.constant.SecurityConst;
import com.daon.pjt.core.utils.ConvertUtils;
import com.daon.pjt.core.utils.JwtUtils;
import com.daon.pjt.core.utils.RequestUtils;
import com.daon.pjt.core.utils.StringUtils;
import com.daon.pjt.core.utils.logs.LogUtils;
import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.text.StringEscapeUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.http.MediaType;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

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
        String sContextType = StringUtils.toStr( super.getContentType() );

        LogUtils.info( sOperation,"sContextType", sContextType);

        try {
            BizJwtToken cBizJwtToken = new BizJwtTokenImpl();
            BizJwtTokenDTO cBizJwtTokenDTO = cBizJwtToken.getRefreshTokenHeader( (HttpServletRequest) super.getRequest() );

            String sUserAgent = RequestUtils.getUserAgent( (HttpServletRequest) super.getRequest() );
            String sClientIp = RequestUtils.getClientIp( (HttpServletRequest) super.getRequest() );

            String sAuthorization = ((HttpServletRequest) super.getRequest()).getHeader(SecurityConst.AUTHORIZATION);
            String sToken = JwtUtils.reserveToken( (HttpServletRequest) super.getRequest() );

            // application/json
            if( sContextType.startsWith( MediaType.APPLICATION_JSON_VALUE ) )
            {
                String sInputStream = ConvertUtils.convertToString( super.getInputStream() );
                JSONObject json = new JSONObject();
                LogUtils.info( sOperation,"sInputStream not null", StringUtils.isNotNull( sInputStream ));
                if( StringUtils.isNotNull( sInputStream ))
                {
                    json = (JSONObject) new JSONParser().parse( sInputStream );
                    LogUtils.info( sOperation,"InputStream to Json", json.toJSONString());
                }

                if( cBizJwtTokenDTO != null )
                {
                    json.put("hdrAdminUuid", cBizJwtTokenDTO.getAdminUuid());
                    json.put("hdrAdminLoginId", cBizJwtTokenDTO.getAdminLoginId());
                    json.put("hdrAdminNm", cBizJwtTokenDTO.getAdminNm());
                }

                json.put("hdrUserAgent", sUserAgent);
                json.put("hdrClientIp", sClientIp);
                json.put("hdrAuthorization", sAuthorization);
                json.put("hdrAccessToken", sToken);

                //String sXSS = ConvertUtils.escapeHtmlToJson( json.toJSONString() );
                sBody = json.toJSONString();
                String sLogJson = LogUtils.getJsonLog( json.toJSONString() );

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
                        String sKey = StringUtils.toStr( cEnumeration.nextElement() );
                        String[] sValue = super.getParameterValues( sKey );

//                        if( sValue.length == 1 )
//                        {
//                            json.put( sKey , sValue[0]);
//                        }
//                        else
//                        {
//                            JSONArray jsonArray = new JSONArray();
//                            for( String sStr : sValue )
//                            {
//                                jsonArray.add( sStr );
//                            }
//                            json.put( sKey , jsonArray );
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

                    String sJsonMap = new JSONObject().toJSONString(rsMap);
                    json = (JSONObject) new JSONParser().parse( sJsonMap );

                    if( cBizJwtTokenDTO != null )
                    {
                        json.put("hdrAdminUuid", cBizJwtTokenDTO.getAdminUuid());
                        json.put("hdrAdminLoginId", cBizJwtTokenDTO.getAdminLoginId());
                        json.put("hdrAdminNm", cBizJwtTokenDTO.getAdminNm());
                    }

                    json.put("hdrUserAgent", sUserAgent);
                    json.put("hdrClientIp", sClientIp);
                    json.put("hdrAuthorization", sAuthorization);
                    json.put("hdrAccessToken", sToken);

                    sBody = json.toJSONString();
                    String sLogJson = LogUtils.getJsonLog( sBody );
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
        if( StringUtils.isNull( rsMap ) ){
            rsMap = new HashMap<>();
        }

        return rsMap;
    }

    @Override
    public Enumeration<String> getParameterNames() {

        List<String> cList = new ArrayList<String>();

        Set<String> cSet = rsMap.keySet();
        Iterator<String> cIterator = cSet.iterator();
        while ( cIterator.hasNext() ) {
            String sKey = StringEscapeUtils.escapeJava( cIterator.next() );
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

        if( StringUtils.isNull( rsMap ) ) return null;

        String[] sValues =  rsMap.get( sName );
        return sValues != null && sValues.length > 0 ? StringEscapeUtils.escapeJava( sValues[0] ) : null;
    }

    @Override
    public String[] getParameterValues(String sName) {
        return rsMap.get( sName );
    }

}
