//******************************************************************
//* 그리드 기본 설정
//******************************************************************
$.jgrid.defaults = $.extend($.jgrid.defaults, {
    datatype        : "json"
    , mtype         : "POST"
    , rowNum        : 10
    , rowList       : [10, 20, 50]
    , viewrecords   : true
    , height        : "auto"
    , autowidth     : true          // 부모 요소에 맞게 width 자동 조정
    , shrinkToFit   : true          // 칼럼 너비를 비율에 맞게 줄임
    , styleUI       : "jQueryUI"
    , locale        : "kr"
    , rownumbers    : true          // 순번 출력 여부
    , sortable      : true          // colModel 마우스 드래그 컬럼 정렬 가능 여부
    , cellsubmit	: "clientArray" // 수정된 내용을 로컬 데이터 배열에만 저장
    , postData      : {
        offset  : 0
        , limit : 10
    }
    , jsonReader    : {
        root            : "data.rows"
        , page          : "page"
        , total         : "total"
        , records       : "data.records"
        , repeatitems   : false
        , id            : "id"
    },
    prmNames: {
        page        : "page"
        , rows      : "rows"
        , sort      : "sidx"
        , order     : "sord"
        , search    : null
        , nd        : null
        , id        : "id"
    },
    paginationEnabled   : true, // 각 그리드별 페이징 활성화/비활성화 (기본: true)
    loadComplete: function (data) {
        //console.log("===============================");
        //console.log(data);
        //console.log("===============================");

        let gridId = $(this).attr("id");
        let pagerId = gridId.replace("grid", "pager");

        // 각 그리드별로 paginationEnabled 값을 체크
        if ($(this).getGridParam("paginationEnabled") && $("#" + pagerId).length > 0) {
            jqg.drawCustomPagination(gridId, pagerId);
        }

        jqg.bindResizeEvent(gridId);  // 변경된 리사이즈 바인딩 호출
    },
    loadError: function (xhr, status, error) {
        console.error("데이터 로드 에러:", error); // 데이터 로드 확인
    },
    afterSaveCell: function (rowid, cellname, value, iRow, iCol) {
        let gridId = $(this).attr("id");
        jqg.setCellWithStatus(gridId, rowid);
    }
});

//******************************************************************
//* 공통 선언 변수
//******************************************************************
const jqg       = {};
jqg.modifiedRows = [];

