package com.daon.pjt.biz.common.menu.mapper;

import com.daon.pjt.biz.common.menu.dto.BizMenuDTO;
import com.daon.pjt.biz.common.menu.dto.BizMenuMstDTO;
import com.daon.pjt.biz.common.menu.dto.SrchBizMenuDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * MenuMapper.java
 * Menu관련 Mapper
 *
 * @author 김윤섭
 * @since 2025-08-04
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-04	김윤섭				최초 작성
 * </pre>
 */
@Mapper
public interface BizMenuMapper {

    /**
     * 메뉴 목록 조회
     * @param pSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    BizMenuMstDTO findOne(SrchBizMenuDTO pSrchBizMenuDTO) throws Exception;

    /**
     * 메뉴 목록 조회
     * @param pSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    List<BizMenuDTO> findList(SrchBizMenuDTO pSrchBizMenuDTO) throws Exception;

    /**
     * 메뉴 삭제
     * @param pBizMenuMstDTO
     * @throws Exception
     */
    void removeOne(BizMenuMstDTO pBizMenuMstDTO) throws Exception;

    /**
     * 메뉴 삭제
     * @param pBizMenuMstDTO
     * @throws Exception
     */
    void deleteOne(BizMenuMstDTO pBizMenuMstDTO) throws Exception;

    /**
     * 권한 메뉴 목록 조회
     * @param pSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    List<BizMenuDTO> findListByAuthMenuList(SrchBizMenuDTO pSrchBizMenuDTO) throws Exception;

    /**
     * 메뉴 등록 처리
     * @param pBizMenuMstDTO
     * @throws Exception
     */
    void insertMenuMst(BizMenuMstDTO pBizMenuMstDTO) throws Exception;

    /**
     * 메뉴 수정 처리
     * @param pBizMenuMstDTO
     * @throws Exception
     */
    void updateMenuMst(BizMenuMstDTO pBizMenuMstDTO) throws Exception;

}
