package com.exam.pjt.biz.jdbc.oracle.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OracleTestMapper {

    public String test() throws Exception;

}
