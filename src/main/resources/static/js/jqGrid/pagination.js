//******************************************************************
//* 그리드 기본 설정
//******************************************************************
$.jgrid.defaults = $.extend($.jgrid.defaults, {
    datatype: "json"
    , mtype: "POST"
    , rowNum: 10
    , rowList: [10, 20, 50]
    , viewrecords: true
    , height: "auto"
    , autowidth: true          // 부모 요소에 맞게 width 자동 조정
    , shrinkToFit: true          // 칼럼 너비를 비율에 맞게 줄임
    , styleUI: "jQueryUI"
    , locale: "kr"
    , rownumbers: true          // 순번 출력 여부
    , sortable: false          // colModel 마우스 드래그 컬럼 정렬 가능 여부
    , cellsubmit: "clientArray" // 수정된 내용을 로컬 데이터 배열에만 저장
    , multiselect: false        // 그리드 맨 앞에 checkbox 생성 여부
    , loadui : "disable"
    , ajaxGridOptions: {
        async: true
    }
    , postData: {
        offset: 0
        , limit: 10
    }
    , jsonReader: {
        root: "data.rows"
        , page: "page"
        , total: "total"
        , records: "data.records"
        , repeatitems: false
        , id: "id"
    },
    prmNames: {
        page: "page"
        , rows: "rows"
        , sort: "sidx"
        , order: "sord"
        , search: null
        , nd: null
        , id: "id"
    },
    paginationEnabled   : true, // 각 그리드별 페이징 활성화/비활성화 (기본: true)
    gridReSized         : true, // 그리드 리사이즈 활성여부
    loadComplete: function (data) {
        let gridId      = $(this).attr("id");
        let printCntId  = gridId.replace("grid", "printCnt");
        let pagerId     = gridId.replace("grid", "pager");

        // 검색 결과가 없는 경우 한 줄 메시지 추가
        if($(this).jqGrid("getGridParam", "records") === 0) {
            let emptyRow = '<tr id="emptyMsg" class="ui-widget-content jqgrow ui-row-ltr">' +
                '<td colspan="100%" style="text-align: center;">검색 결과가 없습니다.</td>' +
                '</tr>';
            $("#" + gridId + " tbody").append(emptyRow);
        }

        // 각 그리드별로 paginationEnabled 값을 체크
        if ($(this).getGridParam("paginationEnabled") && $("#" + pagerId).length > 0) {
            jqg.drawCustomPagination(gridId, pagerId, printCntId);
        }

        // 그리드 리사이즈 활성여부
        if ($(this).getGridParam("gridReSized") && $("#" + pagerId).length > 0) {
            jqg.bindResizeEvent(gridId);  // 변경된 리사이즈 바인딩 호출
        }

        Spinner.hide(); // 스피너 숨김
    },
    loadError: function (xhr, status, error) {
        Spinner.hide(); // 스피너 숨김

        // 세션 정보가 없으면 로그인 페이지로 이동
        if (xhr.status === 401 && xhr.responseJSON && xhr.responseJSON.resultCode === 'NO_SESSION') {
            do_swal.alert(xhr.responseJSON.resultMsg, () => {
                // 로그인 화면으로 이동
                location.href = "/";
            });
        }
    },
    afterSaveCell: function (rowid, cellname, value, iRow, iCol) {
        let gridId = $(this).attr("id");
        jqg.setCellWithStatus(gridId, rowid);
    },
    beforeSelectRow: function (rowId, e) {
        // multiselect가 활성화된 상태일 경우만 체크박스 클릭 시 셀 편집 방지
        if ($(this).getGridParam("multiselect")) {
            const target = $(e.target);
            return !target.is('input[type="checkbox"]');
        }
        return true; // multiselect가 비활성화인 경우 기본 동작 수행
    },
    onSelectRow: function (rowId, status, e) {
        const $grid = $(this);

        if ($grid.getGridParam("multiselect")) {
            // jqGrid 자체적으로 상태를 유지하므로 추가 작업 불필요
            const selectedIds = $grid.jqGrid('getGridParam', 'selarrrow');
        }
    },
    beforeRequest: function (postData, postDataStr) {
        Spinner.show(); // 스피너 실행
    }
});

//******************************************************************
//* 그리드 이스케이프처리
//******************************************************************
$.fn.fmatter.customSafeText = function(cellvalue) {
    if(do_utils.isEmpty(cellvalue)) {
        cellvalue   = "";
    }

    return do_utils.fnEscapeHtml(cellvalue);
};

