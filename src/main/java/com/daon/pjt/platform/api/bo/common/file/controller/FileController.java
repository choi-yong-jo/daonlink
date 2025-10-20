package com.daon.pjt.platform.api.bo.common.file.controller;

import com.daon.pjt.platform.api.bo.common.file.dto.req.ReqFileUploadDTO;
import com.daon.pjt.platform.api.bo.common.file.dto.res.ResFileUploadDTO;
import io.swagger.v3.oas.annotations.Operation;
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
     * 첨부파일 업로드
     * @param files
     * @param cReqFileUploadDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/upload")
    @Operation(summary = "첨부파일 업로드", description = "")
    public ResFileUploadDTO upload(@RequestParam("file") List<MultipartFile> files,
                                   @RequestBody ReqFileUploadDTO cReqFileUploadDTO) throws Exception {
        return new ResFileUploadDTO();
    }

}