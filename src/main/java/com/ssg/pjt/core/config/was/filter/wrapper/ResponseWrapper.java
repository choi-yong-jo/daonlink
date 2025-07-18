package com.ssg.pjt.core.config.was.filter.wrapper;

import com.ssg.pjt.core.config.was.filter.utils.ResponseServletOutputStream;
import com.ssg.pjt.core.utils.logs.LogUtils;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Slf4j
public class ResponseWrapper extends HttpServletResponseWrapper {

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
    }

}