//******************************************************************
//* 공통 선언 변수
//******************************************************************
const jqg = {};
jqg.modifiedRows = [];

//******************************************************************
//* 그리드 공통 이스케이프 처리
//******************************************************************
jqg.fnApplyDefaultFormatter = function(colModel) {
    return colModel.map(function(col) {
        const isExcluded    = col.formatter || col.hidden || col.name.endsWith("Chk");

        return isExcluded ? col : {...col, formatter: "customSafeText"};
    });
};

//******************************************************************
//* 창 크기 변경 시 등록될 리사이즈 함수
//******************************************************************
jqg.bindResizeEvent = function (gridId) {
    let $grid = $("#" + gridId);

    // 중복 바인딩 방지
    if ($grid.data("resized-bound")) return;

    $(window).on('resize.' + gridId, function () {
        let $wrapper = $grid.closest(".jqgrid-wrapper");
        let parentWidth = $wrapper.length > 0 ? $wrapper.width() : $grid.parent().width();

        $grid.setGridWidth(parentWidth, true);
    }).trigger('resize');

    // 바인딩 상태 저장
    $grid.data("resized-bound", true);
};

//******************************************************************
//* 페이징 처리
//******************************************************************
jqg.drawCustomPagination = function (gridId, pagerId, containerId) {
    const $grid = $("#" + gridId);                          // 그리드 객체
    const $pager = $("#" + pagerId);                        // 페이저 객체

    const rowNum = parseInt($grid.getGridParam("rowNum"), 10) || 10;  // 출력 건수
    let totalRecords = $grid.getGridParam("records");               // 총 레코드 수
    let totalPages = Math.ceil(totalRecords / rowNum);              // 총 페이지 수
    const currentPage = $grid.getGridParam("page");                   // 현재 페이지 번호

    let start = Math.floor((currentPage - 1) / 10) * 10 + 1;        // 페이지 그룹 시작
    let end = Math.min(start + 9, totalPages);                      // 페이지 그룹 끝

    // 출력 건수 선택 Select Box 생성
    const $rowNumSelect = $(`<select id="rowCountSelect"></select>`)
        .on("change", function () {
            const newRowNum = parseInt($(this).val(), 10);
            jqg.goPage(gridId, 1, newRowNum);                         // 선택 건수 변경 시 첫 페이지로 이동
        });

    // 출력 건수 옵션 추가
    [10, 20, 30, 40, 50].forEach(function (num) {
        $("<option></option>")
            .val(num)
            .text(num + "건")
            .prop("selected", rowNum === num)                         // 현재 출력 건수 설정
            .appendTo($rowNumSelect);
    });

    // 사용자 지정 div에 Select Box 추가
    let $selectContainer;
    if (containerId) {
        // 사용자가 지정한 div가 존재할 경우 찾기
        $selectContainer = $("#" + containerId);
        if ($selectContainer.length === 0) {
            console.error("지정된 containerId에 해당하는 div가 존재하지 않습니다.");
            return; // containerId가 유효하지 않은 경우 종료
        }
    } else {
        // 지정된 div가 없을 경우, 자동 생성
        const $gridWrapper = $grid.closest(".jqgrid-wrapper");
        if (!$gridWrapper.prev(".grid-rowNum-select-container").length) {
            $gridWrapper.before('<div class="grid-rowNum-select-container" style="text-align: left; margin-bottom: 10px;"></div>');
        }
        $selectContainer = $gridWrapper.prev(".grid-rowNum-select-container");
    }

    // Select Box 추가
    $selectContainer.empty();
    $selectContainer.append($rowNumSelect);

    // 페이저 컨테이너 생성
    const $container = $(`
        <div class="component-box mB20">
            <div class="mB10"></div>
            <div class="pagination">
                <ol class="pagination__list"></ol>
            </div>
        </div>
    `);
    const $list = $container.find(".pagination__list");

    // 맨처음 버튼
    $("<li><a href='#' class='page-btn'><img src='/static/images/icon_paging_first.svg' alt='맨처음'/></a></li>")
        .on("click", function (e) {
            e.preventDefault();
            jqg.goPage(gridId, 1, rowNum);
        }).appendTo($list);

    // 이전 버튼
    $("<li><a href='#' class='page-btn'><img src='/static/images/icon_paging_prev.svg' alt='이전'/></a></li>")
        .on("click", function (e) {
            e.preventDefault();
            jqg.goPage(gridId, Math.max(1, currentPage - 1), rowNum);
        }).appendTo($list);

    // 검색결과가 없어도 페이지번호 1생성을 위해 end에 값을 넣어준다.
    if(end === 0) {
        end = 1;
    }

    // 페이지 번호들
    for (let i = start; i <= end; i++) {
        const $pageNum = $("<li><a href='#' class='page-num'></a></li>")
            .find("a")
            .text(i)
            .on("click", (function (page) {
                return function (e) {
                    e.preventDefault();
                    jqg.goPage(gridId, page, rowNum);
                };
            })(i))
            .end();

        if (i === currentPage) { // 현재 페이지 표시
            $pageNum.find("a").addClass("on");
        }

        $pageNum.appendTo($list);
    }

    // 다음 버튼
    $("<li><a href='#' class='page-btn'><img src='/static/images/icon_paging_next.svg' alt='다음'/></a></li>")
        .on("click", function (e) {
            e.preventDefault();
            jqg.goPage(gridId, Math.min(totalPages, currentPage + 1), rowNum);
        }).appendTo($list);

    // 맨끝 버튼
    $("<li><a href='#' class='page-btn'><img src='/static/images/icon_paging_last.svg' alt='맨끝'/></a></li>")
        .on("click", function (e) {
            e.preventDefault();
            jqg.goPage(gridId, totalPages, rowNum);
        }).appendTo($list);

    // 총 페이지 및 총 레코드 수 추가
    $("<li><span>&nbsp;| 총 페이지: " + do_utils.fnAddCommas(totalPages) + " | 총 레코드: " + do_utils.fnAddCommas(totalRecords) + "</span></li>").appendTo($list);

    // 페이저 영역 갱신
    $pager.empty().append($container);
};

