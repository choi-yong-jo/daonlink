// 에디터 인스턴스를 저장할 전역 객체
const cdEditor_utils = {};

/**
 * CK EDITOR 생성
 * @param textareaId
 */
cdEditor_utils.create = function(textareaId) {
    // 에디터 생성
    CKEDITOR.replace(textareaId, {
        // 첨부파일 업로드 경로
        filebrowserUploadUrl: '/editor/uploadImage'
    });

    // 파일 업로드 커스텀
    CKEDITOR.on("instanceReady", function(evt) {
        let editor = evt.editor;

        editor.on("fileUploadResponse", function(evt) {
            // 기본 동작 막기
            evt.stop();

            let data = evt.data;
            let xhr = data.fileLoader.xhr;
            let response = JSON.parse(xhr.responseText);

            if(response.httpStatus === 200 && response.data) {
                let combineUuid = response.data.combineUuid;

                // CKEditor가 기대하는 구조로 맞춤
                data.url = "/file/filePrevew?srchCombineUuid=" + combineUuid;
                //data.fileName = response.data.fileName;

                data.fileLoader.responseData = {
                    uploaded: 1,
                    //fileName: response.data.fileName,
                    url: response.data.url
                };
            } else {
                data.message = response.resultMsg || "업로드 실패";
                data.fileLoader.responseData = {
                    uploaded: 0,
                    error: {message: data.message}
                };

                do_swal.alert("업로드 실패 : " + data.message);
            }
        });
    });
}

/**
 * 에디터 내용을 추출한다.
 * @param editorId
 */
cdEditor_utils.getData = function(editorId) {
    return CKEDITOR.instances[editorId].getData();
}

/**
 * 에디터 내용 등록한다.
 * @param editorId
 * @param content
 */
cdEditor_utils.setData = function(editorId, content) {
    CKEDITOR.instances[editorId].setData(content);
}

/**
 * 에디터 실행취소(Undo) 내역을 초기화한다.
 * @param editorId
 */
cdEditor_utils.resetUndo = function(editorId) {
    CKEDITOR.instances[editorId].resetUndo();
}
