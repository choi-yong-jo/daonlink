package com.daon.pjt.core.utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.daon.pjt.core.config.exception.BizServiceException;
import com.daon.pjt.core.constant.DATE_FORMAT;
import com.daon.pjt.core.utils.logs.LogUtils;

/**
 *
 * @author FIC07589
 *
 */
public final class DateUtils {

    public static String getMonth( String pFormat, String pDays ) throws Exception
    {
        return getCalcDateMonth( getToDay(DATE_FORMAT.YMD), pDays, pFormat);
    }

    /**
     *
     * @param pFormat
     * @return
     */
    public static String getToDay( String pFormat ) throws Exception
    {
        return getDate( new Date(), pFormat);
    }
    /**
     *
     * @param pFormat
     * @return
     */
    public static String getYesterDay( String pFormat ) throws Exception
    {
        return getCalcDate( getToDay( DATE_FORMAT.YMD ), "-1", pFormat);
    }
    /**
     *
     * @param pFormat
     * @return
     */
    public static String getNextDay( String pFormat ) throws Exception
    {
        return getCalcDate( getToDay( DATE_FORMAT.YMD ), "1", pFormat);
    }
    /**
     *
     * @param pFormat
     * @return
     */
    public static String getBeforeWeekDate( String pFormat ) throws Exception
    {
         return getCalcDate( getToDay(DATE_FORMAT.YMD), "-7", pFormat);
    }
    /**
     *
     * @param pFormat
     * @return
     */
    public static String getAfterWeekDate( String pFormat ) throws Exception
    {
        return getCalcDate( getToDay(DATE_FORMAT.YMD), "7", pFormat);
    }
    /**
     *
     * @param pFormat
     * @return
     */
    public static String getDate( String pDate, String pDays, String pFormat ) throws Exception
    {
        return getCalcDate( pDate, pDays, pFormat );
    }

    /**
     *
     * @param pDate
     * @param pDays
     * @param pFormat
     * @return
     */
    private static String getCalcDate( String pDate, String pDays, String pFormat ) throws Exception
    {
        String sOperation = LogUtils.getOperation(DateUtils.class,"getCalcDate");

        String sDate = StringUtils.toStr( pDate ).replaceAll("[.]", "").replaceAll("-", "");
        String sFormat = StringUtils.toStr( pFormat );

        if( "".equals( sDate ) )
            throw new BizServiceException( sOperation + "Date is null" );

        if( "".equals( sFormat ) )
            throw new BizServiceException( sOperation + "Date Format is null" );

        int iYear = Integer.parseInt( sDate.substring( 0,4 ) );
        int iMonth = Integer.parseInt( sDate.substring( 4,6 ) );
        int iDay = Integer.parseInt( sDate.substring( 6,8 ) ) + Integer.parseInt( pDays );

        Calendar cCalendar = Calendar.getInstance();
        cCalendar.set( Calendar.YEAR, iYear);
        cCalendar.set( Calendar.MONTH, iMonth-1);
        cCalendar.set( Calendar.DATE, iDay);

        Date cDate = new Date( cCalendar.getTimeInMillis() );
        return getDate( cDate, sFormat);
    }

    /**
     *
     * @param cDate
     * @param pFormat
     * @return
     */
    private static String getDate( Date cDate, String pFormat ) throws Exception
    {
        String sOperation = LogUtils.getOperation(DateUtils.class,"getDate");

        String sFormat = StringUtils.toStr( pFormat );

        if( cDate == null )
            throw new BizServiceException(sOperation + "Date is null");

        if( "".equals( sFormat ) )
            throw new BizServiceException( sOperation + "Date Format is null" );

         SimpleDateFormat sdf = new SimpleDateFormat( pFormat );
         return sdf.format( cDate );
    }

