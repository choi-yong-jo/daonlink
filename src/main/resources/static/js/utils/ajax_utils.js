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
                do_utils.csLogDev("###################################################################");
                do_utils.csLogDev("### ajax success ### url : ", url);
                do_utils.csLogDev("### ajax success ### result : ", result);
                do_utils.csLogDev("###################################################################");
                typeof callbackFn === "function" && callbackFn( result );
            },
            error : (request, status, error) => { // 결과 에러 콜백함수
                Spinner.hide(); // 스피너 숨김
                do_utils.csLogDev("###################################################################");
                do_utils.csLogDev("### ajax error ### url : ", url);
                do_utils.csLogDev("### ajax error ### request : ", request);
                do_utils.csLogDev("### ajax error ### status : ", status);
                do_utils.csLogDev("### ajax error ### error : ", error);
                do_utils.csLogDev("###################################################################");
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
                Spinner.show(); // 스피너 실행
                if( do_ACCESS_TOKEN.isNotEmpty() )
                {
                    // Authorization header 추가
                    xhr.setRequestHeader("Authorization", do_ACCESS_TOKEN.getBearerToken() );
                }
            }
            , complete : ( xhr, textStatus ) => {
                Spinner.hide(); // 스피너 숨김
                // AccessToken 정보 초기화
                do_ACCESS_TOKEN.set( null );
            }
        });
    }
    , tokenAjax( url , params , callbackFn){
        let tokenCallbackFn = function(){
            do_ajax.ajax(url, params, callbackFn, false);
        }
        do_utils.getToken(tokenCallbackFn);

    }
    , tokenJqGridAjax( callbackFn ){
        let tokenCallbackFn = function(){
            typeof callbackFn === "function" && callbackFn();
        }
        do_utils.getToken(tokenCallbackFn);

    }

}

