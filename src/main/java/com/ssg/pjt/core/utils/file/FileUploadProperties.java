package com.ssg.pjt.core.utils.file;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * application.yml에서 file.upload 값을 읽어오는 설정 클래스입니다.
 *
 * <p><b>예시 설정:</b></p>
 * <pre>{@code
 * file:
 *   upload: C:/ssgTest
 * }</pre>
 *
 * <p><b>예시 사용:</b></p>
 * <pre>{@code
 * @Autowired
 * private FileUploadProperties fileUploadProperties;
 *
 * String uploadPath = fileUploadProperties.getUpload();
 * }</pre>
 */
@Component
@ConfigurationProperties(prefix = "file")
public class FileUploadProperties {
    private String upload;

    /**
     * 파일 업로드 루트 경로
     * 예: C:/ssgTest/fileUpload/
     */
    public String getUpload() {
        return upload;
    }

    public void setUpload(String upload) {
        this.upload = upload;
    }

}