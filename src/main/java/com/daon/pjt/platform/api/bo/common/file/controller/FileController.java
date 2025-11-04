package com.daon.pjt.platform.api.bo.common.file.controller;

import com.daon.pjt.platform.api.bo.common.file.dto.req.*;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileDeleteDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileListDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileUploadDTO;
import com.daon.pjt.platform.api.bo.common.file.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.daon.pjt.core.utils.RequestUtils.getAdminUuidFromRequestHeader;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeCommonFileController")
@RequestMapping(value = "/api/common/file")
public class FileController {

    private final FileService fileService;

    /**
     * 에디터에서 이미지 파일 서버에 올리기
     *
     * @param file
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/uploadImage" )
    @Operation(summary = "에디터 첨부파일 업로드", description = "")
    public ResFileUploadDTO uploadImage(HttpServletRequest request, @RequestParam("upload") MultipartFile file) throws Exception {
        List<MultipartFile> files = new ArrayList<>();
        files.add(file);

        ReqFileUploadDTO reqFileUploadDTO = ReqFileUploadDTO.builder()
                .atchmflCnncUuid("")
                .files(files)
                .build();

        return fileService.saveFile(reqFileUploadDTO, getAdminUuidFromRequestHeader(request));
    }

    /**
     * 첨부파일 저장 및 DB에 정보 저장
     * 1. 첨부파일의 정보를 디비에 등록
     * 2. 파일을 특정 경로에 저장한다.
     * 3. atchmflCnncUuid 파라미터값이 있으면 리턴도 atchmflCnncUuid값 그대로 돌려준다.
     * 4. atchmflCnncUuid 파라미터값이 없으면 새로운 atchmflCnncUuid값을 생성하여 돌려준다.
     *
     * @param files
     * @param atchmflCnncUuid
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/upload")
    @Operation(summary = "첨부파일 업로드", description = "")
    public ResFileUploadDTO upload(HttpServletRequest request,
                                   @RequestParam("file") List<MultipartFile> files,
                                   @RequestParam("atchmflCnncUuid") String atchmflCnncUuid) throws Exception {
        ReqFileUploadDTO reqFileUploadDTO = ReqFileUploadDTO.builder()
                .atchmflCnncUuid(atchmflCnncUuid)
                .files(files)
                .build();

        return fileService.saveFile(reqFileUploadDTO, getAdminUuidFromRequestHeader(request));
    }

    /**
     * 첨부파일 목록 조회
     *
     * @param cReqFileListDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/fileList")
    @Operation(summary = "업체 목록 조회", description = "")
    public ResFileListDTO getCompanyManageList(@Valid @RequestBody ReqFileListDTO cReqFileListDTO) throws Exception {
        return fileService.getFileList(cReqFileListDTO);
    }

    /**
     * 첨부파일 DB정보 삭제 처리 및 파일 물리 삭제
     * @param cReqFileDeleteDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/fileDelete")
    @Operation(summary = "첨부파일 삭제", description = "")
    public ResFileDeleteDTO fileDelete(HttpServletRequest request,
                                       @Valid @RequestBody ReqFileDeleteDTO cReqFileDeleteDTO) throws Exception {
        return fileService.removeFile(cReqFileDeleteDTO, getAdminUuidFromRequestHeader(request));
    }

    /**
     * 첨부파일 다운로드
     * @param response
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/fileDownload")
    @Operation(summary = "첨부파일 다운로드", description = "")
    public void fileDownload(HttpServletResponse response, ReqFileDownloadDTO cReqFileDownloadDTO) throws Exception {
        fileService.fileDownload(response, cReqFileDownloadDTO);
    }

    /**
     * 첨부파일 미리보기
     * @param response
     * @param cReqFileViewDTO
     * @throws Exception
     */
    @RequestMapping(value = "/filePrevew")
    @Operation(summary = "첨부파일 미리보기", description = "")
    public void filePrevew(HttpServletResponse response, ReqFileViewDTO cReqFileViewDTO) throws Exception {
        fileService.filePrevew(response, cReqFileViewDTO);
    }

}