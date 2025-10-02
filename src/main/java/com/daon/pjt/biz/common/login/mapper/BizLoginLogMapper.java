package com.daon.pjt.biz.common.login.mapper;

import com.daon.pjt.biz.common.login.dto.BizLoginLogDTO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 로그인 이력 관리 Mapper
 * @date 2025-07-31
 */
@Mapper
public interface BizLoginLogMapper {

    /**
     * 로그인 이력관리 등록
     * @param cBizLoginLogDTO
     * @throws Exception
     */
    public void insertLoginLog( BizLoginLogDTO cBizLoginLogDTO) throws Exception;
}
