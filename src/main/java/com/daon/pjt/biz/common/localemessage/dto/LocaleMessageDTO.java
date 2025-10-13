package com.daon.pjt.biz.common.localemessage.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * LocaleMessageDTO.java 
 * [공통] 다국어 언어 메시지 설정 관련 DTO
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

@Setter
@Getter
@Builder
public class LocaleMessageDTO {
	
	private String localeMsgMstUuid; /* 지역메시지마스터고유ID */
	private String msgCd; /* 메시지코드 */
	private String msgKo; /* 메시지한국어 */
	private String msgEn; /* 메시지영어 */
	
}
