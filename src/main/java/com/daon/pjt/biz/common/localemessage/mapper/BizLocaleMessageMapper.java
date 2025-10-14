package com.daon.pjt.biz.common.localemessage.mapper;


import com.daon.pjt.biz.common.localemessage.dto.LocaleMessageDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * BizLocaleMessageMapper.java
 * [공통] 다국어 언어 메시지 설정 관련
 *
 *
 * @author 김윤섭
 * @since 2025-07-14
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭				최초 작성
 * </pre>
 */
@Mapper
public interface BizLocaleMessageMapper {
	
	/**
	 * locale message 값 조회
	 * @param pLocaleMessageDTO
	 * @return
	 * @throws Exception
	 */
	LocaleMessageDTO findOne(LocaleMessageDTO pLocaleMessageDTO);

	/**
	 * locale message 전체 조회
	 * @return
	 */
	List<LocaleMessageDTO> findAll();

	/**
	 * locale message data 등록 처리
	 * @param pLocaleMessageDTO
	 */
	void insertData(LocaleMessageDTO pLocaleMessageDTO);
	
}
