package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.ResAccountTransactionDataDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface AccountTransactionMapper {

    /**
     * 통장 입출금 내역 조회 요청
     */
    List<ResAccountTransactionDataDTO> selectAccountTransaction(Map<String, Object> param);

}
