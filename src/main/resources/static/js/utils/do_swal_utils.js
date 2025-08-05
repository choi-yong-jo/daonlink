/**
 * sweetalert2 Custom Utils
 */

let do_swal = {
   /**
    * sweetalert2 alert
    * @param message
    * @param callBackFn
    */
   alert : function( message, callBackFn ){
       Swal.fire({
           text : message
           , allowOutsideClick : false // 외부 클릭 금지
           , allowEscapeKey : true  // esc key 금지
           , allowEnterKey : true  // enter key 금지
       }).then((result) => {
           // 확인 버튼 클릭 했을 경우
           if (result.isConfirmed) {
               typeof callBackFn === "function" && callBackFn();
           }
       });

   }
   /**
    * sweetalert2 confirm
    * @param message
    * @param callBackFn
    */
   , confirm : function( message, callBackFn )
   {
       Swal.fire({
           text: message
           , showDenyButton: true
           , showCancelButton: false
           , confirmButtonText: "확인"
           , denyButtonText: "취소"
           , allowOutsideClick : false // 외부 클릭 금지
           , allowEscapeKey : false  // esc key 금지
           , allowEnterKey : false  // enter key 금지
       }).then((result) => {

           let flag = false;
           if (result.isConfirmed) {
               flag = true;
           } else if (result.isDenied) {
               flag = false;
           }
           typeof callBackFn === "function" && callBackFn( flag );
       });
   }
}