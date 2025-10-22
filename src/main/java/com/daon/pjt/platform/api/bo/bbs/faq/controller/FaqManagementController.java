package com.daon.pjt.platform.api.bo.bbs.faq.controller;

import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.service.FaqService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.daon.pjt.core.utils.RequestUtils.getAdminUuidFromRequestHeader;

/**
 * FaqManagementController.java
 * 게시판관리 > FAQ 화면용 api Controller
 *
 * @author 김예림
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림			최초 작성 - Sample 코드
 *   2025-10-20	강석원			비즈니스 로직 추가
 * </pre>
 * @since 2025-10-16
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiFaqController")
@RequestMapping(value = "/api/faqMng")
public class FaqManagementController {

    private final FaqService faqService;

    /**
     * 게시판관리 > FAQ관리 > 조회
     * FAQ관리 목록 조회
     *
     * @param reqFaqListDTO
     * @return
     */
    @PostMapping(value = "/getFaqManageList")
    @Operation(summary = "FAQ 조회")
    public ResFaqListDTO getFaqManageList(@Valid @RequestBody ReqFaqListDTO reqFaqListDTO) {
        return faqService.getFaqManageList(reqFaqListDTO);
    }

    /**
     * 게시판관리 > FAQ관리 > 상세 조회
     * FAQ관리 상세 조회
     *
     * @param reqFaqDetailDTO
     * @return
     */
    @PostMapping(value = "/getFaqDetail")
    @Operation(summary = "FAQ 상세 조회")
    public ResFaqDetailDTO getFaqDetail(@Valid @RequestBody ReqFaqDetailDTO reqFaqDetailDTO) {
        return faqService.getFaqDetail(reqFaqDetailDTO);
    }

    /**
     * 게시판관리 > FAQ관리 > 등록/수정
     * FAQ관리 등록/수정 처리
     *
     * @param reqSaveFaqDTO
     * @return
     */
    @Operation(summary = "FAQ 등록 및 수정")
    @PostMapping(value = "/saveFaqMng")
    public ResSaveFaqDTO saveFaqMng(@Valid @RequestBody ReqSaveFaqDTO reqSaveFaqDTO,
                                    HttpServletRequest request) throws Exception {
        return faqService.saveFaqMng(reqSaveFaqDTO, getAdminUuidFromRequestHeader(request));
    }

    /**
     * 게시판관리 > FAQ관리 > 삭제
     * FAQ관리 삭제 처리
     *
     * @param reqRemoveFaqDTO
     * @return
     */
    @Operation(summary = "FAQ 삭제")
    @PostMapping(value = "/removeFaq")
    public ResRemoveFaqDTO removeFaq(@Valid @RequestBody ReqRemoveFaqDTO reqRemoveFaqDTO,
                                     HttpServletRequest request) throws Exception {
        return faqService.removeFaq(reqRemoveFaqDTO, getAdminUuidFromRequestHeader(request));
    }

}
