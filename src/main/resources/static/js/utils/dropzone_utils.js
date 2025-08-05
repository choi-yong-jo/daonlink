//******************************************************************
//* 변수설정
//******************************************************************
let fdz = {};

//******************************************************************
//* 첨부파일 드랍존 생성
//******************************************************************
fdz.createDropzone = function(options) {
    // 첨부파일 최대 갯수를 설정안하면 기본10개로 세팅
    if(do_utils.isEmpty(options.maxFiles)) {
        options.maxFiles = 10;
    }

    // 허용 확장자명
    if(do_utils.isEmpty(options.acceptedFiles)) {
        options.acceptedFiles = ".png,.jpg,.jpeg,.svg,.gif,.bmp,.pdf,.doc,.docx,.xls,.xlsx,.ppt,.pptx,.odt,.ods,.odp,.zip,.rar,.7z,.tar,.gz";
    }

    // Dropzone 중복 방지: 기존 Dropzone이 있을 경우 제거
    let elementId = "#" + options.dropzoneId;
    if (Dropzone.instances.some(instance => instance.element.id === options.dropzoneId)) {
        console.warn(`Dropzone '${options.dropzoneId}'은 이미 초기화되어 있습니다.`);
        return Dropzone.forElement(elementId); // 이미 초기화된 Dropzone 반환
    }

    let dropzone = new Dropzone("#" + options.dropzoneId, {
        url                 : "/file/upload",
        paramName           : "file",                   // 업로드할 파일의 파라미터 이름 설정
        maxFilesize         : 100,                      // 파일 하나당 최대 크기 (MB 단위)
        acceptedFiles       : options.acceptedFiles,    // 허용되는 파일 확장자
        addRemoveLinks      : true,                     // 삭제 링크 추가
        dictDefaultMessage  : "파일을 여기로 드래그하거나 클릭하여 업로드하세요!", // 사용자 메시지
        autoProcessQueue    : false,                    // 자동 업로드 활성화
        parallelUploads     : options.maxFiles,         // 병렬 파일 수
        uploadMultiple      : true,                     // 다중 파일 업로드 활성화
        maxFiles            : options.maxFiles,         // 최대 첨부 파일 개수 설정
        clickable           : true,                     // 클릭을 통한 파일 선택 비활성화
        enableDrop          : true                      // 드래그 앤 드롭 비활성화
    });

    return dropzone;
}

//******************************************************************
//* 여러개의 첨부파일 드랍존 생성
//******************************************************************
fdz.initMultipleDropzones = async function (dropzoneOptionsList) {
    // dropzoneOptionsList가 배열인지 확인
    if (!Array.isArray(dropzoneOptionsList)) {
        console.error("dropzoneOptionsList는 배열이어야 합니다:", dropzoneOptionsList);
        return [];
    }

    let results = [];

    // 각 드랍존 초기화 및 업로드 실행
    const uploadPromises = dropzoneOptionsList.map((options, index) => {
        if (!options.dropzoneId) {
            console.error(`dropzoneOptionsList[${index}]에 dropzoneId가 없습니다:`, options);
            return Promise.resolve();
        }

        // 드랍존 생성
        const dropzoneObj = fdz.createDropzone(options);

        // 파일 업로드 및 combineUuid 처리
        return fdz.initFileUpload(dropzoneObj, options).then((result) => {
            results.push(result);
        });
    });

    // 모든 Dropzone의 업로드 작업이 완료될 때까지 대기
    await Promise.all(uploadPromises);

    console.log("모든 드랍존 업로드 완료", results);
    return results; // 모든 드랍존 결과 반환
};

//******************************************************************
//* 첨부파일 업로드
//******************************************************************
fdz.initFileUpload = function (dropzoneObj, options) {
    // 파일 UUID 리스트
    let fileUuidList = [];
    let result = {};

    // Dropzone 인스턴스의 DOM ID 가져오기
    const dropzoneId = dropzoneObj.element.id;

    // 이벤트 공통 설정
    fdz.bindFileUploadEvents(dropzoneObj, fileUuidList, options);

    // 첨부된 파일이 있는지 확인
    if (dropzoneObj.getQueuedFiles().length === 0) {
        result[dropzoneId] = null; // 첨부 파일이 없을 경우 해당 Dropzone ID에 null 매핑
        return Promise.resolve(result);
    }

    // 파일 업로드 시작
    dropzoneObj.processQueue();

    return new Promise((resolve) => {
        dropzoneObj.on("queuecomplete", function () {
            const combineUuid = fdz.handleQueueComplete(fileUuidList, options, dropzoneObj);

            result[dropzoneId] = combineUuid; // Dropzone ID와 UUID를 매핑
            resolve(result); // 결과 반환
        });
    });
};

