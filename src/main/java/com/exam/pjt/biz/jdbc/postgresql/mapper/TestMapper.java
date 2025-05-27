package com.exam.pjt.biz.jdbc.postgresql.mapper;

import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TestMapper {

    /**
    * DB 등록
    * @return
    * @throws Exception
    */
    public void insertTest(Map<String, Object> pMap);

    /**
    * DB 조회 Test
    * @return
    * @throws Exception
    */
    public String getTestCode();

    /**
     * DB 업데이트
     * @return
     * @throws Exception
     */
     public void updateTestUseYn(Map<String, Object> pMap);
}
