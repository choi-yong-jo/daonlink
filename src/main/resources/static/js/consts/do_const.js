
/**
 * 요일 월~일 표기
 * @type {{0: string, 1: string, 2: string, 3: string, 4: string, 5: string, 6: string, 7: string}}
 */
const WEEK_NAME = {
    0: "일"
    , 1: "월"
    , 2: "화"
    , 3: "수"
    , 4: "목"
    , 5: "금"
    , 6: "토"
    , 7: "일"
}


/**
 * setInterval() 기본 실행 주기 (초)
 * @type {number}
 */
const INTERVAL_SEC = 2;

/**
 * 정규식
 * @type {{DATE: RegExp}}
 */
const REGEX = {
    DATE_YMD_DASH : /^\d{4}-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[01])$/
    , DATE_YMD : /^\d{4}(0[1-9]|1[012])(0[1-9]|[12][0-9]|3[01])$/

}