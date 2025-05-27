/**
 * javascript closeure module
 */

/**
 * GLOBAL Closure
 * 개발 console.log 노출 여부
 * @type {{set: do_CONSOLE_LOG_FLAG.set, get: (function(): boolean)}}
 */
let do_CONSOLE_LOG_FLAG = (() =>
{
    let log_flag = true;
    return {
        set : function ( flag ){ log_flag = flag }
        , get : function () { return log_flag }
    }
})();

/**
 * GLOBAL Closure
 * JWT Access Token 정보 관리
 * @type {{set: do_ACCESS_TOKEN.set, get: (function(): null), isEmpty: (function(): boolean)}}
 */
let do_ACCESS_TOKEN = (() => {
    let accessToken = null;
    return {
        set : function ( token ) { accessToken = token; }
        , get : function () { return accessToken; }
        , getBearerToken : function () { return "Bearer " + accessToken; }
        , isEmpty : function() {
            return do_utils.isEmpty( accessToken );
        }
        , isNotEmpty : function() {
            return do_utils.isNotEmpty( accessToken );
        }
    }
})();


/**
 * new Date() 관련 Closure
 */
let do_DATE_TIME = (() => {

    let date = new Date();

    return {
        setDate : function ( newDate ){
            date = newDate;
        },
        getDate : function (){
            return date;
        },
        getDateUTC : function () {
            return date.toISOString();
        },
        setYear : function (year) {
            date.setFullYear( year );
        },
        getYear : function () {
            return date.getFullYear();
        },
        getYearStr : function (){
            return this.getYear()+"";
        },
        setMonth : function ( month ) {
            date.setMonth( month - 1 );
        },
        getMonth : function (){
            return ( date.getMonth() + 1);
        },
        getMonthStr : function () {
            let month = this.getMonth() + "";
            return month.lpad(2,"0");
        },
        setDay : function (day) {
            date.setDate( day );
        },
        getDay : function (){
            return date.getDate();
        },
        getDayStr : function (){
            let day = this.getDay() + "";
            return day.lpad(2, "0");
        },
        getHours : function (){
            return date.getHours();
        },
        getHoursStr : function (){
            let hours = this.getHours() + "";
            return hours.lpad(2, "0");
        },
        getMin : function (){
            return date.getMinutes();
        },
        getMinStr : function (){
            let min = this.getMin() + "";
            return min.lpad(2, "0");
        },
        getSec : function (){
            return date.getSeconds();
        },
        getSecStr : function (){
            let sec = this.getSec() + "";
            return sec.lpad(2, "0");
        },
        getDays : function (){
            return date.getDay();
        },
        getDaysName : function (){
            return WEEK_NAME[ this.getDays() ];
        },
        getDateStr : function (pattern){
            if( do_utils.isEmpty( pattern ) ) pattern = "";
            return this.getYearStr() + pattern + this.getMonthStr() + pattern + this.getDayStr();
        },
        getTime : function ()
        {
            return date.getTime();
        },
        getTimeStr : function (pattern){
            if( do_utils.isEmpty( pattern ) ) pattern = "";
            return this.getHoursStr() + pattern + this.getMinStr() + pattern + this.getSecStr();
        },
        getMonthDateStr : function (pattern){
            if( do_utils.isEmpty( pattern ) ) pattern = "";
            return this.getYearStr() + pattern + this.getMonthStr();
        },
        getParseDate : function ( dateTime )
        {
            let newDate = new Date();

            let nYear = Number( dateTime.substring(0,4) );
            newDate.setFullYear( nYear );

            let nMonth = Number( dateTime.substring(4,6) ) - 1;
            newDate.setMonth( nMonth );

            let nDay = Number( dateTime.substring(6,8) );
            newDate.setDate( nDay );

            let nHour = Number( dateTime.substring(8,10) );
            newDate.setHours( nHour );

            let nMin = Number( dateTime.substring(10,12) );
            newDate.setMinutes( nMin );

            let nSec = Number( dateTime.substring(12,14) );
            newDate.setSeconds( nSec );

            return newDate;
        },
        getFromToDiffTimes : function ( fromDate, toDate )
        {
            let newFromDate = this.getParseDate( fromDate );
            let newToDate = this.getParseDate( toDate );

            let diffFromDateTime = newFromDate.getTime();
            let diffToDateTime = newToDate.getTime();

            return ( diffToDateTime - diffFromDateTime);
        }
    }
})();

/**
 * Interval Closure
 */
var doInterval = ( function(){
    let intervalObj = {};

    return {
        /**
         * setInterval() 실행
         * @param intervalId  // interval 실행 주기 (초)
         * @param callBackFn {function} // interval 실행시 callback function
         * @param limitDateTime {optional} // new Date()
         * @param intervalSec  // interval 실행 주기 (초)
         */
        open : function ( intervalId, callBackFn, limitDateTime, intervalSec  )
        {
            let interval = INTERVAL_SEC;

            do_utils.csLog(" this.isInterval( intervalSec ) ", this.isInterval( intervalSec ));

            if( this.isInterval( intervalSec ) )
                interval = intervalSec * 1000;
            else
                interval = INTERVAL_SEC * 1000;

            // 특정 시간 부터 특정 시간 차이 나는 시간 동안 interval 처리 해야 할 경우
            let endTimes = null;
            if( do_utils.isNotEmpty( limitDateTime ))
            {
                endTimes = new Date( limitDateTime ).getTime();
            }

            do_utils.csLog("### doInterval.open interval ", interval);

            // interval 생성된 id 관리
            intervalObj[intervalId] = setInterval(() => {
                do_utils.csLog("### intervalId : ", intervalId);
                this.innerClear(intervalId, endTimes);
                callBackFn();
            }, interval);
        },

        /**
         * setInterval() 종료
         * @param intervalId
         */
        close : function ( intervalId ) {
            do_utils.csLog("### setInterval ["+intervalId+"] 가 중지 되었습니다. ");
            // interval 중지
            clearTimeout( intervalObj[intervalId] );

            // 생성되었던 interval id 제거
            delete intervalObj[intervalId];
        },

        /**
         * interval 주기값 확인
         * @param interval
         */
        isInterval : function( interval )
        {
            if( do_utils.isNotEmpty( interval ) )
            {
                if( do_utils.isNumber( interval ) )
                    return true;
                else
                    return false;
            }
            else
                return false;
        },
        /**
         * 특정 시간까지 Interval 진행 될 경우 종료시간 체크 후 종료 된 후에 interval 종료 처리
         * @param intervalId
         * @param endTimes
         */
        innerClear : function( intervalId, endTimes ){
            if( do_utils.isNotEmpty( endTimes ))
            {
                let diffSec= do_date.getFromToDiffSeconds( new Date().getTime() , new Date( endTimes ) );

                if( diffSec <= 0 )
                {
                    this.close( intervalId );
                }
            }
        }
    }
})();

