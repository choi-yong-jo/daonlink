package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.BoardDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface NoticeManageMapper {

    /**
     * 게시판 조회
     * @param param
     * @return
     */
    List<BoardDTO> selectBoardList(Map<String, Object> param);

}
