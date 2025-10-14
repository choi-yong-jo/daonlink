package com.daon.pjt.core.config.was.filter.utils;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ResponseServletOutputStream extends ServletOutputStream {

    private final DataOutputStream cDataOutputStream;

    public ResponseServletOutputStream(OutputStream output) {
        this.cDataOutputStream = new DataOutputStream( output );
    }

    @Override
    public boolean isReady() {
        return true;
    }

    @Override
    public void setWriteListener(WriteListener listener) {

    }

    @Override
    public void write(int b) throws IOException {
        cDataOutputStream.write(b);
    }

}
