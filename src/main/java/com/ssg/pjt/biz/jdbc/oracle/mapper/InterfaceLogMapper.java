package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.api.dto.InterfaceLogDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface InterfaceLogMapper {

    /**
     * 로그
     * @param param
     * @return
     */
    void insertInterfaceLog(InterfaceLogDTO param);

}
