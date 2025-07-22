package com.ssg.pjt.core.config.message.support;


import com.ssg.pjt.core.config.message.utils.LocaleMessageUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.text.MessageFormat;
import java.util.Locale;

@Slf4j
public class DatabaseReloadableResourceBundleMessageSource extends ReloadableResourceBundleMessageSource {

    @Override
    protected MessageFormat resolveCode(String code, Locale locale) {

        String sMsg = LocaleMessageUtils.getLocaleMessage(code, null, Locale.getDefault());

        return new MessageFormat(sMsg);

    }

}
