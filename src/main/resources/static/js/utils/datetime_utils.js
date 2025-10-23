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
     * 금일 기준으로  +-X분 구하기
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
     * 금일 기준으로  +-X시 구하기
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
     * 금일 기준으로  +-X일 구하기
     * @param val
     * @returns {*}
     */
    getAddDateChangeDate : ( val ) => {
        do_DATE_TIME.setDate( new Date() );
        let pDate = do_DATE_TIME.getDate();

        if( do_utils.isNegativeFlag( val ) )
            do_DATE_TIME.setDate( pDate + Math.abs( val ) );
        else
            do_DATE_TIME.setDate( pDate - Math.abs( val ) );

        do_DATE_TIME.setDate( do_DATE_TIME.getDate() );
        return do_DATE_TIME.getDate();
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
     * 금일 기준으로  +-X년 구하기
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
    },

    /**
     * yyyymmdd 또는 yyyyddmm 형식 문자열을 yyyy-mm-dd로 변환하는 함수
     * (예: 20251015 → 2025-10-15)
     *
     * @param {string} value - 치환할 날짜 문자열(숫자 8자리)
     * @returns {string} yyyy-mm-dd 형태로 변환된 문자열, 아니면 원본 반환
     */
    formatDate8to10 : (value) => {
        // 8자리 숫자 문자열만 변환
        if(/^\d{8}$/.test(value)) {
            return value.replace(/(\d{4})(\d{2})(\d{2})/, '$1-$2-$3');
        }
        return value;
    },

    /**
     * ISO 형식 문자열("yyyy-MM-ddTHH:mm:ss" 또는 "yyyy-MM-ddTHH:mm:ss.SSSSS")을
     * "yyyy-MM-dd HH:mm:ss"로 변환하는 함수.
     * (ex: 2025-10-17T16:57:04.58795 → 2025-10-17 16:57:04)
     *
     * @param {string} value - 치환할 문자열
     * @returns {string} 변환된 문자열 (매칭 안되면 원본 반환)
     */
    formatIsoToDateTime : (value) => {
        // 예: 2025-10-17T16:57:04.58795 혹은 2025-10-17T16:57:04
        return value.replace(
            /^(\d{4}-\d{2}-\d{2})[T ](\d{2}:\d{2}:\d{2})(\.\d+)?$/,
            '$1 $2'
        );
    },

    // YYYYMMDD 문자열 → Date 객체로 변환
    parseYYYYMMDD : (str) => {
        if (!str || str.length !== 8) return null;
        return new Date(parseInt(str.substr(0,4)), parseInt(str.substr(4,2))-1, parseInt(str.substr(6,2)));
    },

    // Date 객체 → YYYYMMDD 문자열로 변환
    formatYYYYMMDD : (dt) => {
        if (!dt) return '';
        const mm = (dt.getMonth() + 1).toString().padStart(2, '0');
        const dd = dt.getDate().toString().padStart(2, '0');
        return '' + dt.getFullYear() + mm + dd;
    },

    // 날짜 - 1일
    getDateCalcStr : (dateStr, val) => {
        let dt = do_date.parseYYYYMMDD(dateStr);
        if (!dt) return '';
        dt.setDate(dt.getDate() + val);
        return do_date.formatYYYYMMDD(dt);
    }

}
