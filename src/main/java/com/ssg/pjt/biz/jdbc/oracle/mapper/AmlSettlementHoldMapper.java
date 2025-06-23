package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.AmlSettlementHoldDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface AmlSettlementHoldMapper {

    /**
     * 정산중지/해제 대상 조회
     * @param param
     * @return
     */
    List<AmlSettlementHoldDTO> selectAmlSettlementHoldList(Map<String, Object> param);

    /**
     * 건별 정산중지/해제 대상 조회
     * @param param
     * @return
     */
    List<AmlSettlementHoldDTO> selectAmlSettlementHoldAccountList(Map<String, Object> param);


}
