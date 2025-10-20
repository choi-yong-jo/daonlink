/**
 * 공통 사용 common utils js
 * 2025-02-25
 */

// 에디터 인스턴스를 저장할 전역 객체
const editors = {};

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
     * TOAST UI Editor를 지정한 ID로 생성하여 editors 객체에 저장
     * @param {string} editorId - 생성할 에디터의 DOM ID
     * @param {object} [options] - 옵션(선택)
     */
    createEditor : function(editorId) {
        const defaultOptions    = {
            el                  : document.querySelector(`#${editorId}`)
            , height            : '250px'
            , initialEditType   : 'wysiwyg'     // 'markdown' or 'wysiwyg'
            , previewStyle      : 'vertical'
            , hideModeSwitch    : true          // 마크다운 <-> WYSIWYG 전환 탭 숨기기
            , language          : 'ko-KR'       // 한국어 설정
            , hooks             : {
                addImageBlobHook: function (blob, callback) {
                    const formData = new FormData();
                    formData.append('image', blob);

                    $.ajax({
                        url             : '/editor/uploadImage' // 서버 이미지 업로드 엔드포인트
                        , method        : 'POST'
                        , data          : formData
                        , processData   : false
                        , contentType   : false
                        , success       : function (res) {
                            console.log(res);
                            // 서버가 최종 이미지 URL을 반환한다고 가정
                            const imageUrl = res.data.resultData; // 예: "/upload/images/2025/05/27/image123.jpg"
                            callback(imageUrl, '업로드 이미지');
                        }
                        , error         : function () {
                            alert('이미지 업로드 실패');
                        }
                    });

                    return false; // 기본 이미지 삽입 동작 방지
                }
            }
        };

        editors[editorId] = new toastui.Editor(defaultOptions);
    },
    /**
     * 엑셀 다운로드 공통 유틸 (GET 방식)
     *
     * - 서버에 GET 요청으로 파라미터를 전달하여 엑셀 파일 다운로드를 수행합니다.
     * - 동적으로 폼(form)을 생성하여 제출하는 방식이며, 실제 화면에는 표시되지 않습니다.
     * - CSRF 토큰이 필요한 경우 자동으로 메타 태그에서 읽어 포함합니다.
     * - 새 창이나 탭에서 다운로드가 시작되도록 target을 '_blank'로 설정합니다.
     *
     * @param {string} url - 엑셀 다운로드를 처리하는 서버 URL (예: '/excel/download')
     * @param {Object} params - 서버에 전달할 파라미터 객체 (예: { userId: 'admin', date: '2025-06-01' })
     *
     * @example
     * excelDownloadPost('/excel/download', {
     *     userId: 'admin',
     *     date: '2025-06-01',
     *     keyword: '매출'
     * });
     */
    excelDownloadPost: function(url, params) {
        // 기존에 같은 ID를 가진 폼이 있으면 제거 (중복 제출 방지)
        $('#excelDownloadForm').remove();

        // 폼 태그를 동적으로 생성
        const $form = $('<form>', {
            id: 'excelDownloadForm',
            method: 'GET',         // POST 방식 요청
            action: url,            // 요청 URL
            target: '_blank'        // 새 창/탭에서 다운로드 시작
        });

        // CSRF 토큰을 메타 태그에서 읽어온 후 폼에 추가 (Spring Security 사용 시 필요)
        /*
        const csrfToken = $('meta[name="_csrf"]').attr('content');
        const csrfParam = $('meta[name="_csrf_parameterName"]').attr('content');

        if (csrfToken && csrfParam) {
            $('<input>', {
                type: 'hidden',
                name: csrfParam,    // 예: _csrf
                value: csrfToken    // 토큰 값
            }).appendTo($form);
        }
        */

        // 전달받은 파라미터 객체를 hidden input 요소로 만들어 폼에 추가
        $.each(params, function(key, value) {
            $('<input>', {
                type: 'hidden',
                name: key,      // 파라미터명
                value: value    // 파라미터 값
            }).appendTo($form);
        });

        // body에 폼을 추가한 뒤 제출하고, 제출 후에는 폼을 바로 제거
        $form.appendTo('body').submit().remove();
    },
    /**
     * 공통코드 기반으로 select 태그에 콤보박스를 동적으로 생성하는 함수
     *
     * @param {string} selectID           - 콤보박스를 생성할 select 태그의 ID
     * @param {string} srchCommCdGrpId  - 공통코드 상위코드 ID
     * @param {string} defaultOptionText  - 기본 옵션 텍스트 (예: "전체", "선택", "선택 안 함" 등)
     *
     * 사용 예:
     * createCcommCdCombo("test01", "userStatus", "전체");
     * → ID가 "test01"인 select 박스에 상위코드가 "userStatus"인 공통코드 목록을 조회하고
     *   "전체" 항목을 기본 옵션으로 추가한 콤보박스를 생성
     */
    createCommCdCombo: function(selectID, srchCommCdGrpId, defaultOptionText) {
        // 공통코드 조회 API URL
        let url = "/api/common/commonCode/getCommonCodeList";

        // 요청 파라미터: 공통코드 상위코드
        let params = {
            srchCommCdGrpId: srchCommCdGrpId
        };

        // 콜백 함수: 조회된 데이터를 select 박스에 세팅
        let callbackFn = function(result) {


            // jQuery로 select 요소 선택
            let $select = $("#" + selectID);

            // 기존 옵션 제거
            $select.empty();

            // 기본 옵션 추가 (전체 / 선택 / 선택 안 함 등)
            if (defaultOptionText) {
                $select.append($("<option>", {
                    value: "",
                    text: defaultOptionText
                }));
            }

            /**
             * result 예시:
             * [
             *   { "codeId": "001", "codeName": "정상" },
             *   { "codeId": "002", "codeName": "휴면" },
             *   { "codeId": "003", "codeName": "탈퇴" }
             * ]
             */
            let rows    = result.resultData.commCdList;
            if (Array.isArray(rows)) {
                rows.forEach(function(item) {
                    $select.append($("<option>", {
                        value: item.commCd,
                        text: item.commCdNm
                    }));
                });
            } else {
                console.warn("공통코드 응답이 배열 형태가 아닙니다.");
            }
        };

        // Ajax 요청 실행
        // do_ajax.ajax(url, params, callbackFn);
        do_ajax.tokenAjax(url, params, callbackFn);
    },

    /**
     * 서버에서 로그인 사용자 정보를 가져옵니다.
     * 현재 로그인한 사용자의 관리자 정보를 AJAX 호출을 통해 가져옵니다
     *
     * @function
     * @returns {Object|null} 현재 로그인된 사용자의 관리자 정보 또는 정보가 없을 경우 null을 반환합니다.
     */
    getLoginUserInfo : function() {
        // 로그인 사용자 정보추출 URL
        let url = "/common/getLoginUserInfo";
        let adminInfo = null;

        // 콜백 함수
        let callbackFn = function(result) {
            adminInfo   = result.data.resultData;
        };

        do_ajax.ajax(url, null, callbackFn, false);

        return adminInfo;
    },

    /**
     * Jwt Access Token 정보 가져오기
     */
    getToken : function(executeCallBackFn){
        let url = "/api/common/jwt/getAccessToken";
        // 콜백 함수
        let callbackFn = function(result) {
            do_ACCESS_TOKEN.set(result.resultData.accessToken);
            typeof executeCallBackFn === "function" && executeCallBackFn();
        };

        do_ajax.ajax(url, null, callbackFn, false);
    },

    /**
     * Enter 키를 눌렀을 때 검색 함수를 실행하기 위해 지정된 선택자에 이벤트 리스너를 바인딩합니다.
     *
     * @param {string} selector - Enter 키 이벤트를 바인딩할 요소의 선택자입니다.
     * @param {Function} searchFunction - Enter 키를 눌렀을 때 실행할 함수입니다.
     * @return {void} 아무것도 반환하지 않습니다.
     */
    fnBindEnterSearch(selector, searchFunction) {
        $(document).on("keydown", selector, function(e) {
            if(e.key === "Enter" || e.keyCode === 13) {
                e.preventDefault(); // 폼제출방지
                if(typeof searchFunction === "function") {
                    searchFunction();
                }
            }
        });
    },

    /**
     * 쉼표를 천 단위 구분 기호로 추가하여 숫자를 형식화합니다.
     *
     * @param {number|string} number - 형식을 지정할 숫자입니다. 숫자 또는 숫자를 나타내는 문자열일 수 있습니다.
     * @return {string} 쉼표를 천 단위 구분 기호로 사용하여 형식화된 문자열입니다.
     */
    fnAddCommas(number) {
        return number.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
    },

    /**
     * 이스케이프 공통 함수
     * @param value
     * @returns {string}
     */
    fnEscapeHtml(value) {
        return String(value)
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;')
        .replace(/'/g, '&#39;');
    },

    /**
     * 비밀번호 정규식 (연속된 숫자X, 대문자, 소문자, 숫자, 특수문자를 포함한 8자리이상)
     * @param password - 변경할 비밀번호
     */
    fnPasswordCheck(password) {
        const lengthRegex = /^.{8,}$/;
        const upperCaseRegex = /[A-Z]/;
        const lowerCaseRegex = /[a-z]/;
        const numberRegex = /[0-9]/;
        const specialCharRegex = /[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/;

        // 0,1,2 | 1,2,3 같이 연속된 숫자 검사
        const sequenceRegex = /(\d)\1{2}/;

        if(!lengthRegex.test(password)) {
            do_swal.alert("8자리 이상이어야 합니다.");
            return false;
        } else if(!upperCaseRegex.test(password)) {
            do_swal.alert("대문자를 포함하여야 합니다.");
            return false;
        } else if(!lowerCaseRegex.test(password)) {
            do_swal.alert("소문자를 포함하여야 합니다.");
            return false;
        } else if(!numberRegex.test(password)) {
            do_swal.alert("숫자를 포함하여야 합니다.");
            return false;
        } else if(!specialCharRegex.test(password)) {
            do_swal.alert("특수를 포함하여야 합니다.");
            return false;
        } else if(sequenceRegex.test(password)) {
            do_swal.alert("동일한 숫자는 사용할수 없습니다.");
            return false;
        }

        return true;
    }
    /**
     * 지정된 폼 ID에서 폼 데이터를 나타내는 JSON 객체를 생성합니다.
     * 이 메서드는 입력을 나타내는 폼의 직렬화된 배열을 반복합니다.
     * 키는 입력 이름이고 값은 연관된 입력 값인 객체를 생성합니다.
     * 여러 입력이 동일한 이름을 공유하는 경우 해당 값은 배열에 저장됩니다.
     *
     * @param {string} formId - 직렬화할 폼의 ID입니다.
     * @returns {Object} 각 키-값 쌍은 입력 필드의 이름과 값인 폼 데이터를 포함하는 JSON 객체입니다.
     */
    ,fnCreateFormData : function(formId) {
        let formData = {};
        $.each($("#" + formId).serializeArray(), function (i, field) {
            if(formData[field.name]) {
                if(!Array.isArray(formData[field.name])) {
                    formData[field.name] = [formData[field.name]];
                }
                formData[field.name].push(field.value);
            } else {
                formData[field.name] = field.value;
            }
        });

        return formData;
    }

    /**
     * 로그인 사용자 정보 sessionStorage 등록
     * @param data
     */
    , setStorage( data ) {
        let storage = {
            "adminLoginId" : data.adminLoginId
            , "adminUuid" : data.adminUuid
            , "adminNm" : data.adminNm
        }
        sessionStorage.setItem("USER_INFO", JSON.stringify( storage ));
    }
    /**
     * 로그인 사용자 정보 sessionStorage 삭제
     */
    , removeStorage(){
        sessionStorage.removeItem("USER_INFO");
    }
    /**
     * 로그인 사용자 정보 sessionStorage 에서 가져오기
     */
    , getStorage() {
        let userInfo = sessionStorage.getItem("USER_INFO");
        return JSON.parse( userInfo );
    }

    /**
     * 폼 내 모든 입력요소(입력, 선택 등) disable/enable 처리
     * @param {jQuery} $form - jQuery 객체 또는 form selector (예: $("#feeForm"))
     * @param {Boolean} flag - true=disable, false=enable
     */
    , setFormDisabled($form, flag) {
        $form.find("input, select, textarea, button").prop("disabled", flag);
    }

    /**
     * 폼 내 텍스트 입력요소 readonly 처리 (radio/checkbox는 disabled로 처리)
     * @param {jQuery} $form
     * @param {Boolean} flag - true=readonly, false=해제
     */
    , setFormReadonly($form, flag) {
        $form.find("input[type='text'], input[type='number'], input[type='date'], input[type='email'], textarea").prop("readonly", flag);

        // select, radio, checkbox 등은 disabled로 처리
        $form.find("select, input[type='radio'], input[type='checkbox'], button").prop("disabled", flag);
    }

}
