package com.exam.pjt.core.config.jdbc.handler;

import java.io.UnsupportedEncodingException;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedJdbcTypes;
import org.apache.ibatis.type.MappedTypes;
import org.apache.ibatis.type.ObjectTypeHandler;

import lombok.extern.slf4j.Slf4j;

/**
 * MyBatis Oracle Object Type Handler
 * oracle-mybatis-config.xml 에서 설정 해야함
 */
@Slf4j
@MappedTypes(Object.class)
@MappedJdbcTypes(JdbcType.VARCHAR)
public class OracleUsObjectTypeHandler extends ObjectTypeHandler {
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Object parameter, JdbcType jdbcType)
            throws SQLException {
        if (parameter instanceof String) {
            ps.setObject(i, encodeUS7ASCII((String) parameter));
        } else {
            ps.setObject(i, parameter);
        }

    }

    @Override
    public Object getNullableResult(ResultSet rs, String columnName) throws SQLException {
        Object obj = rs.getObject(columnName);

        if (obj instanceof String) {
            return (null == decodeUS7ASCII((String) obj) || decodeUS7ASCII((String) obj).length() == 0) ? null
                    : decodeUS7ASCII((String) obj);
        } else {
            return obj;
        }
    }

    @Override
    public Object getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        Object obj = rs.getObject(columnIndex);

        if (obj instanceof String) {
            return decodeUS7ASCII((String) obj);
        } else {
            return obj;
        }
    }

    @Override
    public Object getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        Object obj = cs.getObject(columnIndex);

        if (obj instanceof String) {
            return decodeUS7ASCII((String) obj);
        } else {
            return obj;
        }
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