/**
 * datetime 관련 Utils
 * 2025-02-27
 */


/**
 * DateUtils 묵음
 * @type {{}}
 */
let do_date = {

    /**
     * new Date() 설정 하기
     * @param date {Date}
     */
    setDate: (date) => {
        if( do_utils.isEmpty( date ) )
            do_DATE_TIME.setDate( new Date() );
        else
            do_DATE_TIME.setDate( new Date( date ) );
    },

    /**
     * new Date() 가져오기
     * @returns {Date}
     */
    getDate: () => {
        return do_DATE_TIME.getDate();
    },

    /**
     * UTC DateTime 가져오기
     * @returns {string}
     */
    getDateUTC : ( date ) => {
        this.setDate( date );
        return do_DATE_TIME.getDateUTC();
    },

    /**
     * DateTime 가져오기
     * @param date
     * @returns {*}
     */
    getDateTimeStr : ( date ) => {
        this.setDate( date );
        return do_DATE_TIME.getDateStr() + do_DATE_TIME.getTimeStr();
    },

    /**
     * 금일 기준으로  +-X초 구하기
     * @param val
     * @returns {*}
     */
    getAddSecondsChangeDate : ( val ) => {
        let oldDate = new Date();
        let times = 0;

        if( do_utils.isNegativeFlag( val ) )
            times = oldDate.getTime() + ( Math.abs( val ) * 1000);
        else
            times =  oldDate.getTime() - ( Math.abs( val ) * 1000);

        return new Date( times );
    },
    /**
     * 금일 기준으로  +-X초 구하기
     * @param val
     * @returns {*}
     */
    getAddMinutesChangeDate : ( val ) => {
        let oldDate = new Date();
        let times = 0;

        if( do_utils.isNegativeFlag( val ) )
            times = oldDate.getTime() + ( Math.abs( val ) * 1000 * 60);
        else
            times =  oldDate.getTime() - ( Math.abs( val ) * 1000 * 60);

        return new Date( times );
    },
    /**
     * 금일 기준으로  +-X초 구하기
     * @param val
     * @returns {*}
     */
    getAddHoursChangeDate : ( val ) => {
        let oldDate = new Date();
        let times = 0;

        if( do_utils.isNegativeFlag( val ) )
            times = oldDate.getTime() + ( Math.abs( val ) * 1000 * 60 * 60);
        else
            times =  oldDate.getTime() - ( Math.abs( val ) * 1000 * 60 * 60);

        return new Date( times );
    },
    /**
     * 금일 기준으로  +-X월 구하기
     * @param val
     * @returns {*}
     */
    getAddMonthsChangeDate : ( val ) => {
        do_DATE_TIME.setDate( new Date() );
        let pMonth = do_DATE_TIME.getMonth();

        if( do_utils.isNegativeFlag( val ) )
            do_DATE_TIME.setMonth( pMonth + Math.abs( val ) );
        else
            do_DATE_TIME.setMonth( pMonth - Math.abs( val ) );

        do_DATE_TIME.setDate( do_DATE_TIME.getDate() );
        return do_DATE_TIME.getDate();
    },
    /**
     * 금일 기준으로  +-X월 구하기
     * @param val
     * @returns {*}
     */
    getAddYearsChangeDate : ( val ) => {
        do_DATE_TIME.setDate( new Date() );
        let pMonth = do_DATE_TIME.getMonth();

        if( do_utils.isNegativeFlag( val ) )
            do_DATE_TIME.setMonth( pMonth + Math.abs( val ) );
        else
            do_DATE_TIME.setMonth( pMonth - Math.abs( val ) );

        do_DATE_TIME.setDate( do_DATE_TIME.getDate() );
        return do_DATE_TIME.getDate();
    },
    /**
     * FromDate - ToDate 차이 일수
     * YYYYMMDD
     */
    getFromToDiffDays : ( fromDate, toDate ) =>
    {
        let sFromDate = do_utils.replaceAll(fromDate, "-", "");
        let sToDate = do_utils.replaceAll(toDate, "-", "");

        return do_DATE_TIME.getFromToDiffTimes(sFromDate, sToDate) / (1000*60*60*24);
    },

    /**
     * FromDate - ToDate 차이 초
     *
     */
    getFromToDiffSeconds : ( fromDate, toDate ) =>
    {
        let sFromDate = do_utils.replaceAll(fromDate, "-", "");
        let sToDate = do_utils.replaceAll(toDate, "-", "");

        return do_DATE_TIME.getFromToDiffTimes(sFromDate, sToDate) / 1000;
    },

    /**
     * FromDate - ToDate 차이 Milliseconds
     *
     */
    getFromToDiffTimes : ( fromDate, toDate ) =>
    {
        let sFromDate = do_utils.replaceAll(fromDate, "-", "");
        let sToDate = do_utils.replaceAll(toDate, "-", "");
        return do_DATE_TIME.getFromToDiffTimes(sFromDate, sToDate);
    },

    /**
     * FromDate 보다 ToDate 이전 일자 여부
     * @param fromDate
     * @param toDate
     * @returns {boolean}
     */
    isFromToDiffFlag : ( fromDate, toDate ) =>{
        let nDiffCnt = this.getFromToDiffDays( fromDate, toDate );
        if( nDiffCnt >= 0 )
            return true;
        else
            return false;
    },

    /**
     * string datetime 문자열 new Date() 로 변경
     * @param dateTime
     * @returns {Date}
     */
    getParseDate : ( dateTime )=>
    {
        return do_DATE_TIME.getParseDate( dateTime );
    }
}
