package com.daon.pjt.biz.common.fee;

import com.daon.pjt.biz.common.fee.dto.BizFeeHisDTO;
import com.daon.pjt.biz.common.fee.dto.BizFeeMstDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeHisDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeMstDTO;

import java.util.List;

public interface BizFee {

    BizFeeMstDTO findOne(String feeUuid);

    List<BizFeeMstDTO> findList(BizSrchFeeMstDTO bizSrchFeeMstDTO);

    Integer count(BizSrchFeeMstDTO bizSrchFeeMstDTO);

    void executeSave(List<BizFeeMstDTO> listBizFeeMstDTO);

    void executeAdd(BizFeeMstDTO bizFeeMstDTO);

    void executeModify(BizFeeMstDTO bizFeeMstDTO);

    void executeRemove(String feeUuid, String modrUuid);

    List<BizFeeHisDTO> findHisList(BizSrchFeeHisDTO bizSrchFeeHisDTO);

    Integer countHis(BizSrchFeeHisDTO bizSrchFeeHisDTO);

    void executeAddHis(BizFeeHisDTO bizFeeHisDTO);
}
