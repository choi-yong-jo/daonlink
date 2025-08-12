/**
 * Ajax 관련 js
 * 2025-02-25
 */

let do_ajax = {

    /**
     * 동기 Ajax 처리
     * @param url {required}
     * @param params {required}
     * @param callbackFn {optional}
     */
    sync : function ( url , params , callbackFn) {
        this.ajax( url, params, callbackFn, true);
    },

    /**
     * 비동기 Ajax 처리
     * @param url {required}
     * @param params {required}
     * @param callbackFn {optional}
     */
    asyncAjax : function ( url , params , callbackFn ) {
        this.ajax( url, params, callbackFn, true);
    },
    ajax : function (url , params , callbackFn, asyncFlag)
    {
        $.ajax({
            type : "post",          // 타입 (get, post, put 등등)
            url : url,              // 요청할 서버url
            async : asyncFlag,      // 비동기화 여부 (default : true)
            contentType: "application/json; charset=UTF-8",
            dataType : "json",       // 데이터 타입 (html, xml, json, text 등등)
            data : JSON.stringify( params ),
            success : ( result ) => {
                typeof callbackFn === "function" && callbackFn( result );
            },
            error : (request, status, error) => { // 결과 에러 콜백함수

                do_utils.csLogDev("### ajax error ### request : ", request);
                do_utils.csLogDev("### ajax error ### status : ", status);
                do_utils.csLogDev("### ajax error ### error : ", error);
                let httpStatus = request.responseJSON.httpStatus;
                let resultCode = request.responseJSON.resultCode;
                let resultMsg = request.responseJSON.resultMsg;

                if( httpStatus === 400 ) // BadRequestException
                {
                    // token 인증시 사용자 정보 없을 경우
                    if( resultCode === "E9101" ){
                        do_swal.alert( resultMsg, () =>{
                            do_utils.removeStorage();
                            // 로그인 화면으로 이동
                            location.href = "/";
                        } );
                    }
                    else {
                        do_swal.alert( resultMsg );
                    }

                }
                else if( httpStatus === 401 ) // AuthenticationException
                {
                    do_swal.alert( resultMsg, ()=>{
                        do_utils.removeStorage();
                        // 로그인 화면으로 이동
                        location.href = "/";
                    });
                }

            }, beforeSend: ( xhr ) => {
                do_utils.csLogDev(  "### ajax beforeSend ### url : ", url);
                do_utils.csLogDev(  "### ajax beforeSend ### xhr : ", xhr);
                do_utils.csLogDev(  "### ajax beforeSend ### isNotEmpty : ", do_ACCESS_TOKEN.isNotEmpty());
                do_utils.csLogDev(  "### ajax beforeSend ### getBearerToken : ", do_ACCESS_TOKEN.getBearerToken());
                if( do_ACCESS_TOKEN.isNotEmpty() )
                {
                    // Authorization header 추가
                    xhr.setRequestHeader("Authorization", do_ACCESS_TOKEN.getBearerToken() );
                }
            }
            , complete : ( xhr, textStatus ) => {
                // AccessToken 정보 초기화
                do_ACCESS_TOKEN.set(null);
                do_utils.csLogDev(  "### ajax complete ### xhr : ", xhr);
                do_utils.csLogDev(  "### ajax complete ### textStatus : ", textStatus);
            }
        });
    }
    , tokenAjax( url , params , callbackFn){
        let tokenCallbackFn = function(){
            do_ajax.ajax(url, params, callbackFn);
        }
        do_utils.getToken(tokenCallbackFn);

    }
    , tokenJqGridAjax( callbackFn ){
        let tokenCallbackFn = function(){
            typeof callbackFn === "function" && callbackFn();
        }
    do_utils.getToken(tokenCallbackFn);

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

}

