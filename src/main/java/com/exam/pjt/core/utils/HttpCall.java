package com.exam.pjt.core.utils;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

public class HttpCall {

    /**
    *
    * @param path
    * @param params
    * @return
    */
   public static String post( String pUrl, String params , Header[] pHeaders) throws Exception
   {
       String resBody =  "";

       HttpPost cHttpPost = new HttpPost( pUrl );
       cHttpPost.setHeader("Content-Type", "application/json");

       for( Header cHeader : pHeaders )
       {
        cHttpPost.addHeader( cHeader );
       }

       if( StringUtils.isNotNull( params ) )
       cHttpPost.setEntity( new StringEntity( params, "UTF-8" ) );

       CloseableHttpClient client = HttpClients.createDefault();
       CloseableHttpResponse response = client.execute( cHttpPost );

       if(  response.getStatusLine() != null )
       {
        HttpEntity entity = response.getEntity();
        resBody = EntityUtils.toString( entity );
       }

       return resBody;
   }

   public static String get( String pUrl, String params , Header[] pHeaders) throws Exception
   {
    String resBody =  "";

    HttpGet cHttpGet = new HttpGet( pUrl );

    for( Header cHeader : pHeaders )
    {
        cHttpGet.addHeader( cHeader );
    }

    CloseableHttpClient client = HttpClients.createDefault();
    CloseableHttpResponse response = client.execute( cHttpGet );

    if(  response.getStatusLine() != null )
    {
        HttpEntity entity = response.getEntity();
        resBody = EntityUtils.toString( entity );
    }

    return resBody;
   }

   public static String delete( String pUrl, String params , Header[] pHeaders) throws Exception
   {
    String resBody =  "";

    HttpDelete cHttpDelete = new HttpDelete(pUrl);

    for( Header cHeader : pHeaders )
    {
        cHttpDelete.addHeader( cHeader );
    }

    CloseableHttpClient client = HttpClients.createDefault();
    CloseableHttpResponse response = client.execute( cHttpDelete );

    if(  response.getStatusLine() != null )
    {
        HttpEntity entity = response.getEntity();
        resBody = EntityUtils.toString( entity );
    }

    return resBody;
   }


}
