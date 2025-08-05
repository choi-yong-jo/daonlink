package com.ssg.pjt.biz.common.admin.mapper;

import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchAdminDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BizAdminMapper {

    /**
     * 관리자 정보 조회
     * @param srchAdminDTO
     * @return
     * @throws Exception
     */
    public BizAdminDTO findOne(SrchAdminDTO srchAdminDTO) throws Exception;

    /**
     * 관리자 정보 등록
     * @param bizAdminDTO
     * @throws Exception
     */
    public void insert(BizAdminDTO bizAdminDTO) throws Exception;

}