    /**
    *
    * @param pDate
    * @param pDays
    * @param pFormat
    * @return
    */
   private static String getCalcDateMonth( String pDate, String pDays, String pFormat ) throws Exception
   {

    String sOperation = LogUtils.getOperation(DateUtils.class,"getCalcDateMonth");

       String sDate = StringUtils.toStr( pDate ).replaceAll("[.]", "").replaceAll("-", "");
       String sFormat = StringUtils.toStr( pFormat );

       if( "".equals( sDate ) )
        throw new BizServiceException( sOperation + "date string is null" );

       if( "".equals( sFormat ) )
           throw new BizServiceException( sOperation + "formatter is null" );

       if( sDate.length() !=  8  )
        throw new BizServiceException( sOperation + "date string size is not 8" );

       int iYear = Integer.parseInt( sDate.substring( 0,4 ) );
       int iMonth = Integer.parseInt( sDate.substring( 4,6 ) ) + Integer.parseInt( pDays );
       int iDay = Integer.parseInt( sDate.substring( 6,8 ) );

       Calendar cCalendar = Calendar.getInstance();
       cCalendar.set( Calendar.YEAR, iYear);
       cCalendar.set( Calendar.MONTH, iMonth-1);
       cCalendar.set( Calendar.DATE, iDay);

       Date cDate = new Date( cCalendar.getTimeInMillis() );
       return getDate( cDate, sFormat);
   }

   /**
    * 특정 일자 이전 -X일 날자 생성
    * @param pDate
    * @param iDate
    * @return
    */
   public static List<String> getBeforeDateList( String pDate, int iDate )throws Exception
   {
    String sOperation = LogUtils.getOperation(DateUtils.class,"getBeforeDateList");
        String sDate = StringUtils.toStr( pDate ).replaceAll( "-" , "");

        if( "".equals( sDate ) )
            throw new BizServiceException( sOperation + "Date is null");

        List<String> rsList = new ArrayList<String>();
        String sDays = StringUtils.toStr( ( ( iDate - 1 ) * - 1 ) );
        String sBeforeDate = DateUtils.getDate( sDate , sDays, DATE_FORMAT.YMD );

        for( int i=0; i<iDate; i++ )
        {
            rsList.add( DateUtils.getDate( sBeforeDate , StringUtils.toStr( i ), DATE_FORMAT.YMD ) );
        }
    return rsList;
   }

   /**
    * 해당 월 마지막 일자
    * @param pDate
    * @return
    */
   @SuppressWarnings("static-access")
   public static String getLastDay( String pDate ) throws Exception
   {
        String sOperation = LogUtils.getOperation(DateUtils.class,"getLastDay");
        String sDate = StringUtils.toStr( pDate ).replaceAll( "-" , "");

        if( "".equals( sDate ) )
            throw new BizServiceException( sOperation + "Date is null");

        if( sDate.length() <=  6  )
            throw new BizServiceException( sOperation + "date string size is not 6" );

        int iYear = Integer.parseInt( sDate.substring( 0,4 ) );
        int iMonth = Integer.parseInt( sDate.substring( 4,6 ) );

        Calendar cCalendar = Calendar.getInstance();
        cCalendar.set( Calendar.YEAR, iYear);
        cCalendar.set( Calendar.MONTH, iMonth-1);
        cCalendar.set( Calendar.DATE, 1);

        int iLastDay = cCalendar.getActualMaximum( cCalendar.DATE );
        return StringUtils.toStr( iLastDay );
   }

   /**
    * timestamp pk sequence 생성
    * @param pPrefix
    * @return default 20 length
    * @throws Exception
    */
   public static String getSequence( String pPrefix ) throws Exception
   {
       return getSequence(pPrefix, 20);
   }
   /**
    * timestamp pk sequence 생성
    * @param pPrefix
    * @param pLenth
    * @return
    * @throws Exception
    */
   public static String getSequence( String pPrefix, int pLenth ) throws Exception
   {
    String sTimeStamp = getTimeStamp();
    String sPKKey  = pPrefix + sTimeStamp;

    if( sPKKey.length() > pLenth  )
        sPKKey =  sPKKey.substring(0,pLenth);

    return sPKKey;
   }

   /**
    * timestamp 생성
    * @return
    * @throws Exception
    */
   public static String getTimeStamp()  throws Exception
   {
       return getTimeStamp( DATE_FORMAT.TIMESTAMP );
   }
   /**
    * timestamp 생성
    * @return
    * @throws Exception
    */
   public static String getTimeStamp( String pFormat )  throws Exception
   {
       Thread.sleep(100);
       SimpleDateFormat mdyFormat = new SimpleDateFormat( pFormat );
       return mdyFormat.format( System.currentTimeMillis() );
   }

   public static String getDateToString( long pLong, String pFormat ) {
       SimpleDateFormat mdyFormat = new SimpleDateFormat( pFormat );
       return mdyFormat.format( new Date( pLong * 1000 ) );
   }
}