//******************************************************************
//* 첨부파일 업로드 핸들링 바인드
//******************************************************************
fdz.bindFileUploadEvents = function (dropzoneObj, fileUuidList, options) {
    // 중복 이벤트 방지: 이전에 등록된 모든 이벤트 제거
    dropzoneObj.off("success");
    dropzoneObj.off("error");
    dropzoneObj.off("queuecomplete");
    dropzoneObj.off("sendingmultiple");

    // 파일 업로드 성공
    dropzoneObj.on("success", function (file, response) {
        if (response.httpStatus === 200) {
            fileUuidList.push(response.data.data); // response.data에서 UUID 추출
        }
    });

    // 파일 업로드 실패
    dropzoneObj.on("error", function (file, errorMessage) {
        console.error("업로드 실패:", errorMessage);
    });

    // 파일 삭제 처리
    dropzoneObj.on("removedfile", function (file) {
        // 필요에 따라 삭제 로직 추가
        console.log("파일 삭제됨:", file.name);
    });

    // 파일 업로드 완료 (중복 데이터 확인)
    dropzoneObj.on("queuecomplete", function () {
        console.log("queuecomplete 이벤트 호출됨:", dropzoneObj.files.length);
    });

    // 다중 파일 전송 이벤트
    dropzoneObj.on("sendingmultiple", function (files, xhr, formData) {
        if(do_utils.isNotEmpty(options.formId)) {
            // 폼 데이터 추가
            const formValues = $("#" + options.formId).serializeArray();
            formValues.forEach(function (item) {
                formData.append(item.name, item.value);
            });
        }

        // 전송할 파일 추가
        files.forEach((file) => {
            formData.append("file", file);
        });
    });
};

//******************************************************************
//* 첨부파일 업로드 프로세스 완료 처리
//******************************************************************
fdz.handleQueueComplete = function (fileUuidList, options, dropzoneObj) {
    let combineUuidValue = "";

    if (fileUuidList.length > 0) {
        combineUuidValue = fileUuidList[0]; // fileUuidList의 첫 번째 값을 설정

        // formId가 있는 경우에만 hidden input 처리
        if (do_utils.isNotEmpty(options.formId)) {
            let $form = $("#" + options.formId);

            if ($form.find("#combineUuid").length === 0) {
                $("<input>")
                    .attr({
                        type: "hidden",
                        id: "combineUuid",
                        name: "combineUuid",
                        value: ""
                    })
                    .appendTo($form);
            }

            // 히든 input 값 설정
            $form.find("#combineUuid").val(combineUuidValue);
        }
    }

    // Dropzone 초기화
    try {
        console.log("Dropzone 초기화 실행 전:", dropzoneObj.files);
        dropzoneObj.removeAllFiles(true); // 업로드된 파일 포함하여 초기화
        console.log("Dropzone 초기화 실행 후:", dropzoneObj.files);
    } catch (error) {
        console.error("Dropzone 초기화 중 에러 발생:", error);
    }

    fileUuidList.length = 0; // 초기화

    // 완료 알림
    do_swal.alert("정상적으로 업로드 되었습니다.", function () {
        // formId와 gridId가 모두 유효한 경우 추가 작업 수행
        if (do_utils.isNotEmpty(options.formId) && do_utils.isNotEmpty(options.gridId)) {
            fdz.fnFileSrchList(options.formId, options.gridId);
        }

        // 업로드 완료 후 체크 함수 호출
        fdz.fnFileUploadCheck();
    });

    return combineUuidValue; // 최종 UUID 반환
};

