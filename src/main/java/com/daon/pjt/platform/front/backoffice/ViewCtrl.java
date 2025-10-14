package com.daon.pjt.platform.front.backoffice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
/**
 * ViewCtrl.java
 * 화면 연결 Controller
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
public class ViewCtrl {


    /**
     * "/index" 엔드포인트 요청을 처리하고 로그인 페이지를 렌더링합니다.
     * 로그인 페이지에 공지사항 목록을 전달하여 표시하도록 처리합니다.
     *
     * @return "login"이라는 뷰 이름과 공지사항 목록을 포함하는 {@code ModelAndView} 객체를 반환합니다.
     * @throws Exception 공지사항 목록을 가져오는 중 에러가 발생한 경우 발생합니다.
     */
    @RequestMapping( value = "/index" )
    public String index() throws Exception {
        return "login";
    }

    /**
     * 화면 URL cjfl
     * @param pages : PathVariable
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/{pages}" )
    public String viewPage(@PathVariable("pages") String pages) throws Exception {
        return "pages/"+pages;
    }

    /**
     * 화면 URL cjfl
     * @param folder : PathVariable
     * @param pages : PathVariable
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/{folder}/{pages}" )
    public String viewPage(@PathVariable("folder") String folder, @PathVariable("pages") String pages) throws Exception {
        return "pages/"+folder+"/"+pages;
    }

    /**
     * 화면 URL cjfl
     * @param folder : PathVariable
     * @param middle : PathVariable
     * @param pages : PathVariable
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/{folder}/{middle}/{pages}" )
    public String viewPage(@PathVariable("folder") String folder, @PathVariable("middle") String middle, @PathVariable("pages") String pages) throws Exception {
        return "pages/"+folder+"/"+middle+"/"+pages;
    }

}