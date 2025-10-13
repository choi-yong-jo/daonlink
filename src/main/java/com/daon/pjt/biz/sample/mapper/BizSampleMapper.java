package com.daon.pjt.biz.sample.mapper;


import org.apache.ibatis.annotations.Mapper;
/**
 * BizSampleMapper.java Class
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
@Mapper
public interface BizSampleMapper {
	
	String selectSampleInfo() throws Exception;

}
