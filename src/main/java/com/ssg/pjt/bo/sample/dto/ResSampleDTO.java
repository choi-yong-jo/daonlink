package com.ssg.pjt.bo.sample.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * packageName    : com.ssg.pjt.bo.sample.dto
 * fileName       : ResSampleDTO
 * author         : Daonlink
 * date           : 2025-06-04 오전 9:45
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025-06-04        Daonlink       최초 생성
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResSampleDTO {
    private String boardSeq;
    private String category;
    private String viewTypCd;
    private String urgYn;
    private String sttDt;
    private String sttTm;
    private String stpDt;
    private String stpTm;
    private String title;
    private String cntnt;
    private String viewYn;
    private String useYn;
    private String instId;
    private LocalDateTime instDttm;
    private String updtId;
    private LocalDateTime updtDttm;
    private String resultCode;
    private String resultMsg;
    private List<ResSampleDTO> resultData;
}
