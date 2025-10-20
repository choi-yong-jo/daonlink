package com.daon.pjt.platform.api.bo.bbs.faq.service;

import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResSaveFaqDTO;
import jakarta.validation.Valid;

/**
 * FAQ service
 *
 * @author 강석원
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-20	강석원				최초 작성
 * </pre>
 * @since 2025-10-20
 */
public interface FaqService {

    /**
     * 게시판관리 > FAQ > 조회
     * FAQ 목록 조회
     *
     * @param reqFaqListDTO
     * @return
     */
    ResFaqListDTO getFaqManageList(@Valid ReqFaqListDTO reqFaqListDTO);

    /**
     * 게시판관리 > FAQ > 상세 조회
     * FAQ 상세 조회
     *
     * @param reqFaqDetailDTO
     * @return
     */
    ResFaqDetailDTO getFaqDetail(@Valid ReqFaqDetailDTO reqFaqDetailDTO);

    /**
     * 게시판관리 > FAQ > 등록/수정
     * FAQ 등록/수정 처리
     *
     * @param reqSaveFaqDTO
     * @param modrUuid
     * @return
     */
    ResSaveFaqDTO saveFaqMng(@Valid ReqSaveFaqDTO reqSaveFaqDTO, String modrUuid);

    /**
     * 게시판관리 > FAQ > 삭제
     * FAQ 삭제 처리
     *
     * @param reqRemoveFaqDTO
     * @param modrUuid
     * @return
     */
    ResRemoveFaqDTO removeFaq(@Valid ReqRemoveFaqDTO reqRemoveFaqDTO, String modrUuid);
}
