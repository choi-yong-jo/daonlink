package com.ssg.pjt.bo.web.sysManage.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssg.pjt.biz.dto.AdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.dto.AdminAuthGrpMstDTO;
import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.AuthorManageMapper;
import com.ssg.pjt.bo.web.sysManage.service.AuthorManageService;
import com.ssg.pjt.core.utils.CookieUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AuthorManageServiceImpl implements AuthorManageService {

	@Autowired
	AuthorManageMapper authorManageMapper;

	/**
	 * 지정된 파라미터를 기준으로 관리자 권한 그룹의 메뉴 마스터 정보를 조회합니다.
	 * @param params
	 * @return
	 * @throws Exception
	 */
	@Override
	public List<AdminAuthGrpMstDTO> selectAdminAuthGrpMstList(Map<String, Object> params) throws Exception {
		return authorManageMapper.selectAdminAuthGrpMstList(params);
	}

	/**
	 * 지정된 파라미터를 기준으로 관리자 권한 그룹의 메뉴 상세 정보를 조회합니다.
	 * @param params
	 * @return
	 * @throws Exception
	 */
	@Override
	public List<AdminAuthGrpDtlDTO> selectAdminAuthGrpDtlList(Map<String, Object> params) throws Exception {
		return authorManageMapper.selectAdminAuthGrpDtlList(params);
	}

	/**
	 * 특정 권한 파라미터와 매핑된 메뉴 정보를 조회합니다.
	 * @param params
	 * @return
	 * @throws Exception
	 */
	@Override
	public List<AuthMenuMppDTO> selectAuthMenuMppList(Map<String, Object> params) throws Exception {
		return authorManageMapper.selectAuthMenuMppList(params);
	}

	/**
	 *권한그룹 저장
	 * @param request
	 * @param params
	 * @return
	 * @throws Exception
	 */
	@Override
	@SuppressWarnings("unchecked")
	public int saveAdminAuthGrpMst(HttpServletRequest request, Map<String, Object> params) throws Exception {
		int resultCnt	= 0;

		AdminMstDTO adminMstDTO	= CookieUtils.getLoginUserInfo(request);

		// list001 데이터를 LinkedHashMap으로 가져온 후 처리
		List<Map<String, Object>> rawList = (List<Map<String, Object>>) params.get("gridList");

		if (rawList != null) {
			for(Map<String, Object> map : rawList) {
				map.put("crtrUuid", adminMstDTO.getAdminUuid());
				map.put("modrUuid", adminMstDTO.getAdminUuid());

				resultCnt += authorManageMapper.insertAdminAuthGrpMst(map);
			}
		}

		return resultCnt;
	}

	/**
	 * 권한상세 저장
	 * @param request
	 * @param params
	 * @return
	 * @throws Exception
	 */
	@Override
	@SuppressWarnings("unchecked")
	public int saveAdminAuthGrpDtl(HttpServletRequest request, Map<String, Object> params) throws Exception {
		int resultCnt	= 0;

		AdminMstDTO adminMstDTO	= CookieUtils.getLoginUserInfo(request);

		// list002 데이터를 LinkedHashMap으로 가져온 후 처리
		List<Map<String, Object>> rawList = (List<Map<String, Object>>) params.get("gridList");

		if (rawList != null) {
			for(Map<String, Object> map : rawList) {
				map.put("crtrUuid", adminMstDTO.getAdminUuid());
				map.put("modrUuid", adminMstDTO.getAdminUuid());

				resultCnt += authorManageMapper.insertAdminAuthGrpDtl(map);
			}
		}

		return resultCnt;
	}

	/**
	 * 권한별 메뉴 매핑 저장
	 * @param request
	 * @param params
	 * @return
	 * @throws Exception
	 */
	@Override
	@SuppressWarnings("unchecked")
	public int saveAuthMenuMpp(HttpServletRequest request, Map<String, Object> params) throws Exception {
		int resultCnt	= 0;

		AdminMstDTO adminMstDTO	= CookieUtils.getLoginUserInfo(request);

		// list003 데이터를 LinkedHashMap으로 가져온 후 처리
		List<Map<String, Object>> rawList = (List<Map<String, Object>>) params.get("gridList");

		if (rawList != null) {
			for(Map<String, Object> map : rawList) {
				map.put("crtrUuid", adminMstDTO.getAdminUuid());
				map.put("modrUuid", adminMstDTO.getAdminUuid());

				resultCnt += authorManageMapper.insertAuthMenuMpp(map);
			}
		}

		return resultCnt;
	}

}
