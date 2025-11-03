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
public class BizMultipartFileDTO extends CommonDTO {

    @Schema(description = "첨부파일연결고유ID", example = "")
    String atchmflCnncUuid;

    @Schema(description = "파일 목록", example = "")
    private List<MultipartFile> files;

    @Schema(description = "등록자고유ID", example = "")
    private String crtrUuid;

    @Schema(description = "수정자고유ID", example = "")
    private String modrUuid;

}