//******************************************************************
//* 첨부파일 목록 그리드 생성
//******************************************************************
fdz.fnFileListGrid = function(formId, gridId, showDeleteButton = true) {
    // colModel 동적 구성
    let colModel = [
        { name: 'viewFileNm', index: 'viewFileNm', width: 100, sortable: false },
        { name: 'fileSize', index: 'fileSize', width: 100, sortable: false },
        { name: 'fileUuid', index: 'fileUuid', hidden: true, key: true },
        { name: 'combineUuid', index: 'combineUuid', hidden: true }
    ];

    // 삭제 버튼 표시 조건
    if (showDeleteButton) {
        colModel.splice(2, 0, {
            name: 'delYnBtn',
            index: 'delYnBtn',
            width: 50,
            sortable: false,
            ...fdz.fnCommonFileDelYnBtn(formId, gridId)
        });
    }

    // jqGrid 초기화
    $("#" + gridId).jqGrid({
        datatype: "local",
        colNames: showDeleteButton
            ? ['파일명', '사이즈', '삭제', '파일UUID(히든)', '연결고유ID(히든)']
            : ['파일명', '사이즈', '파일UUID(히든)', '연결고유ID(히든)'],
        colModel: colModel,
        paginationEnabled: false,
        onCellSelect: function(rowId, iCol, e) {
            // 현재 그리드의 colModel 가져오기
            let colModel = $(this).getGridParam("colModel");
            let colName = colModel[iCol].name; // 클릭된 열의 이름
            let rowData = $(this).getRowData(rowId);

            // 클릭된 셀이 "viewFileNm"인지 확인
            if (colName === 'viewFileNm') {
                fdz.fnFileDownLoad(formId, rowData);
            }
        },
        rowNum: 0
    });
};

//******************************************************************
//* 첨부파일 다운로드
//******************************************************************
fdz.fnFileDownLoad = function(formId, rowData) {
    let combineUuid = rowData.combineUuid;
    let fileUuid    = rowData.fileUuid;

    let params  = {
        srchCombineUuid: combineUuid,
        srchFileUuid   : fileUuid
    };

    // 폼 태그를 동적으로 생성
    const $form = $('<form>', {
        id: 'fileDownload',
        method: 'POST',               // 파일 요청 방식
        action: '/file/download',     // 파일 다운로드 URL (서버 확인 필요)
        target: '_blank'              // 현재 창에서 요청 처리
    });

    // 전달받은 파라미터 객체를 hidden input 요소로 만들어 폼에 추가
    $.each(params, function(key, value) {
        $('<input>', {
            type: 'hidden',
            name: key,      // 파라미터명
            value: value    // 파라미터 값
        }).appendTo($form);
    });

    // body에 폼을 추가한 뒤 제출하고, 제거 (제거 시 약간의 지연 추가)
    $form.appendTo('body').submit();
    setTimeout(() => {
        $form.remove();
    }, 100);
}

//******************************************************************
//* 첨부파일 삭제버튼 렌더링
//******************************************************************
fdz.fnCommonFileDelYnBtn = function(formId, gridId) {
    return {
        formatter: function(cellValue, options, rowObject) {
            return `<button onclick="fdz.fnCommonFileDelete('${formId}', '${rowObject.fileUuid}', '${gridId}')">삭제</button>`;
        }
    };
}

//******************************************************************
//* 첨부파일 삭제처리
//******************************************************************
fdz.fnCommonFileDelete = function(formId, fileUuid, gridId) {
    let url = "/api/bo/deleteFile";
    let data = {
        srchCombineUuid : $("#" + formId).find("#combineUuid").val(),
        srchFileUuid    : fileUuid
    };
    let callbockFn = function(response) {
        if(response.httpStatus === 200) {
            do_swal.alert("삭제 되었습니다.", function() {
                fdz.fnFileSrchList(formId, gridId);

                // 파일 삭제 완료 후 체크 함수 호출
                fdz.fnFileUploadCheck();
            });
        }
    };

    do_swal.confirm("파일을 삭제 하시겠습니까?", function(isConfirmed) {
        if(isConfirmed) {
            do_ajax.ajax(url, data, callbockFn, false);
        }
    });
}

//******************************************************************
//* 첨부파일 목록 조회
//******************************************************************
fdz.fnFileSrchList = function(formId, gridId) {
    $("#" + gridId).setGridParam({
        url         : "/api/bo/getFileList",
        datatype	: "json",
        postData	: {
            srchCombineUuid : $("#" + formId).find("#combineUuid").val()
        }
    }).trigger("reloadGrid");

    // 조회 완료 후 체크 함수 호출
    fdz.fnFileUploadCheck();
}

fdz.fnFileUploadCheck = function() {

}