//******************************************************************
//* 페이징 이동
//******************************************************************
jqg.goPage = function (gridId, pageNo, rowNum) {
    let $grid = $("#" + gridId);
    let offset = (pageNo - 1) * rowNum;               // 시작 인덱스

    // 기존 postData 읽기
    let oldPostData = $grid.getGridParam("postData");

    // postData가 JSON 문자열일 경우 파싱 (jqGrid 설정에 따라 실제 object인 경우도 있음)
    if (typeof oldPostData === "string") {
        try {
            oldPostData = JSON.parse(oldPostData);
        } catch(e) {
            oldPostData = {};
        }
    }

    // 합쳐서 새로 세팅
    const newPostData = Object.assign({}, oldPostData, {
        offset: offset,
        limit: rowNum
    });

    // 서버에 offset, limit 전달을 위해 postData에 설정
    $grid.setGridParam({
        page: pageNo,
        rowNum: rowNum,
        postData: JSON.stringify(newPostData)
    }).trigger("reloadGrid");
}

//******************************************************************
//* 그리드 행추가
//******************************************************************
jqg.fnGridAddRow = function (gridId, data) {
    data._rowStatus = "C";

    let $grid = $("#" + gridId);

    // 행 추가 시 "검색결과가 없습니다." tr 제거
    let $emptyMsgTr = $grid.find("#emptyMsg");
    if ($emptyMsgTr.length > 0) {
        $emptyMsgTr.remove();
    }

    // 새로운 행 ID 생성
    let newRowId = $.jgrid.randId();

    // 빈 데이터 행 추가
    $grid.addRowData(newRowId, data, "last");

    // 해당 행을 바로 수정 가능하게 만들기
    $grid.jqGrid("editRow", newRowId, true);
}

//******************************************************************
//* 특정 그리드의 편집 중인 셀을 저장하고 종료하는 함수
//******************************************************************
jqg.fnSaveEditingCell = function (gridId) {
    let $grid = $("#" + gridId);
    let iRow = $grid.jqGrid("getGridParam", "iRow");
    let iCol = $grid.jqGrid("getGridParam", "iCol");

    if (iRow != null && iCol != null) {
        $grid.jqGrid("saveCell", iRow, iCol); // 현재 편집 중인 셀 저장
    }
};

//******************************************************************
//* 그리드에 체크박스 렌더링
//******************************************************************
jqg.checkboxFormatter = function (hiddenColName) {
    return {
        editable    : false,                 // 편집 가능
        classes     : "fS0",
        formatter   : function (cellvalue, options, rowObject) {
            cellvalue = rowObject[hiddenColName];
            let checked = (cellvalue === "Y" || cellvalue === "1" || cellvalue === true) ? "checked" : "";
            const id = `${options.rowId}-${options.colModel.index}-${hiddenColName}`;

            let checkboxHtml = '';
            checkboxHtml += `<span class="custom-ck">`;
            checkboxHtml += `    <input type="checkbox" id="${id}" data-gridid="${options.gid}" data-rowid="${options.rowId}" data-hiddencolname="${hiddenColName}" onclick="jqg.fnGridCheckboxClick(this)" ${checked}>`;
            checkboxHtml += `    <label for="${id}"></label>`;
            checkboxHtml += `</span>`;

            return checkboxHtml;
        }
    };
}

