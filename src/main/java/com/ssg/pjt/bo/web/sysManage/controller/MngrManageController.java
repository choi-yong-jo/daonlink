package com.ssg.pjt.bo.web.sysManage.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.MngrManageDTO;
import com.ssg.pjt.bo.web.sysManage.service.MngrManageService;
import com.ssg.pjt.core.utils.CookieUtils;
import io.swagger.v3.oas.models.responses.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping(value = "/view/sysManage/mngrManage")
@RequiredArgsConstructor
public class MngrManageController {


    @Autowired
    private final MngrManageService mngrManageService;

    @Autowired
    private PasswordEncoder passwordEncoder;


    /**
     * 화면 호출
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/page" )
    public ModelAndView viewPage() throws Exception {
        ModelAndView mav = new ModelAndView("pages/sysManage/mngrManage");

        return mav;
    }

    /**
     * 관리자 목록 조회 (jqGrid용)
     * @param params 검색 조건
     * @return Map<String, Object>
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/api/list")
    public Map<String, Object> getAdminList(@RequestParam Map<String, Object> params) throws Exception {
        log.info("관리자 목록 조회 - 파라미터: {}", params);

        try {
            // DTO 생성 및 파라미터 설정
            MngrManageDTO searchDto = new MngrManageDTO();

            // 검색 조건 설정
            if (params.get("srchAdminNm") != null) {
                searchDto.setSrchAdminNm(params.get("srchAdminNm").toString());
            }

            // 페이징 설정
            if (params.get("page") != null) {
                searchDto.setPage(Integer.parseInt(params.get("page").toString()));
            }
            if (params.get("rows") != null) {
                searchDto.setRows(Integer.parseInt(params.get("rows").toString()));
            }

            searchDto.calculatePaging();

            // 데이터 조회
            int totalCount = mngrManageService.getAdminCount(searchDto);
            List<MngrManageDTO> adminList = mngrManageService.getAdminList(searchDto);

            int rr = (int) Math.ceil((double) totalCount / searchDto.getRows());
            log.info("totalCount: {}, total: {},  params_rows: {}, rr:{}",
                    totalCount,  searchDto.getRows(), params.get("rows").toString(),rr);

            // jqGrid 응답 형식
            Map<String, Object> result = new HashMap<>();
            result.put("records", totalCount);
            result.put("total", (int) Math.ceil((double) totalCount / searchDto.getRows()));
            result.put("page", searchDto.getPage());
            result.put("rows", adminList);

            log.info("관리자 목록 조회 완료 - 총 {}건", totalCount);
            log.info("page: {}, total: {}, records: {}, listSize: {}",
                    searchDto.getPage(),  result.get("total"), totalCount, adminList.size());
            return result;

        } catch (Exception e) {
            log.error("관리자 목록 조회 중 오류 발생", e);
            throw e;
        }
    }

    /**
     * 관리자 등록
     * @param adminDto 관리자 정보
     * @return ResponseEntity<Map<String, Object>>
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/api/create", method = RequestMethod.POST)
    public ResponseEntity<Map<String, Object>> createAdmin(@RequestBody MngrManageDTO adminDto, HttpServletRequest request
    ) throws Exception {
        log.info("관리자 등록 요청 - {}", adminDto);
        // 로그인 사용자 정보 확인
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
//        if (loginUser == null) {}
        Map<String, Object> result = new HashMap<>();

        try {
            // TODO: 현재 로그인 사용자 정보 가져오기
            String currentUserUuid = loginUser.getAdminUuid(); // 실제로는 세션에서 가져와야 함

            // 기본값 설정

            adminDto.setDefaults(currentUserUuid);
//            adminDto.generateFullEmailAddr();
            adminDto.setCrtrUuid(currentUserUuid);
            adminDto.setModrUuid(currentUserUuid);


            // 로그인ID 중복 체크
            if (mngrManageService.checkLoginIdDuplicate(adminDto.getAdminLoginId(), null)) {
                result.put("success", false);
                result.put("message", "이미 사용 중인 로그인ID입니다.");
                return ResponseEntity.ok(result);
            }

            // 비밀번호 암호화
            if (adminDto.getAdminPw() != null && !adminDto.getAdminPw().isEmpty()) {
                String encodedPassword = passwordEncoder.encode(adminDto.getAdminPw());
                adminDto.setAdminPw(encodedPassword);
            }

            // 관리자 등록
            mngrManageService.createAdmin(adminDto);

            result.put("success", true);
            result.put("message", "관리자가 성공적으로 등록되었습니다.");

            log.info("관리자 등록 완료 - adminUuid: {}", adminDto.getAdminUuid());
            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("관리자 등록 중 오류 발생", e);
            result.put("success", false);
            result.put("message", "관리자 등록 중 오류가 발생했습니다.");
            return ResponseEntity.ok(result);
        }
    }

    /**
     * 관리자 상세 조회 (POST 방식 - DTO 사용)
     *
     * @param requestDto 상세 조회 요청 DTO
     * @return 관리자 상세 정보
     */
    @ResponseBody
    @RequestMapping(value = "/api/detail", method = RequestMethod.POST)
    public ResponseEntity<Map<String, Object>> getAdminDetail(@RequestBody MngrManageDTO requestDto) throws Exception {

        log.info("관리자 상세 조회 요청 - adminUuid: {}", requestDto.getAdminUuid());

        Map<String, Object> result = new HashMap<>();

        try {
            if (requestDto.getAdminUuid() == null || requestDto.getAdminUuid().trim().isEmpty()) {
                result.put("success", false);
                result.put("message", "관리자 UUID가 필요합니다.");
                return ResponseEntity.ok(result);
            }

            // 관리자 상세 정보 조회
            MngrManageDTO adminDetail = mngrManageService.getAdminDetail(requestDto);

            if (adminDetail == null) {
                result.put("success", false);
                result.put("message", "해당 관리자 정보를 찾을 수 없습니다.");
                return ResponseEntity.ok(result);
            }

            result.put("success", true);
            result.put("data", adminDetail);
            result.put("message", "관리자 상세 정보 조회 성공");

            log.info("관리자 상세 조회 완료 - adminUuid: {}, adminNm: {}",
                    adminDetail.getAdminUuid(), adminDetail.getAdminNm());

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("관리자 상세 조회 중 오류 발생 - adminUuid: {}", requestDto.getAdminUuid(), e);
            result.put("success", false);
            result.put("message", "관리자 상세 정보 조회 중 오류가 발생했습니다.");
            return ResponseEntity.ok(result);
        }
    }

