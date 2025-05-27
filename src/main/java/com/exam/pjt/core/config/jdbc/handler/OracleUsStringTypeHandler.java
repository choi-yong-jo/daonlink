package com.exam.pjt.core.config.jdbc.handler;

import java.io.UnsupportedEncodingException;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedJdbcTypes;
import org.apache.ibatis.type.MappedTypes;

import lombok.extern.slf4j.Slf4j;

/**
 * MyBatis Oracle String Type Handler
 * oracle-mybatis-config.xml 에서 설정 해야함
 */
@Slf4j
@MappedTypes(String.class)
@MappedJdbcTypes(JdbcType.VARCHAR)
public class OracleUsStringTypeHandler extends BaseTypeHandler<String> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, String parameter, JdbcType jdbcType)
            throws SQLException {
        ps.setString(i, encodeUS7ASCII(parameter));
    }

    @Override
    public String getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return (null == decodeUS7ASCII(rs.getString(columnName))
                || decodeUS7ASCII(rs.getString(columnName)).length() == 0) ? null
                        : decodeUS7ASCII(rs.getString(columnName));
    }

    @Override
    public String getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return decodeUS7ASCII(rs.getString(columnIndex));
    }

    @Override
    public String getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return decodeUS7ASCII(cs.getString(columnIndex));
    }

    public String decodeUS7ASCII(String value) {
        if (value == null) {
            return "";
        }
        String str = "";
        try {
            str = new String(value.getBytes("8859_1"), "EUC-KR");
        } catch (UnsupportedEncodingException e) {
            log.error(e.getMessage(), e);
        }
        return str;
    }

    public String encodeUS7ASCII(String value) {
        if (value == null) {
            return "";
        }
        String str = "";
        try {
            str = new String(value.getBytes("EUC-KR"), "8859_1");
        } catch (UnsupportedEncodingException e) {
            log.error(e.getMessage(), e);
        }
        return str;
    }

}