package com.daon.pjt.platform.api.bo.common.file.service.impl;

import com.daon.pjt.biz.common.file.BizFile;
import com.daon.pjt.biz.common.file.dto.BizMultipartFileDTO;
import com.daon.pjt.biz.common.file.dto.BizSrchFileDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.FileListDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.req.*;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileDeleteDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileListDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileUploadDTO;
import com.daon.pjt.platform.api.bo.common.file.service.FileService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 첨부파일
 *
 * @author 황인휘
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
@Slf4j
@Service(value = "BackofficeFileServiceImpl")
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final BizFile bizFile;

    /**
     * 첨부파일 등록
     * @param reqFileUploadDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResFileUploadDTO saveFile(ReqFileUploadDTO reqFileUploadDTO, String modrUuid) {
        BizMultipartFileDTO bizMultipartFileDTO = BizMultipartFileDTO.builder()
                .files(reqFileUploadDTO.getFiles())
                .atchmflCnncUuid(reqFileUploadDTO.getAtchmflCnncUuid())
                .crtrUuid(modrUuid)
                .modrUuid(modrUuid)
                .build();

        String atchmflCnncUuid = bizFile.executeSave(bizMultipartFileDTO);

        return ResFileUploadDTO.builder()
                .atchmflCnncUuid(atchmflCnncUuid)
                .build();
    }

    /**
     * 첨부파일 목록 조회
     * @param reqFileListDTO
     * @return
     */
    @Override
    public ResFileListDTO getFileList(ReqFileListDTO reqFileListDTO) {
        BizSrchFileDTO bizSrchFileDTO = BizSrchFileDTO.builder()
                .atchmflCnncUuid(reqFileListDTO.getAtchmflCnncUuid())
                .build();

        //목록 조회
        List<FileListDTO> rsFileList = bizFile.findList(bizSrchFileDTO).stream()
                .map(bizFileDTO -> FileListDTO.builder().fileNm(bizFileDTO.getFileNm())
                        .atchmflCnncUuid(bizFileDTO.getAtchmflCnncUuid())
                        .fileUuid(bizFileDTO.getFileUuid())
                        .fileNm(bizFileDTO.getFileNm())
                        .fileSize(bizFileDTO.getFileSize())
                        .filePath(bizFileDTO.getFilePath())
                        .viewFileNm(bizFileDTO.getViewFileNm())
                        .filePathUrl(bizFileDTO.getFilePathUrl())
                        .build()
                ).toList();

        return ResFileListDTO.builder()
                .fileList(rsFileList)
                .build();
    }

    /**
     * 첨부파일 삭제
     * @param reqFileDeleteDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResFileDeleteDTO removeFile(ReqFileDeleteDTO reqFileDeleteDTO, String modrUuid) {
        BizSrchFileDTO bizSrchFileDTO = BizSrchFileDTO.builder()
                .atchmflCnncUuid(reqFileDeleteDTO.getSrchAtchmflCnncUuid())
                .fileUuid(reqFileDeleteDTO.getSrchFileUuid())
                .build();

        bizFile.executeRemove(bizSrchFileDTO, modrUuid);

        return ResFileDeleteDTO.builder()
                .atchmflCnncUuid(reqFileDeleteDTO.getSrchAtchmflCnncUuid())
                .fileUuid(reqFileDeleteDTO.getSrchFileUuid())
                .build();
    }

    /**
     * 첨부파일 다운로드
     * @param response
     * @param reqFileDownloadDTO
     */
    @Override
    public void fileDownload(HttpServletResponse response, ReqFileDownloadDTO reqFileDownloadDTO) {
        BizSrchFileDTO bizSrchFileDTO = BizSrchFileDTO.builder()
                .atchmflCnncUuid(reqFileDownloadDTO.getSrchAtchmflCnncUuid())
                .fileUuid(reqFileDownloadDTO.getSrchFileUuid())
                .build();

        bizFile.fileDownload(response, bizSrchFileDTO);
    }

    /**
     * 첨부파일 미리보기
     * @param response
     * @param reqFileViewDTO
     */
    @Override
    public void filePrevew(HttpServletResponse response, ReqFileViewDTO reqFileViewDTO) {
        BizSrchFileDTO bizSrchFileDTO = BizSrchFileDTO.builder()
                .atchmflCnncUuid(reqFileViewDTO.getSrchAtchmflCnncUuid())
                .fileUuid(reqFileViewDTO.getSrchFileUuid())
                .build();

        bizFile.filePrevew(response, bizSrchFileDTO);
    }

}
