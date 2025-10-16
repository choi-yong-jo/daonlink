package com.daon.pjt.core.extend;

import java.util.List;

public interface BizBaseService<T, S> {

    T findOne(String uuid) throws Exception;

    List<T> findList(S dto) throws Exception;

    List<T> findAllList() throws Exception;

    void executeSave(T dto) throws Exception;

    void executeAdd(T dto) throws Exception;

    void executeModify(T dto) throws Exception;

    void executeRemove(T dto) throws Exception;
}
