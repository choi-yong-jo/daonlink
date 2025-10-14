package com.daon.pjt.biz.sample;

import java.util.Map;

/**
 * BizSample.java Interface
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
 *   2025-07-14	김윤섭				최초 작성 - Sample 코드
 * </pre>
 */
public interface BizSample {

	public boolean setSample(String s) throws Exception;
	
	public Map<String, Object> getSampleInfo() throws Exception;
	
}
