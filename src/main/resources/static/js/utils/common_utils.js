/**
 * 공통 사용 common utils js
 * 2025-02-25
 */

/**
 * 공통 사용 Utils 묶음
 * @type {{isEmpty: (function(*): *), isNotEmpty: (function(*): boolean), isNumber: (function(*): boolean), isNotNumber: (function(*): boolean), getUUID: (function(): `${string}-${string}-${string}-${string}-${string}`), getJsonValueByPath: ((function(*, *): (*|string))|*), lpad: ((function(*, *, *): string)|*), rpad: ((function(*, *, *): string)|*), getLength: ((function(*): *)|*), csLog: do_utils.csLog, csLogDev: do_utils.csLogDev, isNegativeFlag: ((function(*): (boolean))|*), replaceAll: (function(*, *, *): *), isRegex: (function(*, *): boolean)}}
 */
let do_utils = {
    /**
     * isEmpty
     * @param val
     * @returns {boolean}
     */
    isEmpty : function ( val ){
        return typeof val === "undefined" || val === null || val === "";
    },

    /**
     * isNotEmpty
     * @param val
     * @returns {boolean}
     */
    isNotEmpty : function ( val )  {
        return !this.isEmpty( val )
    },
    /**
     * isNumber
     * @param val
     * @returns {boolean}
     */
    isNumber : function ( val )
    {
        return !isNaN( val );
    },

    /**
     * isNumber
     * @param val
     * @returns {boolean}
     */
    isNotNumber : function ( val )
    {
        return isNaN( val );
    },

    /**
     * UUID 가져오기
     * @returns {`${string}-${string}-${string}-${string}-${string}`}
     */
    getUUID : function ()
    {
        return crypto.randomUUID();
    },

    /**
     * json object 의 특정 경로 추출
     * ex) fn_getValueByPath( payload, "body.dhc.provisioning.serviceFlags")
     * body.dhc.provisioning.serviceFlags 중 serviceFlags가 json이면 json을,  serviceFlags가 key 이면 value 를 리턴
     * 해당 경로가 하나라도 없으면 공백 리턴
     * @param obj
     * @param path
     * @returns {*|string}
     */
    getJsonValueByPath : function (obj, path)
    {
        const keys = path.split(/[.\s]+/);
        let current = obj;

        for (const key of keys) {
            if (current && typeof current === "object" && key in current) {
                current = current[key]; // 다음 키로 이동
            } else {
                return "";
            }
        }
        return current;
    },

    /**
     * lpad 적용
     * @param val
     * @param len
     * @param pad
     * @returns {string}
     */
    lpad : function ( val , len, pad)
    {
        val+="";
        let valLen = this.getLength( val );
        if( valLen > len )
        {
            do_swal.alert( "문자열 길이 확인 필요합니다.["+valLen+"]" );
            return "";
        }
        return val.padStart( len, pad );
    },

        /**
         * rpad 적용
         * @param val
         * @param len
         * @param pad
         * @returns {string}
         */
    rpad :  function ( val , len, pad)
    {
        val+="";
        let valLen = this.getLength( val );
        if( valLen > len )
        {
            do_swal.alert( "문자열 길이 확인 필요합니다.["+valLen+"]" );
            return "";
        }

        return val.padEnd( len, pad );
    },

    /**
     * 문자 길이 체크
     * @param val
     * @returns {*}
     */
    getLength :  function ( val )
    {
        if( this.isEmpty( val ) ) return 0;

        return val.length;
    },

    /**
     * 기본 console.log
     * @param message {required}
     * @param data {optional}
     */
    csLog : function ( message , data){
        if( this.isEmpty( data ) )
            console.log( message )
        else
            console.log( message, data);
    },
    /**
     * 개발자용 console log flag true 일 때만 노출 하는 로그
     * @param message {required}
     * @param data {optional}
     */
    csLogDev : function ( message, data) {
        if( do_CONSOLE_LOG_FLAG.get() )
            this.csLog( message, data);
    },

    /**
     * 숫자 음수 여부
     * @param number
     */
    isNegativeFlag : function ( number ) {
        if( number >= 0 )
            return true;
        else
            return false;
    },
    /**
     * replace 처리
     * @param val
     * @param target
     * @param replace
     * @returns {*}
     */
    replaceAll : function ( val, target, replace ) {
        return val.replace(/target/gi, replace);
    },
    /**
     * 유효성검사
     * @param val
     * @param regex
     * @returns {boolean}
     */
    isRegex : function ( val, regex )
    {
        let regExp = RegExp( regex );
        return regExp.test( val );
    },
    /**
     * toastui-editor 생성
     * @param divId
     */
    createEditor : function(divId) {
        const editor = new toastui.Editor({
            el                  : document.querySelector(`#${divId}`)
            , height            : '500px'
            , initialEditType   : 'wysiwyg'     // 'markdown' or 'wysiwyg'
            , previewStyle      : 'vertical'
            , hideModeSwitch    : true          // 마크다운 <-> WYSIWYG 전환 탭 숨기기
            , language          : 'ko-KR'       // 한국어 설정
            , hook              : {
                addImageBlobHook: function (blob, callback) {
                    const formData = new FormData();
                    formData.append('image', blob);

                    $.ajax({
                        url             : '/upload-image' // 서버 이미지 업로드 엔드포인트
                        , method        : 'POST'
                        , data          : formData
                        , processData   : false
                        , contentType   : false
                        , success       : function (res) {
                            // 서버가 { url: "저장된 이미지 URL" } 형식으로 응답한다고 가정
                            callback(res.url, '이미지 설명');
                        }
                        , error         : function () {
                            alert('이미지 업로드 실패');
                        }
                    });

                    return false; // 기본 이미지 삽입 동작 방지
                }
            }
        });
    }
}
