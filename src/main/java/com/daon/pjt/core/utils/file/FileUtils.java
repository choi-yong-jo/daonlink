package com.daon.pjt.core.utils.file;

import com.daon.pjt.biz.common.file.dto.BizFileDTO;
import com.daon.pjt.core.utils.StringUtils;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 파일 업로드/다운로드 유틸 클래스
 * <p>
 * 루트 디렉토리: C:/ssgTest/fileUpload/
 * 파일은 날짜별 폴더 구조(yyyy/MM/dd)로 저장됨
 */
@Slf4j
@Component
public class FileUtils {

    private final FileUploadProperties fileUploadProperties;
    private static String ROOT_UPLOAD_DIR;
    private static String ROOT_DOWNLOAD_DIR;

    /**
     * 생성자입니다. FileUploadProperties 객체를 초기화합니다.
     *
     * @param fileUploadProperties 파일 업로드와 다운로드 경로 설정을 포함하는 속성 객체
     */
    public FileUtils(FileUploadProperties fileUploadProperties) {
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
     * 현재 날짜 기준 경로 생성 (yyyy/MM/dd 형식)
     *
     * @return 날짜 경로 문자열
     */
    private static String getDatePath() {
        LocalDate today = LocalDate.now();
        return today.format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    }

    /**
     * 지정된 디렉터리에 파일을 업로드하고, 충돌을 방지하기 위해 고유한 이름으로 저장합니다.
     * 그리고 업로드된 파일의 세부 정보를 반환합니다.
     *
     * @param file - 업로드할 파일을 나타내는 MultipartFile
     * @return - 이름, 경로, URL, 크기, 원래 이름 등 업로드된 파일의 세부 정보를 포함하는 FileMstDTO 객체
     * @throws IOException - 파일 업로드 중 I/O 오류가 발생하는 경우
     * @throws IllegalArgumentException - 제공된 파일이 null이거나 비어 있는 경우
     */
    public static BizFileDTO upload(MultipartFile file) throws IOException {
        // 첨부파일이 null 또는 비어있는 경우 예외를 발생시킴
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("업로드할 파일이 없습니다.");
        }

        // 현재 날짜를 기준으로 폴더 경로를 생성 (예: "2025/06/26" 형식의 경로)
        String datePath = getDatePath(); // 날짜 경로

        // 실제 업로드 대상 경로를 생성 (ROOT_UPLOAD_DIR 하위에 "attFile/날짜 경로"로 설정)
        Path uploadPath = Paths.get(ROOT_UPLOAD_DIR, "attFile" + "/" + datePath);

        // 업로드 경로가 없는 경우 해당 디렉토리를 생성
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // 업로드 파일의 원본 이름 가져오기 (예: "example.jpg")
        String originalName = file.getOriginalFilename();

        // 파일 충돌 방지를 위해 UUID로 고유한 이름을 생성 (예: "3f0d3db2-4ecb-43bf-bc6e")
        String saveName = UUID.randomUUID().toString();

        // 업로드 경로 하위에 파일을 위치시킬 최종 경로 생성
        Path filePath = uploadPath.resolve(saveName);

        // 실제로 파일을 지정된 파일 경로에 저장
        file.transferTo(filePath.toFile());

        // 업로드된 파일 정보를 담을 Object 생성
        return BizFileDTO.builder()
                .fileNm(StringUtils.nullToBlank(saveName))                                  // 저장된 파일 이름 (UUID 포함된 고유 이름)
                .filePath(StringUtils.nullToBlank(uploadPath))                              // 파일이 저장된 경로 객체
                .filePathUrl(StringUtils.nullToBlank(uploadPath + "/" + saveName))      // 파일 경로와 저장 이름을 합친 전체 URL (String 형태)
                .viewFileNm(StringUtils.nullToBlank(originalName))                          // 사용자가 업로드한 원본 파일 이름
                .fileSize(file.getSize())                                                   // 첨부파일의 크기 (바이트 단위)
                .build();
    }

    /**
     * 저장된 파일을 다운로드합니다. 파일 경로는 상대 경로로 전달받습니다.
     *
     * <p><b>예시 사용:</b></p>
     * <pre>{@code
     * FileUtils.download(response,
     *                    "2025/05/23/uuid_파일명.jpg",
     *                    "다운로드파일.jpg");
     * }</pre>
     *
     * @param response       HttpServletResponse (컨트롤러에서 주입)
     * @param relativePath   저장된 상대 경로 (예: 2025/05/23/uuid_파일명.jpg)
     * @param downloadName   사용자에게 보여질 파일명
     * @throws IOException   전송 실패 시
     */
    public static void download(HttpServletResponse response, String relativePath, String downloadName) throws IOException {
        // 파일 객체 생성
        File file = new File(relativePath);

        // 파일 MIME 타입 설정
        String fileType = Files.probeContentType(file.toPath());
        if (fileType == null) {
            fileType = "application/octet-stream"; // 기본 MIME 타입 설정
        }
        response.setContentType(fileType);

        // 다운로드 파일명 설정
        String encodedName = URLEncoder.encode(downloadName, StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + encodedName + "\"");
        response.setHeader("Content-Length", String.valueOf(file.length()));

        // 파일 데이터 전송
        try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(file));
             BufferedOutputStream out = new BufferedOutputStream(response.getOutputStream())) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.flush();
            log.info("파일 다운로드가 완료되었습니다. 파일명: {}", downloadName);
        } catch (IOException e) {
            log.error("파일 다운로드 중 오류 발생: {}", file.getAbsolutePath(), e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 저장된 파일을 물리적으로 삭제하는 메소드입니다.
     *
     * @param relativePath 삭제할 파일의 상대 경로 (예: "2025/06/26/uuid_파일명.jpg")
     * @return 삭제 성공 여부
     */
    public static boolean delete(String relativePath) throws IOException {
        // 파일 경로 설정
        File file = new File(relativePath);

        // 파일이 존재하면 삭제 시도
        if (file.exists()) {
            return file.delete();
        } else {
            // 파일이 존재하지 않음을 알림
            log.error("파일이 존재하지 않습니다 {}", relativePath);
            return false;
        }
    }

    /**
     * 첨부파일 미리보기
     * @param response
     * @param relativePath
     * @param downloadName
     * @throws IOException
     */
    public static void filePrevew(HttpServletResponse response, String relativePath, String downloadName) throws IOException {
        // 파일 타입(확장자) 판별
        String fileType = downloadName.substring(downloadName.lastIndexOf('.') + 1).toLowerCase();
        String contentType = switch (fileType) {
            case "jpg", "jpeg" -> "image/jpeg";
            case "png" -> "image/png";
            case "gif" -> "image/gif";
            case "pdf" -> "application/pdf";
            case "txt" -> "text/plain; charset=UTF-8";
            default -> "application/octet-stream";
        };

        response.setContentType(contentType);

        // 파일 스트림을 읽어 응답 스트림에 씀
        try (java.io.InputStream is = new java.io.FileInputStream(relativePath);
             java.io.OutputStream os = response.getOutputStream()) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.flush();
        }
    }

}