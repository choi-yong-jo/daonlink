package com.daon.pjt.core.utils;

import com.daon.pjt.core.config.ApplicationContextProvider;
import org.springframework.context.ApplicationContext;

/**
 * BeanUtils.java
 * Bean 정보 가져오는 Utils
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
public class BeanUtils {

    /**
     * Bean 정보 가져오기
     * @param beanName
     * @return
     */
    public static Object getBean(String beanName) {
        ApplicationContext applicationContext = ApplicationContextProvider.getApplicationContext();
        return applicationContext.getBean( beanName );
    }

}
