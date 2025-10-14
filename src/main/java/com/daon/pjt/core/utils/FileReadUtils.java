package com.daon.pjt.core.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class FileReadUtils {

    public static String getFileRead( String pFilePath, String pCharSet ) throws Exception
    {
        File s = new File( pFilePath );
        FileInputStream fis = new FileInputStream( s );
        BufferedReader reader = new BufferedReader( new InputStreamReader( fis, pCharSet ));

        StringBuilder result = new StringBuilder();
        for (int data = reader.read(); data != -1; data = reader.read()) {
          result.append((char)data);
        }

        return result.toString().trim();
    }
}
