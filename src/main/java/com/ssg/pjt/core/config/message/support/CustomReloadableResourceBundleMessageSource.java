package com.ssg.pjt.core.config.message.support;

import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.message.utils.LocaleMessageUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.text.MessageFormat;
import java.util.Locale;

/**
 * CustomReloadableResourceBundleMessageSource.java
 * [공통] 다국어 언어 메시지 설정 관련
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
 *   2025-07-22	김윤섭				최초 작성
 * </pre>
 */
@Slf4j
public class CustomReloadableResourceBundleMessageSource extends ReloadableResourceBundleMessageSource {

    /**
     * resolveCode
     * @param code the code of the message to resolve
     * @param locale the locale to resolve the code for
     * (subclasses are encouraged to support internationalization)
     * @return
     */
    @Override
    protected MessageFormat resolveCode(String code, Locale locale) {
        log.info("Resolving code {} for locale {}", code, locale);
        return super.resolveCode(code, locale);
    }

    /**
     * resolveCodeWithoutArguments
     * messge properties 에 message code 없을 경우 호출 되는 함수
     * DB에 등록된 E9998 ("메시지 코드 없음") 문구 호출
     * @param code the code of the message to resolve
     * @param locale the locale to resolve the code for
     * (subclasses are encouraged to support internationalization)
     * @return
     */
    @Override
    protected String resolveCodeWithoutArguments(String code, Locale locale) {
        log.info("Resolving code without arguments code {} for locale {}", code, locale);
//        return LocaleMessageUtils.getLocaleMessage(ResultCode.E9998, null, locale);
        return super.resolveCodeWithoutArguments(code, locale);
    }
}
