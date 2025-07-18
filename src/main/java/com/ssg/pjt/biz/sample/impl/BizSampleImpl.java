package com.ssg.pjt.biz.sample.impl;

import com.ssg.pjt.biz.sample.BizSample;
import com.ssg.pjt.biz.sample.mapper.BizSampleMapper;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * BizSampleImpl.java Class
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
@Slf4j
@Service
@RequiredArgsConstructor
public class BizSampleImpl implements BizSample {

	private final BizSampleMapper cBizSampleMapper;
	
	/**
	 * Sample 단건 조회
	 * @return Sample 단건 조회 결과
	 */
	@Override
	public Map<String, Object> getSampleInfo() throws Exception {
		
		String s = cBizSampleMapper.selectSampleInfo();
		log.info( "=============================" + s );
		
		if ( s != null)
			throw new ValidationCheckException(ResultCode.E9001, ResultCode.E9001);
		
		Map<String, Object> rsMap = new HashMap<>();
		rsMap.put("Key", s);
		return rsMap;
	}


	@Override
	public boolean setSample( String s ) throws Exception {
		
		if ( s == null)
			throw new ValidationCheckException(ResultCode.E9001, ResultCode.E9001);

		return false;
	}
	
	

	
	
}
