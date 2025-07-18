package com.ssg.pjt.platform.backoffice.web.sysManage.service;

import com.ssg.pjt.biz.dto.AdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.dto.AdminAuthGrpMstDTO;
import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;

public interface AuthorManageService {

	/**
	 * 권한그룹목록 조회
	 * @param params
	 * @return
	 * @throws Exception
	 */
	List<AdminAuthGrpMstDTO> selectAdminAuthGrpMstList(Map<String, Object> params) throws Exception;

	/**
	 * 권한그룹목록 조회
	 * @param params
	 * @return
	 * @throws Exception
	 */
	List<AdminAuthGrpDtlDTO> selectAdminAuthGrpDtlList(Map<String, Object> params) throws Exception;

	/**
	 * 권한그룹목록 조회
	 * @param params
	 * @return
	 * @throws Exception
	 */
	List<AuthMenuMppDTO> selectAuthMenuMppList(Map<String, Object> params) throws Exception;

	/**
	 * 권한그룹 저장
	 * @param request
	 * @param params
	 * @return
	 * @throws Exception
	 */
	int saveAdminAuthGrpMst(HttpServletRequest request, Map<String, Object> params) throws Exception;

	/**
	 * 권한상세 저장
	 * @param request
	 * @param params
	 * @return
	 * @throws Exception
	 */
	int saveAdminAuthGrpDtl(HttpServletRequest request, Map<String, Object> params) throws Exception;

	/**
	 * 권한별 메뉴 매핑 저장
	 * @param request
	 * @param params
	 * @return
	 * @throws Exception
	 */
	int saveAuthMenuMpp(HttpServletRequest request, Map<String, Object> params) throws Exception;

}
