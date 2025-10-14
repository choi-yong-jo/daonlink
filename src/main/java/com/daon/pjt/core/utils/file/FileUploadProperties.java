package com.daon.pjt.core.utils.file;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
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
@Data
@Component
@ConfigurationProperties(prefix = "file")
public class FileUploadProperties {

    private String upload;
    private String download;

}