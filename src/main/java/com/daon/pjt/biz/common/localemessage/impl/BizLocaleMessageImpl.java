package com.daon.pjt.biz.common.localemessage.impl;

import com.daon.pjt.biz.common.localemessage.BizLocaleMessage;
import com.daon.pjt.biz.common.localemessage.dto.LocaleMessageDTO;
import com.daon.pjt.biz.common.localemessage.mapper.BizLocaleMessageMapper;
import com.daon.pjt.core.config.message.utils.LocaleMessageUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 * BizLocaleMessageImpl.java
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
@Slf4j
@Service
@RequiredArgsConstructor
public class BizLocaleMessageImpl implements BizLocaleMessage {
	
	private final BizLocaleMessageMapper cBizLocaleMessageMapper;

	/**
	 * 다국어 언어 메시지 조회
	 * @param msgCd : 메시지 코드 값
	 * @param locale : 지역
	 * - ko : 한국, en : 영어
	 */
	@Override
	public String getLocaleMessage(String msgCd, String locale) {
		
		LocaleMessageDTO cLocaleMessageDTO = LocaleMessageDTO.builder()
				.msgCd(msgCd)
				.build();
		// locale message 값 조회
		LocaleMessageDTO rsLocaleMessageDTO = this.findOne( msgCd );
		if( rsLocaleMessageDTO == null ) {
			return "";
		}
		
		return LocaleMessageUtils.makeLocaleMessage(msgCd, rsLocaleMessageDTO.getMsgKo(), rsLocaleMessageDTO.getMsgEn(), locale );
	}

	/**
	 * 다국어 언어 메시지 단건 조회
	 * @param code  : 메시지 코드 값
	 * @return
	 */
	@Override
	public LocaleMessageDTO findOne( String code ) {
		LocaleMessageDTO cLocaleMessageDTO = LocaleMessageDTO.builder()
				.msgCd( code )
				.build();

		return cBizLocaleMessageMapper.findOne( cLocaleMessageDTO );
	}

	/**
	 * 다국어 언어 메시지 전체 조회
	 * @return
	 */
	@Override
	public List<LocaleMessageDTO> findAll() {
		return cBizLocaleMessageMapper.findAll();
	}
}
