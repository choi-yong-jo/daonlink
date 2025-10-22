package com.daon.pjt.biz.common.admin.impl;

import com.daon.pjt.biz.common.admin.BizAdmin;
import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.daon.pjt.biz.common.admin.mapper.BizAdminMapper;
import com.daon.pjt.biz.common.bbs.board.dto.BizSrchBoardDTO;
import com.daon.pjt.core.config.exception.BizServiceException;
import com.daon.pjt.core.config.exception.ValidationCheckException;
import com.daon.pjt.core.utils.StringUtils;
import com.daon.pjt.core.utils.logs.LogUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.daon.pjt.core.constant.ResultCode.*;

/**
 * BizAdminImpl.java Class
 * 관리자 관리 관련 비즈니스 서비스
 *
 * @author 김윤섭
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭				최초 작성 - Sample 코드
 * </pre>
 * @since 2025-07-14
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BizAdminImpl implements BizAdmin {

    private final BizAdminMapper bizAdminMapper;

    private final PasswordEncoder passwordEncoder;

    /**
     * 관리자 정보 조회
     *
     * @param adminMstUUID : 관리자고유ID
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminDTO findOneByAdminMstUUID(String adminMstUUID) throws BizServiceException {
        SrchBizAdminDTO srchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminUuid(adminMstUUID)
                .build();
        return bizAdminMapper.findOne(srchBizAdminDTO);
    }

    /**
     * 관리자 정보 조회
     *
     * @param adminLoginId : 관리자ID
     * @param adminPwd     : 관리자 비밀번호
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminDTO findOne(String adminLoginId, String adminPwd) throws BizServiceException {
        SrchBizAdminDTO srchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminLoginId(adminLoginId)
                .srchAdminPw(adminPwd)
                .build();
        return bizAdminMapper.findOne(srchBizAdminDTO);
    }


    @Override
    public BizAdminDTO findOneByLoginId(String adminLoginId) throws BizServiceException {
        SrchBizAdminDTO srchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminLoginId(adminLoginId)
                .build();
        return bizAdminMapper.findOne(srchBizAdminDTO);
    }

    /**
     * 관리자 목록 조회
     *
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminDTO> findList(SrchBizAdminDTO pSrchBizAdminDTO) throws BizServiceException {
        return bizAdminMapper.findList(pSrchBizAdminDTO);
    }

    /**
     * 게시글 건수 조회
     *
     * @param srchBizAdminDTO
     * @return
     */
    @Override
    public Integer count(SrchBizAdminDTO srchBizAdminDTO) {
        return bizAdminMapper.count(srchBizAdminDTO);
    }

    /**
     * 관리자 등록/수정 처리
     *
     * @param pRegistId
     * @param pBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public void executeSaveAdmin(String pRegistId, BizAdminDTO pBizAdminDTO) throws BizServiceException {
        String sOperation = LogUtils.getOperation(this.getClass(), "executeSaveAdmin");

        // 등록/수정자 정보 셋팅
        pBizAdminDTO.setRegistId(pRegistId);
        // 관리자 고유ID
        String sAdminUuid = pBizAdminDTO.getAdminUuid();

        LogUtils.info(sOperation, "isNull : ", StringUtils.isNull(sAdminUuid));

        // 등록/수정 처리 확인
        if (StringUtils.isNull(sAdminUuid)) {

            BizAdminDTO rsBizAdminDTO = this.findOneByLoginId(pBizAdminDTO.getAdminLoginId());
            if (rsBizAdminDTO != null) {
                throw new ValidationCheckException(E9106, "로그인ID");
            }

            String sAdminPw = pBizAdminDTO.getAdminPw();
            if (StringUtils.isNull(sAdminPw))
                throw new ValidationCheckException(E9100, "비밀번호");


            // 비밀번호 암호화 처리 Spring Security
            String sEncNewAdminPw = passwordEncoder.encode(pBizAdminDTO.getAdminPw());
            pBizAdminDTO.setAdminPw(sEncNewAdminPw);
            bizAdminMapper.insert(pBizAdminDTO);
        } else {
            // 신규 비밀번호
            String sNewAdminPw = pBizAdminDTO.getAdminPw();

            // 비밀번호 변경시 진행
            if (StringUtils.isNotNull(sNewAdminPw)) {
                // 관리자 정보 조회
                BizAdminDTO rsBizAdminDTO = this.findOneByAdminMstUUID(sAdminUuid);

                // DB에 저장되어있는 암호화된 값과 신규 들어온 비밀번호가 같은지 확인
                boolean bFlag = passwordEncoder.matches(pBizAdminDTO.getAdminPw(), rsBizAdminDTO.getAdminPw());
                if (!bFlag) {
                    pBizAdminDTO.setPwChangeYn("Y");
                    // 비밀번호 암호화 처리 Spring Security
                    String sEncNewAdminPw = passwordEncoder.encode(pBizAdminDTO.getAdminPw());
                    pBizAdminDTO.setAdminPw(sEncNewAdminPw);
                }
            }

            bizAdminMapper.update(pBizAdminDTO);
        }
    }

    /**
     * 관리자 비밀번호 수정 처리
     *
     * @param pRegistId
     * @param adminUuid
     * @param curAdminPw
     * @param newAdminPw
     * @return
     * @throws Exception
     */
    @Override
    public void executeModifyAdminPw(String pRegistId, String adminUuid, String curAdminPw, String newAdminPw) throws BizServiceException {
        // validate: 현재 비밀번호 유효성 체크
        String encodedSavedAdminPw = findOneByAdminMstUUID(adminUuid).getAdminPw();
        if (!passwordEncoder.matches(curAdminPw, encodedSavedAdminPw)) {
            throw new ValidationCheckException(E9105, "현재 비밀번호");
        }

        BizAdminDTO bizAdminDTO = BizAdminDTO.builder()
                .adminUuid(adminUuid)
                .pwChangeYn("Y")
                .adminPw(passwordEncoder.encode(newAdminPw))
                .build();
        bizAdminDTO.setRegistId(pRegistId);

        bizAdminMapper.update(bizAdminDTO);
    }

    /**
     * 관리자 삭제 처리
     *
     * @param pRegistId
     * @param pAdminUuidList
     * @return
     * @throws Exception
     */
    @Override
    public void executeRemoveAdmin(String pRegistId, List<String> pAdminUuidList) throws BizServiceException {

        for (String pAdminUuid : pAdminUuidList) {
            BizAdminDTO cBizAdminDTO = BizAdminDTO.builder()
                    .adminUuid(pAdminUuid)
                    .build();
            this.delete(pRegistId, cBizAdminDTO);
        }

    }

    /**
     * 관리자 삭제 처리
     *
     * @param pRegistId
     * @param pBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public void delete(String pRegistId, BizAdminDTO pBizAdminDTO) throws BizServiceException {
        pBizAdminDTO.setRegistId(pRegistId);
        bizAdminMapper.delete(pBizAdminDTO);
    }

    /**
     * 관리자 삭제 처리
     *
     * @param pRegistId
     * @param pBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public void remove(String pRegistId, BizAdminDTO pBizAdminDTO) throws BizServiceException {
        pBizAdminDTO.setRegistId(pRegistId);
        bizAdminMapper.remove(pBizAdminDTO);
    }
}
