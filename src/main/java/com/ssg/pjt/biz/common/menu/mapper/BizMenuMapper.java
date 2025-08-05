package com.ssg.pjt.biz.common.menu.mapper;

import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import com.ssg.pjt.biz.common.menu.dto.SrchBizMenuDTO;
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
     * @param cSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    public List<BizMenuDTO> findList(SrchBizMenuDTO cSrchBizMenuDTO) throws Exception;

    /**
     * 권한 메뉴 목록 조회
     * @param cSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    public List<BizMenuDTO> findListByAuthMenuList(SrchBizMenuDTO cSrchBizMenuDTO) throws Exception;

}
