package com.daon.pjt.core.utils.editor;

import com.daon.pjt.core.utils.file.FileUploadProperties;
import com.daon.pjt.core.utils.response.CommonResponse;
import com.daon.pjt.core.utils.response.ResponseUtil;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/editor")
public class EditorController {

    private final FileUploadProperties fileUploadProperties;
    private static String ROOT_UPLOAD_DIR;
    private static String ROOT_DOWNLOAD_DIR;

    public EditorController(FileUploadProperties fileUploadProperties) {
        this.fileUploadProperties = fileUploadProperties;
    }

    @PostConstruct
    private void init() {
        ROOT_UPLOAD_DIR = fileUploadProperties.getUpload();
        ROOT_DOWNLOAD_DIR = fileUploadProperties.getDownload();

        if (!ROOT_UPLOAD_DIR.endsWith("/")) {
            ROOT_DOWNLOAD_DIR += "/";
        }

        if (!ROOT_UPLOAD_DIR.endsWith("/")) {
            ROOT_DOWNLOAD_DIR += "/";
        }
    }

    /**
     * 에디터에서 이미지 파일 서버에 올리기
     *
     * @param file
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/uploadImage" )
    public ResponseEntity<CommonResponse<String>> uploadImage(@RequestParam("image") MultipartFile file) throws Exception {
        // 날짜 경로 생성
        String datePath = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));

        // WebMvcConfig.addResourceHandlers 부분도 같이 수정 해줘야 함.
        String uploadDir = ROOT_UPLOAD_DIR + "edtior" + "/" + datePath;

        // 폴더 생성
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // 파일명 생성 및 저장
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        File destination = new File(dir, filename);
        file.transferTo(destination);

        // 에디터에 넣을 URL 생성 (예: 정적 파일로 공개된 경로)
        String imageUrl = ROOT_DOWNLOAD_DIR + "edtior" + "/" + datePath + "/" + filename;

        return ResponseUtil.ok(imageUrl);
    }
}
