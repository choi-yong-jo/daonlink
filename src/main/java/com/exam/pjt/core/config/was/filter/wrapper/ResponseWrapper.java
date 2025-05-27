package com.exam.pjt.core.config.was.filter.wrapper;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import com.exam.pjt.core.config.was.filter.utils.ResponseServletOutputStream;
import com.exam.pjt.core.utils.logs.LogUtils;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ResponseWrapper extends HttpServletResponseWrapper{

    public ByteArrayOutputStream cByteArrayOutputStream;
    public ResponseServletOutputStream cResponseServletOutputStream;

    public ResponseWrapper(HttpServletResponse response) {
        super(response);
        cByteArrayOutputStream = new ByteArrayOutputStream();
    }

    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        if (cResponseServletOutputStream == null) {
            cResponseServletOutputStream = new ResponseServletOutputStream(cByteArrayOutputStream);
        }
        return cResponseServletOutputStream;
    }

    // 가로챈 Response Body Get
    public String getDataStreamToString() {
        return new String( cByteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
    }

    public void init()
    {
        String sOperation = LogUtils.getOperation( ResponseWrapper.class , "init");
//        log.info( sOperation + "START" );


//        DataOutputStream cDataOutputStream = null;
//        ByteArrayOutputStream cByteArrayOutputStream = null;
//        try {
//
//            cDataOutputStream = new DataOutputStream( super.getOutputStream() );
//
//            cByteArrayOutputStream =  new ByteArrayOutputStream( );
//
//            cByteArrayOutputStream.writeTo( cDataOutputStream );
//
//            log.info( sOperation + getDataStreamToString() );
//
//        } catch (Exception e) {
//            log.error(sOperation + e.getMessage());
//        } finally {
//
//            if( cByteArrayOutputStream != null )
//            {
//                try {
//                    cByteArrayOutputStream.close();
//                } catch (IOException e) {
//                    log.error(sOperation + e.getMessage());
//                }
//            }
//            if( cDataOutputStream != null )
//            {
//                try {
//                    cDataOutputStream.close();
//                } catch (IOException e) {
//                    log.error(sOperation + e.getMessage());
//                }
//            }
//        }


//        ByteArrayOutputStream cByteArrayOutputStream = ;

//        log.info(sOperation + "parameters : " + new String( super.getOutputStream().get, StandardCharsets.UTF_8) );


//        log.info( sOperation + "END" );

//        if( MediaType.APPLICATION_JSON.equals( super.getContentType() ) )
//        {
//            sBody = ConvertUtils.convertToString(  );
//
//            ObjectMapper cObjectMapper = new ObjectMapper();
//
//            String sLogJson = cObjectMapper.writerWithDefaultPrettyPrinter().writeValueAsString( cObjectMapper.readValue( sBody , Object.class) );
//            log.info(sOperation + "parameters : \n" + sLogJson );
//        }

    }

}