//******************************************************************
//* 창 크기 변경 시 등록될 리사이즈 함수
//******************************************************************
jqg.bindResizeEvent = function(gridId) {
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
jqg.drawCustomPagination = function(gridId, pagerId) {
    let $grid           = $("#" + gridId);
    let $pager          = $("#" + pagerId);
    let rowNum = parseInt($grid.getGridParam("rowNum"), 10) || 10;  // 기본 10
    let totalRecords    = $grid.getGridParam("records");   //총 레코드 수
    let totalPages      = Math.ceil(totalRecords / rowNum);
    let currentPage     = $grid.getGridParam("page");       // 현재 페이지 번호


    let $container = $("<div></div>");

    let start = Math.floor((currentPage - 1) / 10) * 10 + 1;  // 페이지 그룹 시작 번호
    let end   = Math.min(start + 9, totalPages);             // 페이지 그룹 끝 번호

    // << <
    if (currentPage > 1) {
        $("<button>&lt;&lt;</button>")
            .on("click", function () { jqg.goPage(gridId, 1, rowNum); })
            .appendTo($container);

        $("<button>&lt;</button>")
            .on("click", function () { jqg.goPage(gridId, currentPage - 1, rowNum); })
            .appendTo($container);
    }

    // 페이지 번호들
    for (let i = start; i <= end; i++) {
        $("<button></button>")
            .text(i)
            .css("font-weight", i === currentPage ? "bold" : "normal")
            .on("click", (function (page) {
                return function () {
                    jqg.goPage(gridId, page, rowNum);
                };
            })(i))
            .appendTo($container);
    }

    // > >>
    if (currentPage < totalPages) {
        $("<button>&gt;</button>")
            .on("click", function () { jqg.goPage(gridId, currentPage + 1, rowNum); })
            .appendTo($container);

        $("<button>&gt;&gt;</button>")
            .on("click", function () { jqg.goPage(gridId, totalPages, rowNum); })
            .appendTo($container);
    }

    // 페이지당 행수 선택 드롭다운
    let $rowNumSelect = $("<select></select>").on("change", function () {
        let newRowNum = parseInt($(this).val(), 10) || 10;
        jqg.goPage(gridId, 1, newRowNum);
    });

    [10, 20, 30, 40, 50].forEach(function (num) {
        $("<option></option>")
            .val(num)
            .text(num + "건")
            .prop("selected", rowNum === num)
            .appendTo($rowNumSelect);
    });

    // 총 페이지, 총 레코드
    $("<span></span>").html("&nbsp; | &nbsp; 총 페이지: " + totalPages).appendTo($container);
    $("<span></span>").html("&nbsp; | &nbsp; 총 레코드: " + totalRecords).appendTo($container);

    // 행수 선택 박스 추가
    $rowNumSelect.appendTo($container);

    // 페이저 영역 갱신
    $pager.empty().append($container);
}

//******************************************************************
//* 페이징 이동
//******************************************************************
jqg.goPage = function(gridId, pageNo, rowNum) {
    let $grid = $("#" + gridId);
    let offset = (pageNo - 1) * rowNum;               // 시작 인덱스

    // 서버에 offset, limit 전달을 위해 postData에 설정
    $grid.setGridParam({
        page        : pageNo,
        rowNum      : rowNum,
        postData    : {
            offset  : offset,
            limit   : rowNum
        }
    }).trigger("reloadGrid");
}

//******************************************************************
//* 그리드 행추가
//******************************************************************
jqg.fnGridAddRow = function(gridId, data) {
    data._rowStatus = "C";

    let $grid = $("#" + gridId);
    let newRowId = $grid.getGridParam("reccount");
    $grid.addRowData(newRowId + 1, data, "last");
}

//******************************************************************
//* 특정 그리드의 편집 중인 셀을 저장하고 종료하는 함수
//******************************************************************
jqg.fnSaveEditingCell = function(gridId) {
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
jqg.checkboxFormatter = function(hiddenColName) {
    return {
        editable        : false,                 // 편집 가능
        formatter       : function(cellvalue, options, rowObject) {
            cellvalue = rowObject[hiddenColName];
            let checked = (cellvalue === "Y" || cellvalue === "1" || cellvalue === true) ? "checked" : "";
            return `<input type="checkbox" 
                       class="grid-formatter-checkbox" 
                       data-gridid="${options.gid}" 
                       data-rowid="${options.rowId}" 
                       data-hiddencolname="${hiddenColName}" 
                       onclick="jqg.fnGridCheckboxClick(this)" 
                       ${checked}
                    >`;
        }
    };
}

jqg.fnGridCheckboxClick = function(obj) {
    let gridId  = $(obj).data("gridid");
    let rowId   = $(obj).data("rowid");
    let colName = $(obj).data("hiddencolname");
    let value   = $(obj).is(":checked") ? "Y" : "N";

    $("#" + gridId).setCell(rowId, colName, value);
    jqg.setCellWithStatus(gridId, rowId);
};

//******************************************************************
//* 그리드행의 상태값 변경
//******************************************************************
jqg.setCellWithStatus = function(gridId, rowId) {
    let $grid = $("#" + gridId);
    let rowData = $grid.getRowData(rowId);

    // 상태값이 C가 아닌 경우에만 U로 세팅
    if(rowData._rowStatus !== "C") {
        $grid.jqGrid("setCell", rowId, "_rowStatus", "U");
    }
}

//******************************************************************
//* 그리드의 추가,수정된 데이터를 추출하여 입력된 url로 저장 처리 한다.
//******************************************************************
jqg.fnSaveGridChangedCells = function(gridId, url, callBackFn) {
    const $grid = $("#" + gridId);

    jqg.fnSaveEditingCell(gridId);	// 특정 버튼 클릭 발생 시 그리드 편집 자동 종료

    let gridModifiedRows = [];	// 수정된 행들을 Object배열로 받아온다.
    let allRows = $grid.jqGrid("getRowData");
    allRows.forEach(function(row) {
        if(row._rowStatus === "C" || row._rowStatus === "U") {
            gridModifiedRows.push(row);
        }
    });

    if(gridModifiedRows.length === 0) {
        do_swal.alert("추가 및 수정 데이터가 없습니다.");
    } else {
        let params		= {
            gridList	: gridModifiedRows
        };

        // 등록 ajax 호출
        do_ajax.ajax(url, params, function(result) {
            if(result.httpStatus === 200) {
                do_swal.alert("저장 되었습니다.", typeof callBackFn === "function" && callBackFn());
            }
        });
    }
};