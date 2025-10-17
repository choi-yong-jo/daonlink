const valid = {};

/**
 * message-common.properties의 메시지 포맷(예: {0}, {1}, {2}...)과 다수의 파라미터를 동적으로 치환하여 최종 문자열을 반환하는 공통 함수입니다.
 *
 * [동작 설명]
 * - 첫 번째 파라미터(messages)는 포맷 문자열이며, 예를 들어 "E9102={0} {1}자 이상 입력해야 합니다."에서 {0}, {1} 등 치환 포인트를 가집니다.
 * - 이후 arguments의 두 번째 인덱스부터 치환하고자 하는 실제 값(문자열, 숫자 등)을 순서대로 넘기면 됩니다.
 * - 포맷 문자열 내 {N} 패턴을 찾아, 해당 위치의 arguments로 치환합니다.
 * - 만약 N번째 파라미터가 없을 경우 원 패턴({N})을 그대로 둡니다.
 * - messages가 빈 값, null, undefined, "null"이면 빈 문자열("") 반환.
 *
 * [파라미터]
 * @param {string} messages - message-common.properties에서 가져온 메시지 포맷 문자열 (예: "{0} {1}자 이상 입력해야 합니다.")
 * @param {...*} params - {0}, {1}, ... 치환에 사용할 실제 값들(가변 인자, 0개 이상)
 *                       예시: valid.getMessage("{0} {1}자 이상 입력해야 합니다.", "비밀번호", 8)
 *                         → "비밀번호 8자 이상 입력해야 합니다."
 *
 * [리턴값]
 * @returns {string} - 포맷팅된 메시지(치환 결과)
 *
 * [예제]
 * valid.getMessage("{0} 필수 입력값 입니다.", "이름")              → "이름 필수 입력값 입니다."
 * valid.getMessage("{0} {1}자 이상 입력 해야 합니다.", "비밀번호", 8) → "비밀번호 8자 이상 입력 해야 합니다."
 * valid.getMessage("{0} {1} ~ {2} 범위 입니다.", "나이", 10, 50)    → "나이 10 ~ 50 범위 입니다."
 */
valid.getMessage = function(messages /*, ...params */) {
    // 입력값이 비어있는 경우(예: null/undefined/"")에는 기본적으로 빈 문자열 반환
    if (do_utils.isEmpty(messages)) return "";

    // arguments의 1번 인덱스 이후로 가변 치환값 리스트 추출
    let args = Array.prototype.slice.call(arguments, 1);

    // 메시지 내의 {0}, {1}, ... 을 각각 args의 값으로 치환
    return messages.replace(/\{(\d+)\}/g, function(match, index) {
        return typeof args[index] !== "undefined" ? args[index] : match;
    });
}

/**
 * 비밀번호 복잡도 검사
 *
 * 1. 2가지 조합(영문대/소문자, 숫자, 특수문자 중 2가지): 10자리 이상
 * 2. 3가지 조합(영문대/소문자, 숫자, 특수문자 모두 포함): 8자리 이상
 * 3. ID/이름/개인정보/키보드 패턴/연속/반복 등 추측 쉬운 조합 불가
 * 4. 최근 사용한 비밀번호 사용 불가 (prevPwdList 전달 필요)
 *
 * @param {string} password - 입력 비밀번호
 * @param {object} options  - { userId, userName, phone, empNo, prevPwdList }
 * @returns {boolean}
 */
