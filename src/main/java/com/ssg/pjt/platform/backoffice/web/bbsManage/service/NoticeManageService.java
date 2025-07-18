package com.ssg.pjt.platform.backoffice.web.bbsManage.service;

import com.ssg.pjt.biz.dto.BoardDTO;

import java.util.List;
import java.util.Map;

public interface NoticeManageService {

	/**
	 * 목록 조회
	 * @param params
	 * @return
	 * @throws Exception
	 */
	List<BoardDTO> selectBoardList(Map<String, Object> params) throws Exception;

}
