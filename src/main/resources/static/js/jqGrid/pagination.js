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
    , autowidth     : true
    , shrinkToFit   : true
    , styleUI       : "jQueryUI"
    , locale        : "kr"
    , rownumbers    : true
    , sortable      : true      // colModel 마우스 드래그 컬럼 정렬 가능 여부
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
    loadComplete: function (data) {
        //console.log(data);

        let gridId = $(this).attr("id");
        let pagerId = gridId.replace("grid", "pager");
        if ($("#" + pagerId).length > 0) {
            jqg.drawCustomPagination(gridId, pagerId);
        }
    }
});


//******************************************************************
//* 공통 선언 변수
//******************************************************************
const jqg   = {};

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