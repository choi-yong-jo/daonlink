//******************************************************************
//* 그리드 기본 설정
//******************************************************************
$.jgrid.defaults = $.extend($.jgrid.defaults, {
    datatype        : "json"
    , mtype         : "GET"
    , rowNum        : 10
    , rowList       : [10, 20, 50]
    , viewrecords   : true
    , height        : "auto"
    , autowidth     : true
    , shrinkToFit   : true
    , styleUI       : "jQueryUI"
    , locale        : "kr"
    , jsonReader    : {
        root            : "rows"
        , page          : "page"
        , total         : "total"
        , records       : "records"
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
    loadComplete: function () {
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
    let $grid = $("#" + gridId);
    let $pager = $("#" + pagerId);
    let rowNum = $grid.getGridParam("rowNum");
    let totalPages = $grid.getGridParam("lastpage");
    let currentPage = $grid.getGridParam("page");
    let totalRecords = $grid.getGridParam("records");

    let $container = $("<div></div>");

    let start = Math.floor((currentPage - 1) / 10) * 10 + 1;
    let end = Math.min(start + 9, totalPages);

    // << <
    if (currentPage > 1) {
        $("<button>&lt;&lt;</button>")
            .on("click", function () { jqg.goPage(gridId, 1); })
            .appendTo($container);

        $("<button>&lt;</button>")
            .on("click", function () { jqg.goPage(gridId, currentPage - 1); })
            .appendTo($container);
    }

    // 페이지 번호들
    for (let i = start; i <= end; i++) {
        $("<button></button>")
            .text(i)
            .css("font-weight", i === currentPage ? "bold" : "normal")
            .on("click", (function (page) {
                return function () {
                    jqg.goPage(gridId, page);
                };
            })(i))
            .appendTo($container);
    }

    // > >>
    if (currentPage < totalPages) {
        $("<button>&gt;</button>")
            .on("click", function () { jqg.goPage(gridId, currentPage + 1); })
            .appendTo($container);

        $("<button>&gt;&gt;</button>")
            .on("click", function () { jqg.goPage(gridId, totalPages); })
            .appendTo($container);
    }

    // 페이지당 행수 선택 드롭다운
    let $rowNumSelect = $("<select></select>").on("change", function () {
        let newRowNum = parseInt($(this).val(), 10);
        $grid.setGridParam({
            rowNum: newRowNum,
            page: 1
        }).trigger("reloadGrid");
    });

    [10, 20, 30, 40, 50].forEach(function (num) {
        $("<option></option>")
            .val(num)
            .text(num + "건")
            .prop("selected", rowNum == num)
            .appendTo($rowNumSelect);
    });

    // 총 페이지, 총 레코드
    $("<span></span>").html("&nbsp; | &nbsp; 총 페이지: " + totalPages).appendTo($container);
    $("<span></span>").html("&nbsp; | &nbsp; 총 레코드: " + totalRecords).appendTo($container);
    $rowNumSelect.appendTo($container);

    // 출력
    $pager.empty().append($container);
}

//******************************************************************
//* 페이징 이동
//******************************************************************
jqg.goPage = function(gridId, pageNo) {
    $("#" + gridId).setGridParam({ page: pageNo }).trigger("reloadGrid");
}