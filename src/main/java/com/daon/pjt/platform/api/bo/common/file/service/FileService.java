package com.daon.pjt.platform.api.bo.common.file.service;

import com.daon.pjt.platform.api.bo.common.file.dto.req.*;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileDeleteDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileListDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileUploadDTO;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

/**
 * 첨부파일 service
 *
 * @author 강석원
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-11-03	황인휘				최초 작성
 * </pre>
 * @since 2025-11-03
 */
public interface FileService {

    /**
     * 첨부파일 등록
     * @param reqFileUploadDTO
     * @param modrUuid
     * @return
     */
    ResFileUploadDTO saveFile(ReqFileUploadDTO reqFileUploadDTO, String modrUuid);

    /**
     * 첨부파일 목록 조회
     * @param reqFileListDTO
     * @return
     */
    ResFileListDTO getFileList(@Valid ReqFileListDTO reqFileListDTO);

    /**
     * 첨부파일 삭제
     * @param cReqFileDeleteDTO
     * @param modrUuid
     * @return
     */
    ResFileDeleteDTO removeFile(ReqFileDeleteDTO cReqFileDeleteDTO, String modrUuid);

    /**
     * 첨부파일 다운로드
     * @param response
     * @param reqFileDownloadDTO
     */
    void fileDownload(HttpServletResponse response, ReqFileDownloadDTO reqFileDownloadDTO);

    /**
     * 첨부파일 미리보기
     * @param response
     * @param reqFileViewDTO
     */
    void filePrevew(HttpServletResponse response, ReqFileViewDTO reqFileViewDTO);

}
