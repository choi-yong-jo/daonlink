package com.daon.pjt.core.utils.file;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URLEncoder;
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
public class FileUtils {

    private final FileUploadProperties fileUploadProperties;
    private static String ROOT_UPLOAD_DIR;
    private static String ROOT_DOWNLOAD_DIR;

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
     * 파일을 날짜별 디렉토리에 저장하고 상대 경로를 반환합니다.
     *
     * <p><b>예시 사용:</b></p>
     * <pre>{@code
     * MultipartFile file = ...;
     * String path = FileUtils.upload(file);
     * // path: "2025/05/23/uuid_파일명.jpg"
     * }</pre>
     *
     * @param file 업로드할 파일 (MultipartFile)
     * @return 저장된 상대 경로 (예: 2025/05/23/uuid_파일명.jpg)
     * @throws IOException 저장 실패 시
     */
    public static String upload(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("업로드할 파일이 없습니다.");
        }

        String datePath = getDatePath(); // 날짜 경로
        Path uploadPath = Paths.get(ROOT_UPLOAD_DIR, "attFile" + "/" + datePath);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String originalName = file.getOriginalFilename();
        String saveName = UUID.randomUUID().toString() + "_" + originalName;
        Path filePath = uploadPath.resolve(saveName);
        file.transferTo(filePath.toFile());

        return datePath + "/" + saveName;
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
        File file = new File(ROOT_DOWNLOAD_DIR + relativePath);
        if (!file.exists()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("파일을 찾을 수 없습니다.");
            return;
        }

        String encodedName = URLEncoder.encode(downloadName, "UTF-8").replaceAll("\\+", "%20");

        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + encodedName + "\"");
        response.setHeader("Content-Length", String.valueOf(file.length()));

        try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(file));
             BufferedOutputStream out = new BufferedOutputStream(response.getOutputStream())) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.flush();
        }
    }

    /**
     * 파일명에서 확장자를 반환합니다.
     *
     * <p><b>예시 사용:</b></p>
     * <pre>{@code
     * String ext1 = FileUtils.getFileExtension("photo.jpg");  // "jpg"
     * String ext2 = FileUtils.getFileExtension("archive.tar.gz");  // "gz"
     * String ext3 = FileUtils.getFileExtension("noextension");  // ""
     * }</pre>
     *
     * @param filename 파일 이름 (예: "image.png", "document.pdf")
     * @return 확장자 문자열 (예: "png", "pdf"), 없으면 빈 문자열
     */
    public static String getFileExtension(String filename) {
        if (filename == null) return "";
        int dotIndex = filename.lastIndexOf(".");
        return (dotIndex == -1) ? "" : filename.substring(dotIndex + 1);
    }

    /**
     * 파일의 확장자가 허용된 확장자 목록에 포함되는지 확인합니다.
     *
     * <p><b>예시 사용:</b></p>
     * <pre>{@code
     * String[] allowed = { "jpg", "png", "gif" };
     * boolean ok1 = FileUtils.isAllowedExtension("image.jpg", allowed);  // true
     * boolean ok2 = FileUtils.isAllowedExtension("document.pdf", allowed);  // false
     * }</pre>
     *
     * @param filename 파일 이름
     * @param allowedExtensions 허용된 확장자 목록 (예: "jpg", "png")
     * @return 허용되면 true, 그렇지 않으면 false
     */
    public static boolean isAllowedExtension(String filename, String[] allowedExtensions) {
        String ext = getFileExtension(filename).toLowerCase();
        for (String allowed : allowedExtensions) {
            if (ext.equals(allowed.toLowerCase())) return true;
        }
        return false;
    }
}