package com.ssg.pjt.platform.backoffice.web.comm.mapper;

import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.biz.dto.CommonCodeDTO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface CommonMapper {

    /**
     * 공통 코드 목록 조회
     * @param params
     * @return
     */
    List<CommonCodeDTO> selectCommonCodeList(Map<String, Object> params);

    /**
     * 화면 권한별 버튼 YN 여부 조회
     * @param params
     * @return
     */
    AuthMenuMppDTO selectPageAuthBtnYn(Map<String, Object> params);

}
