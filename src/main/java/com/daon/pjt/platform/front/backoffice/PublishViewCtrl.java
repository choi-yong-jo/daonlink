package com.daon.pjt.platform.front.backoffice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * PublishViewCtrl.java
 * 퍼블리셔 작업용 화면 연결 Controller
 *
 * @author 김윤섭
 * @since 2025-08-04
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-04	김윤섭				최초 작성
 * </pre>
 */
@Slf4j
@Controller
public class PublishViewCtrl {

    /**
     * 화면 URL cjfl
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/publish/index" )
    public String viewPage() throws Exception {
        return "/publish/index";
    }

    /**
     * 화면 URL cjfl
     * @param pages : PathVariable
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/publish/{pages}" )
    public String viewPage(@PathVariable("pages") String pages) throws Exception {
        return "publish/"+pages;
    }

    /**
     * 화면 URL cjfl
     * @param folder : PathVariable
     * @param pages : PathVariable
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/publish/{folder}/{pages}" )
    public String viewPage(@PathVariable("folder") String folder, @PathVariable("pages") String pages) throws Exception {
        return "publish/"+folder+"/"+pages;
    }

    /**
     * 화면 URL cjfl
     * @param folder : PathVariable
     * @param middle : PathVariable
     * @param pages : PathVariable
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/publish/{folder}/{middle}/{pages}" )
    public String viewPage(@PathVariable("folder") String folder, @PathVariable("middle") String middle, @PathVariable("pages") String pages) throws Exception {
        return "publish/"+folder+"/"+middle+"/"+pages;
    }

}