valid.fnPasswordCheck = function(password, options = {}) {
    // [1] 최소 조합수 및 길이 체크
    const upper = /[A-Z]/.test(password);
    const lower = /[a-z]/.test(password);
    const num = /[0-9]/.test(password);
    const special = /[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/.test(password);

    let typeCount = [upper, lower, num, special].filter(Boolean).length;

    if (typeCount < 2) {
        do_swal.alert("영문 대/소문자, 숫자, 특수문자 중 2가지 이상 조합해야 합니다.");
        return false;
    }
    if (typeCount === 2 && password.length < 10) {
        do_swal.alert("2가지 조합일 때는 10자리 이상이어야 합니다.");
        return false;
    }
    if (typeCount >= 3 && password.length < 8) {
        do_swal.alert("3가지 조합일 때는 8자리 이상이어야 합니다.");
        return false;
    }

    // [2] ID/개인정보 포함 여부
    const { userId = '', userName = '', phone = '', empNo = '', prevPwdList = [] } = options;
    const lowers = password.toLowerCase();

    if (userId && lowers.includes(userId.toLowerCase())) {
        do_swal.alert("ID를 포함한 비밀번호는 사용할 수 없습니다.");
        return false;
    }
    if (userName && lowers.includes(userName.toLowerCase())) {
        do_swal.alert("이름을 포함한 비밀번호는 사용할 수 없습니다.");
        return false;
    }
    if (empNo && lowers.includes(String(empNo).toLowerCase())) {
        do_swal.alert("사번을 포함한 비밀번호는 사용할 수 없습니다.");
        return false;
    }
    if (phone) {
        const phones = phone.replace(/[^0-9]/g, "");
        if (phones && lowers.includes(phones)) {
            do_swal.alert("전화번호를 포함한 비밀번호는 사용할 수 없습니다.");
            return false;
        }
    }

    // [3-1] 3자리 이상 동일/연속 문자 또는 연속 숫자, 영문자
    if (/(.)\1\1/.test(password)) {
        do_swal.alert("3자리 이상 반복된 문자는 사용할 수 없습니다.");
        return false;
    }
    // 영문/숫자 오름차순/내림차순 3개 이상 연속 여부
    const hasSequence = (str) => {
        for(let i=0; i < str.length - 2; i++) {
            const c1 = str.charCodeAt(i);
            const c2 = str.charCodeAt(i+1);
            const c3 = str.charCodeAt(i+2);
            // 연속 (오름/내림)
            if (c2 === c1+1 && c3 === c2+1) return true;
            if (c2 === c1-1 && c3 === c2-1) return true;
        }
        return false;
    };
    let onlyAlphaNum = password.replace(/[^a-z0-9]/gi, "");
    if (hasSequence(onlyAlphaNum.toLowerCase())) {
        do_swal.alert("3자리 이상 연속된 문자 또는 숫자는 사용할 수 없습니다.");
        return false;
    }

    // [3-2] 잘 알려진 키보드 패턴(일부 예시, 추가 가능)
    const weakPatterns = [
        "qwe", "asd", "zxc", "qwer", "asdf", "zxcv", "1234", "2345", "3456", "4567", "5678", "6789", "7890",
        "qaz", "wsx", "edc", "rfv", "tgb", "yhn", "ujm", "ik,", "ol.", "pl;", "mnb", "poi", "lkj"
    ];
    for (let pattern of weakPatterns) {
        if (lowers.includes(pattern)) {
            do_swal.alert("키보드 상의 연속 문자(예: qwerty/asdf 등)는 비밀번호로 쓸 수 없습니다.");
            return false;
        }
    }

    // [4] 최근 사용한 비밀번호(암호화 여부는 서버와 맞춰야 하며, 평문동일 체크)
    if (Array.isArray(prevPwdList)) {
        for (let prev of prevPwdList) {
            if (prev && password === prev) {
                do_swal.alert("이전에 사용한 비밀번호는 사용할 수 없습니다.");
                return false;
            }
        }
    }

    return true;
}

/**
 * 필수 입력값(Required Attribute) 체크 함수
 *
 * 사용 예시:
 *   if (!valid.requiredChecked('companyForm')) return;
 *
 * @param {string} formId - 검사할 폼의 ID
 * @returns {boolean} 모든 필수값이 입력/선택되어 있으면 true, 아니면 false(에러 메시지 출력됨)
 * @description
 *   - disabled 또는 readonly 된 필드는 필수값 체크에서 제외된다.
 */
valid.requiredChecked = function(formId) {
    let isValid = true; // 유효성 통과 여부
    $(`#${formId} [required]`).each(function() {
        // disabled 또는 readonly는 검사에서 제외
        if ($(this).prop('disabled') || $(this).prop('readonly')) {
            return true; // continue
        }

        // 1. Select(드롭다운) 검사(값이 없거나 빈값이면 검증 실패)
        if ($(this).is('select')) {
            if (!$(this).val()) {
                $(this).focus();
                do_swal.alert($(this).closest('td').prev('th').text().replace('*', '').trim() + '을(를) 선택해주세요.');
                isValid = false;
                return false; // each break
            }
        }
        // 2. Checkbox(여러 개일 수 있음, group 중 하나라도 체크 안된 경우 실패)
        else if ($(this).is(':checkbox')) {
            // 같은 name을 가진 체크박스가 1개 이상일 수 있으므로 그룹 체크
            let checkboxName = $(this).attr('name');
            let $group = $(`#${formId} [name="${checkboxName}"]`);
            // 하나도 체크되어 있지 않으면
            if ($group.filter(':checked').length === 0) {
                // 그룹 내 첫 번째 체크박스에 focus
                $group.first().focus();
                do_swal.alert($(this).closest('td').prev('th').text().replace('*', '').trim() + '을(를) 선택해주세요.');
                isValid = false;
                return false; // each break
            }
        }
        // 3. 라디오버튼(원하는 경우 checkbox와 동일 방식으로 name 그룹 체크 가능)
        else if ($(this).is(':radio')) {
            let radioName = $(this).attr('name');
            let $group = $(`#${formId} [name="${radioName}"]`);
            if ($group.filter(':checked').length === 0) {
                $group.first().focus();
                do_swal.alert($(this).closest('td').prev('th').text().replace('*', '').trim() + '을(를) 선택해주세요.');
                isValid = false;
                return false; // each break
            }
        }
        // 4. 일반 input(text, date 등) 검사(값이 없으면 실패)
        else {
            if ($.trim($(this).val()) === '') {
                $(this).focus();
                do_swal.alert($(this).closest('td').prev('th').text().replace('*', '').trim() + '을(를) 입력해주세요.');
                isValid = false;
                return false; // each break
            }
        }
    });

    return isValid;
}