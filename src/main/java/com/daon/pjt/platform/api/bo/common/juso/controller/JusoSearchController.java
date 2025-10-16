package com.daon.pjt.platform.api.bo.common.juso.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@RestController
public class JusoSearchController {

	@Value("${juso.domain}")
	private String domain;

	@Value("${juso.confmKey}")
	private String confmKey;

	/**
	 * 우편번호 검색 팝업 호출
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/view/juso/jusoPopup")
    public ModelAndView jusoPopup() throws Exception {
		ModelAndView mav = new ModelAndView("pages/commons/jusoPopup");

		mav.addObject("domain",		domain);			// URL
		mav.addObject("confmKey",	confmKey);			// 검색API 승인키(localhost:8401)
		mav.addObject("resultType",	"4");	// 검색결과 화면 출력유(1 : 도로명, 2 : 도로명+지번, 3 : 도로명+상세건물명, 4 : 도로명+지번+상세건물명)

        return mav;
    }

}