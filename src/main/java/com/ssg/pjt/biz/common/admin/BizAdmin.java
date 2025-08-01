package com.ssg.pjt.biz.common.admin;

import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchAdminDTO;

public interface BizAdmin {
    /**
     * 관리자 정보 조회
     * @param adminMstUUID : 관리자고유ID
     * @return
     * @throws Exception
     */
    public BizAdminDTO findOneByAdminMstUUID(String adminMstUUID) throws Exception;


    /**
     * 관리자 정보 조회
     * @param adminLoginId : 관리자ID
     * @param adminPwd : 관리자PW
     * @return
     * @throws Exception
     */
    public BizAdminDTO findOne(String adminLoginId, String adminPwd) throws Exception;

    /**
     * 관리자 ID로 간리자 정보 조회
     * @param adminLoginId : 관리자고유ID
     * @return BizAdminDTO
     * @throws Exception
     */
    public BizAdminDTO findOneByLoginId(String adminLoginId) throws Exception;
}
