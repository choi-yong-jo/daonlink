const MultiDropzoneManager = (function () {
    /**
     * 파일 업로드 기능을 위한 기본 구성 옵션입니다.
     *
     * @property {string} url - 파일이 업로드될 서버 엔드포인트입니다.
     * @property {string} paramName - 업로드된 파일의 매개변수 이름입니다.
     * @property {number} maxFilesize - 파일당 허용되는 최대 파일 크기(MB)입니다.
     * @property {string} acceptedFiles - 허용되는 파일 형식을 쉼표로 구분하여 나열한 목록입니다.
     * @property {string} dictRemoveFile - 파일 제거 버튼에 표시되는 텍스트입니다.
     * @property {boolean} addRemoveLinks - 파일 제거 버튼을 활성화할지 여부를 결정합니다.
     * @property {string} dictMaxFilesExceeded - 최대 파일 개수를 초과했을 때 표시되는 메시지입니다(비어 있으면 비활성화).
     * @property {string} dictDefaultMessage - 업로드 영역에 표시되는 기본 메시지입니다.
     * @property {boolean} autoProcessQueue - 파일 추가 시 자동으로 업로드할지 여부를 지정합니다.
     * @property {number} parallelUploads - 동시에 업로드할 파일 수입니다.
     * @property {boolean} uploadMultiple - 단일 요청에서 여러 파일 업로드를 활성화 또는 비활성화합니다.
     * @property {number} maxFiles - 업로드할 수 있는 최대 파일 수입니다.
     * @property {boolean} clickable - 업로드 영역을 클릭하여 파일 브라우저를 열 수 있는지 여부를 결정합니다.
     */
    const defaultOptions = {
        url: "/api/common/file/upload",
        paramName: "file",
        maxFilesize: 10, // 파일 하나당 최대 크기 (MB)
        acceptedFiles: ".png,.jpg,.jpeg,.svg,.gif,.bmp,.pdf,.doc,.docx,.xls,.xlsx,.ppt,.pptx,.odt,.ods,.odp,.zip,.rar,.7z,.tar,.gz,.hwp,.hwpx",
        dictRemoveFile: "파일삭제", // 삭제 버튼 텍스트 변경
        addRemoveLinks: true,   // 파일 삭제 버튼 활성화
        dictMaxFilesExceeded: "",  // 파일 초과 메시지 제거
        dictDefaultMessage: "파일을 여기에 드래그하거나 클릭하여 업로드하세요!",
        autoProcessQueue: false, // 자동 업로드 비활성화
        parallelUploads: 100, // 병렬 파일 업로드 수
        uploadMultiple: true, // 다중 업로드 활성화
        maxFiles: 10, // 최대 첨부 파일 수
        clickable: true
    };

    /**
     * 드롭존 매핑을 나타냅니다.
     *
     * `dropzones` 변수는 키와 값 쌍을 저장하기 위한 Map입니다.
     * 여기서 키는 드롭존의 고유 식별자 또는 이름을 나타내고, 값은
     * 각 드롭존에 대한 관련 데이터, 구성 또는 메타데이터를 저장합니다.
     *
     * 이 변수는 드래그 앤 드롭 기능이 포함된 시나리오에서 사용할 수 있으며,
     * 애플리케이션 내에서 여러 드롭존 영역을 관리하는 데 사용할 수 있습니다.
     */
    const dropzones = new Map();

    /**
     * 주어진 ID와 연결된 기존 Dropzone 인스턴스를 삭제하고, 관련된 모든 파일을 제거하고,
     * DOM 수정 사항을 지우고, dropzone 요소를 기본 상태로 재설정합니다.
     *
     * @param {string} dropzoneId - 삭제할 dropzone의 ID입니다.
     * @return {void} 이 함수는 값을 반환하지 않습니다.
     */
    function dropzoneDestroy(dropzoneId) {
        // 기존 드랍존 전체 초기화
        if (dropzones.has(dropzoneId)) {
            const existingDropzone = dropzones.get(dropzoneId);

            // 1. 기존 파일 제거 (업로드 대기와 업로드된 모든 파일 제거)
            existingDropzone.removeAllFiles(true);

            // 2. Dropzone 인스턴스 제거
            existingDropzone.destroy();
            dropzones.delete(dropzoneId);

            console.log(`Dropzone '${dropzoneId}' 초기화: 기존 인스턴스와 파일 목록을 삭제했습니다.`);
        }

        // Dropzone DOM 상태 초기화
        const dropzoneElement = document.getElementById(dropzoneId);
        if (dropzoneElement) {
            // Dropzone이 DOM에 추가한 HTML/CSS 상태 초기화
            dropzoneElement.classList.remove("dz-started", "dz-clickable");
            dropzoneElement.innerHTML = ""; // 내부 HTML 제거
        }
    }

    /**
     * 파일 업로드를 처리하기 위한 Dropzone 인스턴스를 초기화합니다.
     * 지정된 ID를 가진 Dropzone이 이미 존재하는 경우, 새 인스턴스를 생성하는 대신 기존 인스턴스를 반환합니다.
     *
     * @param {string} dropzoneId - Dropzone 컨테이너 요소의 고유 식별자입니다.
     * @param {object} [options={}] - Dropzone 인스턴스의 선택적 구성 옵션입니다.
     * @param {object} [events={}] - Dropzone 인스턴스에 바인딩할 이벤트 핸들러입니다.
     * @param {object} [additionalParams={}] - 파일 업로드 요청에 포함할 추가 매개변수입니다.
     * @return {Dropzone} 제공된 식별자에 해당하는 초기화된 Dropzone 인스턴스입니다.
     */
    function initDropzone(dropzoneId, options = {}, events = {}, additionalParams = {}) {
        dropzoneDestroy(dropzoneId);

        // 새로운 옵션 설정
        const finalOptions = {
            ...defaultOptions,
            ...options,
            params: { ...additionalParams } // 추가 데이터 전달
        };

        // 새로운 Dropzone 생성
        const dropzone = new Dropzone(`#${dropzoneId}`, finalOptions);

        // 파일초과 이벤트에서 파일 삭제 처리 추가
        dropzone.on("maxfilesexceeded", (file) => {
            dropzone.removeFile(file); // 초과 파일 삭제
            console.warn(`최대 파일 개수를 초과하여 '${file.name}' 파일이 삭제되었습니다.`);
            do_swal.alert(`최대 ${dropzone.options.maxFiles}개의 파일만 업로드할 수 있습니다.`);
        });

        // Dropzone 캐시에 등록
        dropzones.set(dropzoneId, dropzone);

        // additionalParams.atchmflCnncUuid 있는 경우 파일을 Dropzone에 미리 로드
        if (additionalParams.atchmflCnncUuid) {
            console.log(`atchmflCnncUuid '${additionalParams.atchmflCnncUuid}'를 사용해 Dropzone에 파일을 로드합니다.`);
            loadFilesToDropzone(dropzoneId, additionalParams.atchmflCnncUuid);
        }

        // 이벤트 바인딩
        bindEvents(dropzone, {
            ...events,
            sendingmultiple: (files, xhr, formData) => {
                // 추가 데이터 전달 (jQuery를 사용하여 additionalParams 처리)
                $.each(additionalParams, function(key, value) {
                    formData.append(key, value);
                });

                // 전송할 파일 추가
                files.forEach((file) => {
                    formData.append("file", file);
                });
            }
        });

        return dropzone;
    }

    /**
     * Dropzone 인스턴스에 이벤트 핸들러를 바인딩하여 기본 이벤트 처리 동작을 사용자 지정할 수 있도록 합니다.
     *
     * @param {Object} dropzone - 이벤트가 바인딩될 Dropzone 인스턴스입니다.
     * @param {Object} [customEvents={}] - 기본 동작을 재정의하는 사용자 지정 이벤트 핸들러 집합입니다.
     * @param {Function} [customEvents.success] - 파일이 성공적으로 업로드될 때 실행되는 콜백입니다.
     * @param {Function} [customEvents.error] - 파일 업로드가 실패할 때 실행되는 콜백입니다.
     * @param {Function} [customEvents.removedfile] - 파일이 Dropzone에서 제거될 때 실행되는 콜백입니다.
     * @return {void} 이 함수는 값을 반환하지 않습니다.
     */
    function bindEvents(dropzone, customEvents = {}) {
        const defaultEvents = {
            success: (file, response) => {
                if(response.httpStatus === 200) {
                    if (response && response.resultData.atchmflCnncUuid) {
                        file.serverUuid = response.resultData.atchmflCnncUuid;
                    }
                }
            },
            error: (file, errorMessage) => {
                console.error(`파일 업로드 실패:`, file.name, errorMessage);
            },
            removedfile: async (file) => {

            }
        };

        const events = { ...defaultEvents, ...customEvents };
        Object.entries(events).forEach(([event, handler]) => {
            dropzone.on(event, handler);
        });
    }

    /**
     * 여러 드롭존에서 대기 중인 모든 파일을 업로드합니다. 각 드롭존은 개별적으로 처리되어
     * 모든 파일의 업로드 상태를 수집합니다. 모든 드롭존의 모든 파일이 업로드되면
     * 제공된 콜백이 지정된 경우 결과와 함께 호출됩니다.
     *
     * @param {Function} [콜백] - 모든 파일이 업로드되면 실행할 선택적 콜백 함수입니다.
     * 콜백은 업로드 결과 배열을 인수로 받습니다.
     * @return {Promise<Array>} 결과 배열로 확인되는 프라미스입니다. 각 결과에는
     * `dropzoneId`, `serverUuid`(사용 가능한 경우) 및 파일 상태 배열이 포함됩니다.
     */
    async function uploadAll(callback) {
        const allFilesPromises = [];

        for (const [dropzoneId, dropzone] of dropzones.entries()) {
            // Dropzone에 대기 중인 파일이 있는 경우
            if (dropzone.getQueuedFiles().length > 0) {
                const promise = new Promise((resolve) => {
                    let serverUuid = null; // 서버에서 받는 Dropzone 고유 UUID
                    const filesState = []; // 개별 파일 상태 캐싱

                    // 각 파일의 업로드 결과 수집
                    dropzone.on("success", (file, response) => {
                        // 전체 dropzone의 serverUuid를 캐싱
                        if (response?.httpStatus === 200 && response.resultData?.atchmflCnncUuid) {
                            serverUuid = response.resultData.atchmflCnncUuid; // 서버 응답 UUID
                        }

                        // 파일 단위 상태 구성
                        filesState.push({
                            name: file.name,
                            size: file.size,
                            status: file.status,
                        });
                    });

                    // 에러 처리 시 파일 상태 기록
                    dropzone.on("error", (file) => {
                        filesState.push({
                            name: file.name,
                            size: file.size,
                            status: "error",
                        });
                    });

                    // 모든 파일 업로드 완료시 최종 반환값 구성
                    dropzone.on("queuecomplete", () => {
                        resolve({
                            dropzoneId,
                            serverUuid,
                            files: filesState,
                        });
                    });

                    // 업로드 프로세스 시작
                    dropzone.processQueue();
                });

                allFilesPromises.push(promise);
            }
        }

        // 모든 Dropzone 업로드 완료 후 처리
        return Promise.all(allFilesPromises).then((results) => {
            if (callback) callback(results);
            return results; // 결과 반환
        });
    }

    /**
     * 주어진 atchmflCnncUuid 기반으로 지정된 Dropzone에 파일 목록을 로드합니다.
     *
     * @param {string} dropzoneId - 파일로 채울 Dropzone 요소의 ID입니다.
     * @param {string} atchmflCnncUuid - 서버에서 파일 목록을 가져오는 데 사용되는 UUID입니다.
     * @return {void} 이 함수는 값을 반환하지 않습니다. 결과에 따라 성공 또는 오류 메시지를 콘솔에 기록합니다.
     */
    function loadFilesToDropzone(dropzoneId, atchmflCnncUuid) {
        if (!dropzoneId || !atchmflCnncUuid) {
            console.error("필수 매개변수(dropzoneId, atchmflCnncUuid)가 부족합니다.");
            return;
        }

        let url = "/api/common/file/fileList";
        let params = {
            atchmflCnncUuid: atchmflCnncUuid
        };

        // 콜백 함수: 파일 리스트와 Dropzone 목록 채우기
        let callbackFn = function (response) {
            if (response && response.resultData && Array.isArray(response.resultData.fileList)) {
                populateFiles(dropzoneId, response.resultData.fileList);
                console.log(`Dropzone '${dropzoneId}'에 파일 리스트를 성공적으로 추가했습니다.`);
            } else {
                console.error("파일 리스트가 비어 있거나 잘못된 서버 응답입니다.");
            }
        };

        // AJAX 호출
        do_ajax.ajax(url, params, callbackFn, false);
    }

    /**
     * 지정된 Dropzone 인스턴스에 파일 목록을 채우고, 파일 미리보기를 설정하고,
     * 다운로드 클릭 이벤트를 설정하고, 파일 크기 제한을 적용합니다.
     *
     * @param {string} dropzoneId - 파일을 추가할 Dropzone 인스턴스의 고유 식별자입니다.
     * @param {Array<Object>} files - Dropzone 인스턴스에 채워질 파일 객체의 배열입니다.
     * 각 파일 객체는 다음 속성을 포함해야 합니다.
     * - {string} viewFileNm: 사용자에게 표시되는 파일의 표시 이름입니다.
     * - {number} fileSize: 파일 크기(바이트)입니다.
     * - {string} atchmflCnncUuid: 파일과 연결된 결합된 UUID입니다.
     * - {string} fileUuid: 파일의 고유 식별자입니다.
     *
     * @return {void} 아무것도 반환하지 않습니다. 파일 미리보기 및 클릭 이벤트를 추가하여 지정된 Dropzone 인스턴스를 직접 조작합니다.
     */
    function populateFiles(dropzoneId, files) {
        const dropzone = dropzones.get(dropzoneId);
        if (!dropzone) {
            console.error(`Dropzone '${dropzoneId}'이(가) 초기화되지 않았습니다.`);
            return;
        }

        files.forEach((file) => {
            // Dropzone 파일 크기 검사 추가
            if (file.fileSize > dropzone.options.maxFilesize * 1024 * 1024) {
                console.warn(`${file.viewFileNm} 파일은 최대 크기(${dropzone.options.maxFilesize}MB)를 초과합니다.`);
                return; // 해당 파일 추가 생략
            }

            const mockFile = {
                name            : file.viewFileNm,  // 사용자에게 표시할 파일 이름
                size            : file.fileSize,     // 파일 크기
                atchmflCnncUuid : file.atchmflCnncUuid,
                fileUuid        : file.fileUuid
            };

            // 1. Dropzone에 추가된 파일로 MockFile 등록
            dropzone.emit("addedfile", mockFile);
            dropzone.emit("complete", mockFile);

            // 2. Dropzone 내부 파일 배열에 수동 추가
            dropzone.files.push(mockFile);

            // **프리뷰 요소에 클릭 이벤트 추가 (썸네일이 없어도 작동)**
            const $previewElement = $(mockFile.previewElement); // Dropzone 전체 프리뷰 요소

            if ($previewElement) {
                // 기존 버튼 제거 (기본 Dropzone의 delete 버튼 비활성화)
                $previewElement.find(".dz-remove").remove();

                // 허용 확장자 배열 (소문자)
                const previewableExtensions = ['jpg', 'jpeg', 'png', 'gif', 'pdf', 'txt'];

                // 확장자 추출 (파일명에 . 이 여러개 있으면 마지막만)
                const ext = file.viewFileNm.split('.').pop().toLowerCase();
                const isPreviewable = previewableExtensions.includes(ext);

                //******************************************************************
                //* 새 "미리보기" 버튼 생성
                //******************************************************************
                if(isPreviewable) {
                    const filePrevewButton = $(`<button type="button">미리보기</button>`);
                    filePrevewButton.addClass("custom-preView-button");
                    filePrevewButton.css({
                        marginTop: "10px",
                        display: "inline-block",
                        cursor: "pointer",
                        color: "#fff",
                        backgroundColor: "#3a63de",
                        border: "none",
                        padding: "5px 10px",
                        borderRadius: "3px"
                    });

                    // 클릭 이벤트 추가
                    filePrevewButton.on("click", async () => {
                        // 이벤트 버블링 방지 (상위 요소의 클릭 이벤트가 트리거되지 않음)
                        event.stopPropagation();
                        fnFilePrevew(file.atchmflCnncUuid, file.fileUuid);
                    });

                    // 새 버튼을 프리뷰 요소에 추가
                    //$previewElement.append(filePrevewButton);
                }

                //******************************************************************
                //* 새 "파일삭제" 버튼 생성
                //******************************************************************
                const deleteButton = $(`<button type="button">파일삭제</button>`);
                deleteButton.addClass("custom-delete-button btnDelete");
                deleteButton.css({
                    marginTop: "10px",
                    marginLeft: "10px",
                    display: "inline-block",
                    cursor: "pointer",
                    color: "#fff",
                    backgroundColor: "#d9534f",
                    border: "none",
                    padding: "5px 10px",
                    borderRadius: "3px"
                });

                // 클릭 이벤트 추가
                deleteButton.on("click", async () => {
                    // 이벤트 버블링 방지 (상위 요소의 클릭 이벤트가 트리거되지 않음)
                    event.stopPropagation();

                    do_swal.confirm("이 파일을 삭제하시겠습니까?", function (isConfirmed) {
                        if (isConfirmed) {
                            // 동작: 서버에서 파일 삭제
                            try {
                                deleteFile(dropzone, file.atchmflCnncUuid, file.fileUuid);
                                // 제거 작업 성공 시 Dropzone에서 파일 제거
                                dropzone.removeFile(mockFile);
                                console.log(`파일 '${mockFile.name}'이 삭제되었습니다.`);
                            } catch (error) {
                                console.error("파일 삭제 중 오류가 발생했습니다:", error);
                                do_swal.alert("파일 삭제에 실패했습니다. 다시 시도해주세요.");
                            }
                        } else {
                            console.log("파일 삭제가 취소되었습니다.");
                        }
                    });
                });

                // 새 버튼을 프리뷰 요소에 추가
                $previewElement.append(deleteButton);
            }

            // 프리뷰 요소에 커서 및 클릭 이벤트 추가
            $previewElement.css("cursor", "pointer"); // 포인터 커서 설정
            $previewElement.on("click", function () {
                if (file.fileUuid) {
                    // UUID로 다운로드 트리거
                    downloadFile(file.atchmflCnncUuid, file.fileUuid);
                } else {
                    console.error("파일 UUID가 존재하지 않습니다.");
                }
            });
        });

        // 서버 파일 수를 Dropzone maxFiles에서 차감
        if (dropzone.options.maxFiles >= files.length) {
            dropzone.options.maxFiles -= files.length;
        } else {
            dropzone.options.maxFiles = 0; // 음수 방지
        }
    }

    /**
     * 제공된 매개변수를 사용하여 동적으로 양식을 생성하고 제출하여 파일 다운로드를 시작합니다.
     *
     * @param {string} atchmflCnncUuid - 조합 엔터티에 해당하는 고유 식별자입니다.
     * @param {string} fileUuid - 다운로드할 파일에 해당하는 고유 식별자입니다.
     * @return {void} 값을 반환하지 않습니다. 부작용으로 파일 다운로드가 시작됩니다.
     */
    function downloadFile(atchmflCnncUuid, fileUuid) {
        do_swal.confirm("다운로드 하시겠습니까?", function(isConfirmed) {
            if(isConfirmed) {
                let params  = {
                    srchAtchmflCnncUuid: atchmflCnncUuid,
                    srchFileUuid   : fileUuid
                };

                // 폼 태그를 동적으로 생성
                const $form = $('<form>', {
                    id: 'fileDownload',
                    method: 'GET',               // 파일 요청 방식
                    action: '/api/common/file/fileDownload',     // 파일 다운로드 URL (서버 확인 필요)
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
        });
    }

    /**
     * 첨부파일 미리보기
     */
    function fnFilePrevew(atchmflCnncUuid, fileUuid) {
        // 쿼리스트링 조립
        const params = new URLSearchParams({
            srchAtchmflCnncUuid: atchmflCnncUuid,
            srchFileUuid: fileUuid
        }).toString();

        // URL 조합
        const url = '/api/common/file/filePrevew?' + params;

        // 새 창 열기 (필요시 옵션 조정)
        window.open(url, 'filePreview_' + Date.now(), 'width=900,height=700,scrollbars=yes,resizable=yes');
    }

    /**
     * 제공된 UUID를 사용하여 지정된 파일을 삭제하고, 성공 시 Dropzone 구성을 업데이트합니다.
     *
     * @param {Object} dropzone - 파일 및 구성을 관리하는 Dropzone 객체입니다.
     * @param {string} atchmflCnncUuid - 파일과 관련된 결합된 엔터티의 고유 식별자입니다.
     * @param {string} fileUuid - 삭제할 파일의 고유 식별자입니다.
     * @return {Promise<void>} 파일 삭제 프로세스가 완료되면 확인되는 promise입니다.
     */
    async function deleteFile(dropzone, atchmflCnncUuid, fileUuid) {
        try {
            let url = "/api/common/file/fileDelete";
            let params = {
                srchAtchmflCnncUuid: atchmflCnncUuid,
                srchFileUuid   : fileUuid
            }
            let callbockFn = function(response) {
                if(response.httpStatus === 200) {
                    do_swal.alert("파일이 삭제 되었습니다.");

                    // Dropzone에서 파일 개수 증가 처리
                    if (dropzone.options.maxFiles !== null) {
                        dropzone.options.maxFiles += 1; // maxFiles 제한값 증가
                    }

                    console.log("파일 삭제 후 업로드 가능한 파일 개수가 증가했습니다.");
                }
            };

            do_ajax.ajax(url, params, callbockFn, false);
        } catch (err) {
            console.error("파일 삭제 도중 오류 발생:", err);
            throw err;
        }
    }

    /**
     * 드롭존 작업의 결과를 특정 키-값 구조로 형식화합니다.
     *
     * @param {Array} results - 각각 `dropzoneId` 및 `serverUuid` 속성을 포함하는 결과 객체의 배열입니다.
     * @return {Array} 각 객체가 `dropzoneId`를 해당 `serverUuid`에 매핑하는 객체의 배열입니다.
     */
    function formatDropzoneResults(results) {
        return results.map(result => {
            return {
                [result.dropzoneId]: result.serverUuid
            };
        });
    }

    /**
     * 지정된 열로 파일 목록을 표시하도록 jqGrid 테이블을 구성하고 파일 다운로드 기능을 활성화합니다.
     *
     * @param {Object} gridObj - 구성할 jqGrid 객체입니다.
     * @param {string} atchmflCnncUuid - 파일 목록을 필터링하는 데 사용되는 고유 식별자입니다.
     * @return {void} 이 메서드는 값을 반환하지 않습니다.
     */
    function fnFileListGrid(gridObj) {
        gridObj.jqGrid({
            datatype    : "local",
            colNames    : ['파일명', '사이즈', '파일UUID(히든)', '연결고유ID(히든)'],
            colModel    : [
                { name: 'viewFileNm',       index: 'viewFileNm',        width: 100,     sortable: false },
                { name: 'fileSize',         index: 'fileSize',          width: 100,     sortable: false },
                { name: 'fileUuid',         index: 'fileUuid',          hidden: true,   key: true },
                { name: 'atchmflCnncUuid',  index: 'atchmflCnncUuid',   hidden: true    }
            ],
            paginationEnabled: false,
            onCellSelect: function(rowId, iCol, e) {
                // 현재 그리드의 colModel 가져오기
                let colModel = $(this).getGridParam("colModel");
                let colName = colModel[iCol].name; // 클릭된 열의 이름
                let rowData = $(this).getRowData(rowId);

                // 클릭된 셀이 "viewFileNm"인지 확인
                if (colName === 'viewFileNm') {
                    downloadFile(rowData.atchmflCnncUuid, rowData.fileUuid);
                }
            },
            rowNum: 0
        });
    }

    /**
     * 제공된 결합 UUID를 기반으로 파일 목록을 가져오고 표시하도록 그리드 객체를 업데이트합니다.
     *
     * @param {Object} gridObj - 파일 목록 데이터로 업데이트 및 다시 로드될 그리드 객체입니다.
     * @param {string} 결합 Uuid - 파일 목록을 검색하는 데 사용되는 고유 식별자입니다.
     * @return {void} 이 함수는 값을 반환하지 않습니다.
     */
    function fnFileSrchList(gridObj, atchmflCnncUuid) {
        gridObj.setGridParam({
            url         : "/api/bo/getFileList",
            datatype	: "json",
            postData	: {
                srchAtchmflCnncUuid : atchmflCnncUuid
            }
        }).trigger("reloadGrid");
    }

    /**
     * 특정 dropzoneId로 업로드 대기중인 파일이 있는지 확인합니다.
     *
     * @param {string} dropzoneId - 확인할 Dropzone의 고유 ID입니다.
     * @return {boolean} 업로드 대기중인 파일이 있으면 true, 없으면 false를 반환합니다.
     */
    function hasQueuedFiles(dropzoneId) {
        const dropzone = dropzones.get(dropzoneId);

        if (!dropzone) {
            console.error(`Dropzone '${dropzoneId}'이(가) 초기화되지 않았습니다.`);
            return false;
        }

        // 업로드 대기 파일을 확인
        const queuedFiles = dropzone.getQueuedFiles();
        return queuedFiles.length > 0;
    }

    return {
        initDropzone,           // 기본 세팅
        uploadAll,              // 일괄 업로드
        loadFilesToDropzone,    // 목록 조회
        formatDropzoneResults,  // Dropzone 결과 데이터를 원하는 형식으로 변환
        fnFileListGrid,         // 첨부파일 목록 조회용 그리드 생성
        fnFileSrchList,         // 첨부파일 목록 조회
        hasQueuedFiles          // 업로드 대기중 파일이 있는지 확인
    };
})();