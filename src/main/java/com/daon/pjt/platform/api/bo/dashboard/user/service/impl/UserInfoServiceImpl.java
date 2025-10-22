package com.daon.pjt.platform.api.bo.dashboard.user.service.impl;

import com.daon.pjt.biz.common.admin.BizAdmin;
import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.core.config.exception.BizServiceException;
import com.daon.pjt.core.config.exception.ValidationCheckException;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.UserInfoDetailDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.req.ReqSaveAdminPwDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.req.ReqSaveUserInfoDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResAdminPwSaveDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResUserInfoDetailDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResUserInfoSaveDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.service.UserInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static com.daon.pjt.core.constant.ResultCode.E9105;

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
@Slf4j
@Service(value = "BackofficeUserInfoServiceImpl")
@RequiredArgsConstructor
public class UserInfoServiceImpl implements UserInfoService {

    private final BizAdmin bizAdmin;

    /**
     * 사용자 정보  > 상세 조회
     *
     * @param adminUuid
     * @return
     * @throws Exception
     */
    @Override
    public ResUserInfoDetailDTO getUserInfoDetail(String adminUuid) throws Exception {
        BizAdminDTO bizAdminDTO = bizAdmin.findOneByAdminMstUUID(adminUuid);

        UserInfoDetailDTO userInfoDetailDTO = UserInfoDetailDTO.builder()
                .adminLoginId(bizAdminDTO.getAdminLoginId())
                .adminNm(bizAdminDTO.getAdminNm())
                .mobileNum(bizAdminDTO.getMobileNum())
                .emailRegTypCd(bizAdminDTO.getEmailRegTypCd())
                .emailId(bizAdminDTO.getEmailId())
                .emailAddrCd(bizAdminDTO.getEmailAddrCd())
                .adminAuthGrpNm(bizAdminDTO.getAdminAuthGrpNm())
                .adminAuthNm(bizAdminDTO.getAdminAuthNm())
                .build();

        return ResUserInfoDetailDTO.builder()
                .userInfoDetail(userInfoDetailDTO)
                .build();
    }

    /**
     * 사용자 정보 > 수정
     *
     * @param adminUuid
     * @param reqSaveUserInfoDTO
     * @return
     */
    @Override
    public ResUserInfoSaveDTO saveUserInfo(String adminUuid, ReqSaveUserInfoDTO reqSaveUserInfoDTO) throws BizServiceException {
        BizAdminDTO bizAdminDTO = BizAdminDTO.builder()
                .adminUuid(adminUuid)
                .adminLoginId(reqSaveUserInfoDTO.getAdminLoginId())
                .adminNm(reqSaveUserInfoDTO.getAdminNm())
                .mobileNum(reqSaveUserInfoDTO.getMobileNum())
                .emailRegTypCd(reqSaveUserInfoDTO.getEmailRegTypCd())
                .emailId(reqSaveUserInfoDTO.getEmailId())
                .emailAddrCd(reqSaveUserInfoDTO.getEmailAddrCd())
                .fullEmailAddr(reqSaveUserInfoDTO.getFullEmailAddr())
                .build();

        bizAdmin.executeSaveAdmin(adminUuid, bizAdminDTO);

        return ResUserInfoSaveDTO.builder()
                .adminUuid(adminUuid)
                .build();
    }

    /**
     * 사용자 정보 > 비밀번호 > 수정
     *
     * @param adminUuid
     * @param reqSaveAdminPwDTO
     * @return
     */
    @Override
    public ResAdminPwSaveDTO saveAdminPw(String adminUuid, ReqSaveAdminPwDTO reqSaveAdminPwDTO) throws BizServiceException {
        // validation
        if (!reqSaveAdminPwDTO.getAdminPw02().equals(reqSaveAdminPwDTO.getAdminPw03())) {
            throw new ValidationCheckException(E9105, "변경할 관리자비밀번호");
        }

        bizAdmin.executeModifyAdminPw(adminUuid, adminUuid, reqSaveAdminPwDTO.getAdminPw01(), reqSaveAdminPwDTO.getAdminPw02());

        return ResAdminPwSaveDTO.builder()
                .adminUuid(adminUuid)
                .build();
    }
}