    /**
     * 관리자 수정
     */
    @ResponseBody
    @RequestMapping(value = "/api/update", method = RequestMethod.PUT)
    public ResponseEntity<Map<String, Object>> updateAdmin(@RequestBody MngrManageDTO adminDto,
                                                           HttpServletRequest request) throws Exception {
        log.info("관리자 수정 요청 - {}", adminDto);

        Map<String, Object> result = new HashMap<>();

        try {
            // 로그인 사용자 정보 확인
            AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
            String currentUserUuid = (loginUser != null) ? loginUser.getAdminUuid() : "SYSTEM";

            // 로그인ID 중복 체크 (자신 제외)
//            if (mngrManageService.checkLoginIdDuplicate(adminDto.getAdminLoginId(), adminDto.getAdminUuid())) {
//                result.put("success", false);
//                result.put("message", "이미 사용 중인 로그인ID입니다.");
//                return ResponseEntity.ok(result);
//            }

            // 이메일 주소 생성
//            adminDto.generateFullEmailAddr();
            adminDto.setModrUuid(currentUserUuid);       /* 변경자고유ID */
            adminDto.setModiDttm(LocalDateTime.now());   /* 변경일시 */

            // 비밀번호가 입력된 경우에만 암호화
            if (adminDto.getAdminPw() != null && !adminDto.getAdminPw().isEmpty()) {
                String encodedPassword = passwordEncoder.encode(adminDto.getAdminPw());

                adminDto.setAdminPw(encodedPassword);
                //비밀번호 변경시 마지막 비밀번호 변경 일시 오늘날짜로 변경
                adminDto.setLastPwModiDttm(LocalDateTime.now());
                // 비밀번호 만료일 설정 (90일 후)
                adminDto.setPwExprDttm(LocalDateTime.now().plusDays(90));
            } else {
                // 비밀번호가 없으면 null로 설정 (업데이트하지 않음)
                adminDto.setAdminPw(null);
            }

            // 관리자 수정
            mngrManageService.updateAdmin(adminDto);

            result.put("success", true);
            result.put("message", "관리자 정보가 성공적으로 수정되었습니다.");

            log.info("관리자 수정 완료 - adminUuid: {}", adminDto.getAdminUuid());
            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("관리자 수정 중 오류 발생", e);
            result.put("success", false);
            result.put("message", "관리자 수정 중 오류가 발생했습니다.");
            return ResponseEntity.ok(result);
        }
    }

