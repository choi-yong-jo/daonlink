package com.daon.pjt.biz.common.file;

import com.daon.pjt.biz.common.file.dto.BizFileDTO;
import com.daon.pjt.biz.common.file.dto.BizMultipartFileDTO;
import com.daon.pjt.biz.common.file.dto.BizSrchFileDTO;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

public interface BizFile {

    /**
     * 첨부파일 저장
     *
     * @param bizMultipartFileDTO
     * @return
     */
    String executeSave(BizMultipartFileDTO bizMultipartFileDTO);

    /**
     * 첨부파일 다건 조회
     * @param bizSrchFileDTO
     * @return
     */
    List<BizFileDTO> findList(BizSrchFileDTO bizSrchFileDTO);

    /**
     * 첨부파일 삭제
     * @param bizSrchFileDTO
     * @param modrUuid
     */
    void executeRemove(BizSrchFileDTO bizSrchFileDTO, String modrUuid);

    /**
     * 첨부파일 다운로드
     * @param response
     * @param bizSrchFileDTO
     */
    void fileDownload(HttpServletResponse response, BizSrchFileDTO bizSrchFileDTO);

    /**
     * 첨부파일 미리보기
     * @param response
     * @param bizSrchFileDTO
     */
    void filePrevew(HttpServletResponse response, BizSrchFileDTO bizSrchFileDTO);

}