jqg.fnGridCheckboxClick = function (obj) {
    let gridId = $(obj).data("gridid");
    let rowId = $(obj).data("rowid");
    let colName = $(obj).data("hiddencolname");
    let value = $(obj).is(":checked") ? "Y" : "N";

    $("#" + gridId).setCell(rowId, colName, value);
    jqg.setCellWithStatus(gridId, rowId);
};

//******************************************************************
//* 그리드행의 상태값 변경
//******************************************************************
jqg.setCellWithStatus = function (gridId, rowId) {
    let $grid = $("#" + gridId);
    let rowData = $grid.getRowData(rowId);

    // 상태값이 C가 아닌 경우에만 U로 세팅
    if (rowData._rowStatus !== "C") {
        $grid.jqGrid("setCell", rowId, "_rowStatus", "U");
    }
}

//******************************************************************
//* 그리드의 추가,수정된 데이터를 추출하여 입력된 url로 저장 처리 한다.
//******************************************************************
jqg.fnSaveGridChangedCells = function (gridId, url, callBackFn) {
    let $grid = $("#" + gridId);

    jqg.fnSaveEditingCell(gridId);

    // 전체 저장모드로 전환
    let rowIds  = $grid.getDataIDs();
    for(let i = 0; i < rowIds.length; i++) {
        $grid.saveRow(rowIds[i]);
    }

    // 수정된 행들을 Object배열로 받아온다.
    let gridModifiedRows = [];
    let allRows = $grid.jqGrid("getRowData");
    allRows.forEach(function (row) {
        if (row._rowStatus === "C" || row._rowStatus === "U") {
            gridModifiedRows.push(row);
        }
    });

    if (gridModifiedRows.length === 0) {
        do_swal.alert("추가 및 수정 데이터가 없습니다.");
    } else {
        // delYnChk에 HTML 코드가 값으로 넘어가는 문제 수정
        gridModifiedRows.forEach(function (row) {
            row.delYnChk = '';
        });

        let params = {
            gridList: gridModifiedRows
        };

        // 등록 ajax 호출
        do_ajax.ajax(url, params, function (result) {
            if (result.httpStatus === 200) {
                do_swal.alert("저장 되었습니다.", typeof callBackFn === "function" && callBackFn());
            }
        });
    }
};

//******************************************************************
//* postData + formData 병합 함수
//******************************************************************
jqg.fnReloadGridWithForm = function (gridId, formId) {
    const $grid = $("#" + gridId);
    const $form = $("#" + formId);

    // 1. 현재 postData 가져오기
    let currentPostData = $.extend({}, $grid.jqGrid('getGridParam', 'postData'));

    // 2. form 값 serialize -> 객체화
    const formArray = $form.serializeArray();
    const formData = {};
    formArray.forEach(({name, value}) => {
        formData[name] = value;
    });

    // 3. 기존 postData + formData 병합
    return $.extend({}, currentPostData, formData);
};

//******************************************************************
//* 그리드에 수정시 달력이 보이는 로직
//******************************************************************
jqg.fnGridEditableDate = function() {
    return {
        edittype    : "text", // 텍스트 필드로 지정
        editoptions : {
            dataInit: function (element) {
                // 동적으로 <input> 태그에 type="date" 속성 추가
                $(element).attr("type", "date");
                $(element).attr("placeholder", "날짜를 선택하세요");
            }
        }
    };
}

//******************************************************************
// 그리드 공통 - 스킵이 필요한 그리드 이벤트 처리
//******************************************************************
jqg.isSkipEvent = function(rowId, e, element) {
    // "검색결과가 없습니다." 클릭 무시
    if (rowId === 'emptyMsg') {
        return true;
    }

    // multiselect 체크박스 클릭 시 onCellSelect 이벤트를 무시
    const target = $(e.target);
    if ($(element).getGridParam("multiselect")) {
        if (target.is('input[type="checkbox"]')) {
            $(element).jqGrid('setSelection', rowId, true);
            return true;
        }
    }
    return false;
}