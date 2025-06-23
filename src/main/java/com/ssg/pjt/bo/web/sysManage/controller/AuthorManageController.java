package com.ssg.pjt.bo.web.sysManage.controller;

import com.ssg.pjt.biz.dto.AdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.dto.AdminAuthGrpMstDTO;
import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.bo.web.sysManage.service.AuthorManageService;
import com.ssg.pjt.core.api.constant.ResultCode;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
public class AuthorManageController {

    @Autowired
    private AuthorManageService authorManageService;
    
    /**
     * 시스템 관리 및 권한 관리 페이지를 표시하기 위한 요청을 처리합니다.
     *
     * @return "pages/sysManage/authorManage" 뷰를 가리키는 ModelAndView 객체.
     * @throws Exception 요청 처리 중 오류가 발생한 경우 예외를 발생시킵니다.
     */
    @RequestMapping( value = "/view/sysManage/authorManage/page" )
    public ModelAndView viewPage() throws Exception {
		return new ModelAndView("pages/sysManage/authorManage");
    }

    /**
     * 관리자 권한 그룹 마스터 데이터를 조회하기 위한 API 요청을 처리합니다.
     *
     * @param params 관리자 권한 그룹 마스터 데이터를 필터링하기 위한 요청 파라미터를 포함한 맵.
     * @return "rows" 키에 AdminAuthGrpMstDTO 객체 리스트가 포함된 맵.
     * @throws Exception 요청 처리 중 오류가 발생한 경우 예외를 발생시킵니다.
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/authorManage/selectAdminAuthGrpMstList")
    public Map<String, Object> selectAdminAuthGrpMstList(@RequestParam Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        List<AdminAuthGrpMstDTO> list    = authorManageService.selectAdminAuthGrpMstList(params);
        result.put("rows",      list);

        return result;
    }

    /**
     * 관리 권한 그룹 세부 정보를 조회합니다.
     *
     * @param params 관리 권한 그룹 세부 정보를 조회하기 위해 사용되는 요청 파라미터 맵.
     * @return "rows" 키 아래 관리 권한 그룹 세부 정보가 포함된 맵.
     * @throws Exception 작업 중 오류가 발생한 경우 예외를 발생시킵니다.
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/authorManage/selectAdminAuthGrpDtlList")
    public Map<String, Object> selectAdminAuthGrpDtlList(@RequestParam Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        List<AdminAuthGrpDtlDTO> list    = authorManageService.selectAdminAuthGrpDtlList(params);
        result.put("rows",      list);

        return result;
    }

    /**
     * 제공된 파라미터를 기반으로 권한 메뉴 매핑 목록을 조회합니다.
     *
     * @param params 권한 메뉴 매핑을 조회하기 위한 파라미터를 포함한 맵.
     * @return "rows" 키에 권한 메뉴 매핑 목록이 포함된 맵.
     * @throws Exception 조회 과정에서 오류가 발생한 경우 예외를 발생시킵니다.
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/authorManage/selectAuthMenuMppList")
    public Map<String, Object> selectAuthMenuMppList(@RequestParam Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        List<AuthMenuMppDTO> list    = authorManageService.selectAuthMenuMppList(params);
        result.put("rows",      list);

        return result;
    }

    /**
     * 관리자 권한 그룹을 저장 또는 업데이트하기 위한 API 요청을 처리합니다.
     * 제공된 파라미터를 처리하여 내부 서비스에 작업을 위임합니다.
     *
     * @param request 클라이언트 요청 데이터를 포함하는 HTTP 서블릿 요청 객체
     * @param params 저장 작업을 수행하는 데 필요한 파라미터를 포함한 맵
     * @return 저장 작업의 결과를 포함하는 맵
     * @throws Exception 작업 중 오류가 발생할 경우 발생하는 예외
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/authorManage/saveAdminAuthGrpMst")
    public ResponseEntity<Map<String, Object>> saveAdminAuthGrpMst(HttpServletRequest request, @RequestBody Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        int resultCnt    = authorManageService.saveAdminAuthGrpMst(request, params);

        // 결과 데이터를 저장할 Map 생성
        Map<String, Object> responseMap = new HashMap<>();
        if(resultCnt > 0) {
            // 성공 시 응답에 결과 추가
            responseMap.put("resultCode",      ResultCode.OK);
        }

        return ResponseEntity.ok(responseMap);
    }

    /**
     * 권한상세 저장
     * @param request
     * @param params
     * @return
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/authorManage/saveAdminAuthGrpDtl")
    public ResponseEntity<Map<String, Object>> saveAdminAuthGrpDtl(HttpServletRequest request, @RequestBody Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        int resultCnt    = authorManageService.saveAdminAuthGrpDtl(request, params);

        // 결과 데이터를 저장할 Map 생성
        Map<String, Object> responseMap = new HashMap<>();
        if(resultCnt > 0) {
            // 성공 시 응답에 결과 추가
            responseMap.put("resultCode",      ResultCode.OK);
        }

        return ResponseEntity.ok(responseMap);
    }

    /**
     * 권한별 메뉴 매핑 저장
     * @param request
     * @param params
     * @return
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/authorManage/saveAuthMenuMpp")
    public ResponseEntity<Map<String, Object>> saveAuthMenuMpp(HttpServletRequest request, @RequestBody Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        int resultCnt    = authorManageService.saveAuthMenuMpp(request, params);

        // 결과 데이터를 저장할 Map 생성
        Map<String, Object> responseMap = new HashMap<>();
        if(resultCnt > 0) {
            // 성공 시 응답에 결과 추가
            responseMap.put("resultCode",      ResultCode.OK);
        }

        return ResponseEntity.ok(responseMap);
    }

}