    /**
     * 관리자 삭제 (다중 선택 지원)
     */
    @ResponseBody
    @RequestMapping(value = "/api/delete", method = RequestMethod.DELETE)
    public ResponseEntity<Map<String, Object>> deleteAdmins(@RequestBody List<String> adminUuids,
                                                            HttpServletRequest request) throws Exception {
        log.info("관리자 삭제 요청 - adminUuids: {}", adminUuids);

        Map<String, Object> result = new HashMap<>();

        try {
            if (adminUuids == null || adminUuids.isEmpty()) {
                result.put("success", false);
                result.put("message", "삭제할 관리자를 선택해주세요.");
                return ResponseEntity.ok(result);
            }

            // 로그인 사용자 정보 확인
            AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
            String currentUserUuid = (loginUser != null) ? loginUser.getAdminUuid() : "SYSTEM";

            // 자기 자신 삭제 방지
            if (loginUser != null && adminUuids.contains(loginUser.getAdminUuid())) {
                result.put("success", false);
                result.put("message", "자기 자신은 삭제할 수 없습니다.");
                return ResponseEntity.ok(result);
            }

            // 관리자 삭제
            int deletedCount = mngrManageService.deleteAdmins(adminUuids, currentUserUuid);

            result.put("success", true);
            result.put("message", deletedCount + "명의 관리자가 성공적으로 삭제되었습니다.");

            log.info("관리자 삭제 완료 - 삭제된 건수: {}", deletedCount);
            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("관리자 삭제 중 오류 발생", e);
            result.put("success", false);
            result.put("message", "관리자 삭제 중 오류가 발생했습니다.");
            return ResponseEntity.ok(result);
        }
    }

    /**
     * 로그인ID 중복 체크
     */
    @ResponseBody
    @RequestMapping(value = "/api/checkLoginId", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> checkLoginIdDuplicate(@RequestParam String adminLoginId,
                                                                     @RequestParam(required = false) String adminUuid) throws Exception {
        log.info("로그인ID 중복 체크 - adminLoginId: {}, adminUuid: {}", adminLoginId, adminUuid);

        Map<String, Object> result = new HashMap<>();

        try {
            boolean exists = mngrManageService.checkLoginIdDuplicate(adminLoginId, adminUuid);

            result.put("exists", exists);
            if (exists) {
                result.put("message", "이미 사용 중인 로그인ID입니다.");
            } else {
                result.put("message", "사용 가능한 로그인ID입니다.");
            }

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("로그인ID 중복 체크 중 오류 발생", e);
            result.put("exists", true);
            result.put("message", "중복 체크 중 오류가 발생했습니다.");
            return ResponseEntity.ok(result);
        }
    }


}
