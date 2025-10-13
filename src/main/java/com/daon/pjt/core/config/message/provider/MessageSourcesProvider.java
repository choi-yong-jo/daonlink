package com.daon.pjt.core.config.message.provider;

import com.daon.pjt.biz.common.localemessage.BizLocaleMessage;
import com.daon.pjt.biz.common.localemessage.dto.LocaleMessageDTO;
import com.daon.pjt.core.config.message.utils.LocaleMessageUtils;
import com.daon.pjt.core.utils.StringUtils;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.support.AbstractMessageSource;
import org.springframework.stereotype.Component;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * MessageSourcesProvider.java
 * [공통] 다국어 언어 메시지 설정 관련
 *
 *
 * @author 김윤섭
 * @since 2025-07-16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-16	김윤섭				최초 작성
 * </pre>
 */

@Slf4j
@Component( value = "messageSourceDB" )
@RequiredArgsConstructor
public class MessageSourcesProvider extends AbstractMessageSource {

	private final BizLocaleMessage cBizLocaleMessage;

	private final MessageSource messageSource;
	
	private static final String DEFAULT_LOCALE_CODE = Locale.getDefault().toString();

	// MessageSource 값 memory 저장용
	private final Map<String, MessageFormat> messageMapKor = new HashMap<>();
	private final Map<String, MessageFormat> messageMapEng = new HashMap<>();

	@Override
	protected MessageFormat resolveCode(String code, Locale locale) {
		log.info(" ### MessageSourcesProvider ### code : "+code);
		log.info(" ### MessageSourcesProvider ### locale : "+ locale );
		log.info(" ### MessageSourcesProvider ### locale : "+locale.getLanguage());
		log.info(" ### MessageSourcesProvider ### locale : "+Locale.KOREA.getLanguage());
		log.info(" ### MessageSourcesProvider ### locale : "+Locale.ENGLISH.getLanguage());

		MessageFormat messageFormat = null;
		if( locale.getLanguage().equals( Locale.KOREA.getLanguage()) )
		{
			messageFormat = this.messageMapKor.get( code );
			log.info("### MessageSourcesProvider ### messageMapKor : {}" , messageFormat );
		}
		else if( locale.getLanguage().equals( Locale.ENGLISH.getLanguage()) )
		{
			messageFormat = this.messageMapEng.get( code );
			log.info("### MessageSourcesProvider ### messageMapEng : {}" , messageFormat );
		}

		log.info("### MessageSourcesProvider ### messageFormat : {}" , messageFormat );

		if( StringUtils.isNull( messageFormat ) ) {

			String sMsg = cBizLocaleMessage.getLocaleMessage(code, locale.getLanguage());

			if ( StringUtils.isNotNull(sMsg) ) {
				if( locale.getLanguage().equals( Locale.KOREA.getLanguage()) )
				{
					messageMapKor.put(code, createMessageFormat(sMsg, locale));
					return messageMapKor.get(code);
				}
				else if( locale.getLanguage().equals( Locale.ENGLISH.getLanguage()) )
				{
					messageMapEng.put(code, createMessageFormat(sMsg, locale));
					return messageMapEng.get(code);
				}
			}
			else {
				log.info(" ### MessageSourcesProvider ### message format empty ### ");
				/**
				 * DB message 코드 없을 경우 properties 파일 메시지 코드 조회
				 */
				// String sMessage = messageSource.getMessage(code, null, locale);
				// log.info(" sMessage : {} ", sMessage);
				return createMessageFormat( "" , locale);
			}
		}

		/**
		 * 메모리에 있는 locale 와 요청된 locale 이 다를경우 언어 바꿔서 메시지 변경
		 * PostConstruct 전체 메시지 메모리 저장 진행 - 2025-07-21
		 */
//		if( !messageFormat.getLocale().getLanguage().equals( -ocale.getLanguage() ) )
//		{
//			String sMsg = cBizLocaleMessage.getLocaleMessage( code, locale.getLanguage() );
//			if( StringUtils.isNotNull( sMsg ) ) {
//				messageMap.put(code, createMessageFormat(sMsg, locale));
//				return messageMap.get( code );
//			} else {
//				log.info(" ### MessageSourcesConfig ### message format empty ### ");
//				return createMessageFormat( "no message", locale );
//			}
//		}

        return messageFormat;
    }

	/**
	 * Spring boot 실행시 memory 상수 등록??
	 */
	@PostConstruct
	private void loadMessages() {
		List<LocaleMessageDTO> localeMessageDTOList = cBizLocaleMessage.findAll();
		localeMessageDTOList.forEach(localeMessageDTO -> {
			log.info("### MessageSourcesProvider loadMessages ###  Locale.getDefault() : " + Locale.getDefault());
			log.info("### MessageSourcesProvider loadMessages ###  getMsgCd : " + localeMessageDTO.getMsgCd() );
			log.info("### MessageSourcesProvider loadMessages ###  getMsgKo : " + localeMessageDTO.getMsgKo() );
			log.info("### MessageSourcesProvider loadMessages ###  getMsgEn : " + localeMessageDTO.getMsgEn() );
			String sKorMsg = LocaleMessageUtils.makeLocaleMessage(localeMessageDTO.getMsgCd(), localeMessageDTO.getMsgKo(), localeMessageDTO.getMsgEn(), Locale.KOREA.getLanguage() );
			this.messageMapKor.put( localeMessageDTO.getMsgCd(), createMessageFormat( sKorMsg, Locale.KOREA ) );
			String sEngMsg = LocaleMessageUtils.makeLocaleMessage(localeMessageDTO.getMsgCd(), localeMessageDTO.getMsgKo(), localeMessageDTO.getMsgEn(), Locale.ENGLISH.getLanguage() );
			this.messageMapEng.put( localeMessageDTO.getMsgCd(), createMessageFormat( sEngMsg, Locale.ENGLISH ) );
		});
	}

}
