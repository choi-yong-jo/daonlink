package com.daon.pjt.core.extend;

import java.util.List;

public interface BizBaseService<T, S> {

    T findOne(String uuid);

    List<T> findList(S dto);

    void executeAdd(T dto);

    void executeModify(T dto);

    void executeRemove(T dto);
}
