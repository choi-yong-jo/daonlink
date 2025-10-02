package com.daon.pjt.biz.common.localemessage;


import com.daon.pjt.biz.common.localemessage.dto.LocaleMessageDTO;

import java.util.List;

/**
 * BizLocaleMessage.java Interface
 * [공통] 다국어 언어 메시지 설정 관련 Interface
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
public interface BizLocaleMessage {
	
	/**
	 * 다국어 메시지 조회
	 * @param msgCd
	 * @param locale
	 */
	String getLocaleMessage(String msgCd, String locale);

	/**
	 * 다국어 메시지 단건 조회
	 * @param code
	 * @return LocaleMessageDTO
	 */
	LocaleMessageDTO findOne(String code );

	/**
	 * 다국어 메시지 전체 조회
	 * @return
	 */
	List<LocaleMessageDTO> findAll();

}
