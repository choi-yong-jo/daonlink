package com.daon.pjt.biz.common.file.mapper;

import com.daon.pjt.biz.common.file.dto.BizFileDTO;
import com.daon.pjt.biz.common.file.dto.BizSrchFileDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizFileMapper {

    /**
     * 첨부파일연결고유ID 생성
     *
     * @return
     */
    String getAtchmflCnncUuid();

    /**
     * 첨부파일 추가
     *
     * @param bizFileDTO
     * @return
     */
    Integer insert(BizFileDTO bizFileDTO);

    /**
     * 첨부파일 다건 조회
     *
     * @param bizSrchFileDTO
     * @return
     */
    List<BizFileDTO> selectList(BizSrchFileDTO bizSrchFileDTO);

    /**
     * 첨부파일 삭제
     * @param bizFileDTO
     */
    void deleteFile(BizFileDTO bizFileDTO);

}
