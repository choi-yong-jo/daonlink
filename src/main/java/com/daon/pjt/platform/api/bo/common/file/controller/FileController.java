package com.daon.pjt.platform.api.bo.common.file.controller;

import com.daon.pjt.platform.api.bo.common.file.dto.req.ReqFileDeleteDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.req.ReqFileDownloadDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.req.ReqFileListDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.req.ReqFileViewDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.*;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeCommonFileController")
@RequestMapping(value = "/api/common/file")
public class FileController {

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
    public ResFileUploadDTO upload(@RequestParam("file") List<MultipartFile> files,
                                   @RequestParam("atchmflCnncUuid") String atchmflCnncUuid) throws Exception {
        return new ResFileUploadDTO();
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
        return new ResFileListDTO();
    }

    /**
     * 첨부파일 DB정보 삭제 처리 및 파일 물리 삭제
     * @param cReqFileDeleteDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/fileDelete")
    @Operation(summary = "첨부파일 삭제", description = "")
    public ResFileDeleteDTO fileDelete(@Valid @RequestBody ReqFileDeleteDTO cReqFileDeleteDTO) throws Exception {
        return new ResFileDeleteDTO();
    }

    /**
     * 첨부파일 다운로드
     * @param cReqFileDownloadDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/fileDownload")
    @Operation(summary = "첨부파일 삭제", description = "")
    public ResFileDownloadDTO fileDownload(@Valid @RequestBody ReqFileDownloadDTO cReqFileDownloadDTO) throws Exception {
        return new ResFileDownloadDTO();
    }

    /**
     * 첨부파일 미리보기
     * @param cReqFileViewDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/fileDownload")
    @Operation(summary = "첨부파일 삭제", description = "")
    public ResFileViewDTO fileDownload(@Valid @RequestBody ReqFileViewDTO cReqFileViewDTO) throws Exception {
        return new ResFileViewDTO();
    }

}