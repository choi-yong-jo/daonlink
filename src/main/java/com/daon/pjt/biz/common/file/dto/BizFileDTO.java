package com.daon.pjt.biz.common.file.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "첨부파일 DTO")
public class BizFileDTO extends CommonDTO {

    @Schema(description = "파일 고유ID", example = "file-uuid-001")
    private String fileUuid;

    @Schema(description = "파일명", example = "document.pdf")
    private String fileNm;

    @Schema(description = "파일 경로", example = "/upload/2025/10/17/")
    private String filePath;

    @Schema(description = "파일 경로 URL", example = "https://host/upload/2025/10/17/")
    private String filePathUrl;

    @Schema(description = "보여질 파일명", example = "보고서.pdf")
    private String viewFileNm;

    @Schema(description = "파일 사이즈(byte)", example = "102400")
    private Long fileSize;

    @Schema(description = "연결 고유ID", example = "combine-uuid-001")
    private String combineUuid;

    @Schema(description = "정렬순서", example = "1")
    private Integer sortSeq;

    @Schema(description = "첨부파일 연결고유ID", example = "atchmfl-cnnc-uuid-001")
    private String atchmflCnncUuid;

    @Schema(description = "로그인 시 미리보기 여부(Y/N)", example = "Y")
    private String loginViewYn;

    @Schema(description = "등록자고유ID", example = "")
    private String crtrUuid;

    @Schema(description = "수정자고유ID", example = "")
    private String modrUuid;

}
