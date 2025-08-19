const Spinner = (function () {
    /**
     * 스피너 생성
     */
    show = function () {
        let $spinnerOverlay    = $(".spinner-overlay");

        // 스피너가 이미 있으면 중복 생성 방지
        if ($spinnerOverlay.length > 0) {
            $spinnerOverlay.show();
            return;
        }

        // 스피너 동적 생성
        const spinnerHtml = `
            <div class="spinner-overlay">
                <div class="spinner"></div>
            </div>
        `;
        $("body").append(spinnerHtml); // body 태그에 추가
    };

    /**
     * 스피너 숨김
     */
    hide = function () {
        $(".spinner-overlay").hide(); // 스피너 숨김
    };

    /**
     * 스피너 삭제
     */
    remove = function () {
        $(".spinner-overlay").remove(); // DOM에서 완전히 제거
    };

    return {
        show,       // 생성
        hide,       // 숨김
        remove      // 삭제
    };
})();