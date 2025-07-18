package com.ssg.pjt.platform.backoffice.web.bbsManage.service.impl;

import com.ssg.pjt.biz.dto.BoardDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.NoticeManageMapper;
import com.ssg.pjt.platform.backoffice.web.bbsManage.service.NoticeManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class NoticeManageServiceImpl implements NoticeManageService {

	@Autowired
	NoticeManageMapper noticeManageMapper;

	/**
	 * 목록 조회
	 * @param params
	 * @return
	 * @throws Exception
	 */
	@Override
	public List<BoardDTO> selectBoardList(Map<String, Object> params) throws Exception {
		return noticeManageMapper.selectBoardList(params);
	}

}
