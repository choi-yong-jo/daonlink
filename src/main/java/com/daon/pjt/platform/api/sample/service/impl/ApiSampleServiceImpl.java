package com.daon.pjt.platform.api.sample.service.impl;

import com.daon.pjt.biz.sample.BizSample;
import com.daon.pjt.platform.api.sample.dto.ResSampleDTO;
import com.daon.pjt.platform.api.sample.service.ApiSampleService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApiSampleServiceImpl implements ApiSampleService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApiSampleServiceImpl.class);
	
	private final BizSample cBizSample;
	
	@Override
	public ResSampleDTO getSampleInfo() throws Exception {
		
		cBizSample.getSampleInfo();

		return ResSampleDTO.builder()
				.sampleId("2222")
				.build();
	}

	
	
	
}
