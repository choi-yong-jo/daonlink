package com.ssg.pjt.biz.jdbc.oracle.mapper;

import java.util.Map;

public interface LoginMapper {

    /**
     * 로그인 사용자 조회
     * @param params
     * @return
     */
    Map<String, Object> selectAdminMOne(Map<String, Object> params);

    /**
     * 로그인 로그를 데이터베이스에 삽입합니다.
     *
     * @param params 사용자 정보와 타임스탬프 등의 로그인 로그 데이터를 담고 있는 맵
     * @return 삽입 작업으로 영향을 받은 행의 수
     */
    int insertLoginLog(Map<String, Object> params);

}
