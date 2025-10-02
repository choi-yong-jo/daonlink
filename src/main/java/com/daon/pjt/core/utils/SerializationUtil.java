package com.daon.pjt.core.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

/**
 * packageName    : com.ssg.pjt.core.utils
 * fileName       : SerializationUtil
 * author         : Daonlink
 * date           : 2025-06-04 오후 12:48
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025-06-04        Daonlink       최초 생성
 */
public class SerializationUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Converts any object to a Map<String, Object>
     *
     * @param object The object to be serialized
     * @param <T>    The type of the object
     * @return A map representation of the object
     */
    public static <T> Map<String, Object> serializeToMap(T object) {
        try {
            return objectMapper.convertValue(object, Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize the object to a map", e);
        }
    }


}
