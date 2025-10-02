package com.daon.pjt.biz.sample.mapper;


import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BizSampleMapper {
	
	public String selectSampleInfo() throws Exception;

}
