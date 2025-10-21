package com.daon.pjt.platform.api.bo.dashboard.user.service;

import com.daon.pjt.core.config.exception.BizServiceException;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.req.ReqSaveAdminPwDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.req.ReqSaveUserInfoDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResAdminPwSaveDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResUserInfoDetailDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResUserInfoSaveDTO;
import jakarta.validation.Valid;

/**
 * 사용자 정보 변경 service
 *
 * @author 강석원
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-21	강석원				최초 작성
 * </pre>
 * @since 2025-10-21
 */
public interface UserInfoService {

    /**
     * 사용자 정보  > 상세 조회
     *
     * @param adminUuid
     * @return
     * @throws Exception
     */
    ResUserInfoDetailDTO getUserInfoDetail(String adminUuid) throws Exception;

    /**
     * 사용자 정보 > 수정
     *
     * @param adminUuid
     * @param reqSaveUserInfoDTO
     * @return
     */
    ResUserInfoSaveDTO saveUserInfo(String adminUuid, @Valid ReqSaveUserInfoDTO reqSaveUserInfoDTO) throws BizServiceException;

    /**
     * 사용자 정보 > 비밀번호 > 수정
     *
     * @param adminUuid
     * @param reqSaveAdminPwDTO
     * @return
     */
    ResAdminPwSaveDTO saveAdminPw(String adminUuid, @Valid ReqSaveAdminPwDTO reqSaveAdminPwDTO) throws BizServiceException;
}
