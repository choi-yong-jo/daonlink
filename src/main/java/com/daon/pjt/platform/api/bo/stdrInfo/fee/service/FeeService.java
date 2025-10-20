package com.daon.pjt.platform.api.bo.stdrInfo.fee.service;

import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeHistoryDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqSaveFeeDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeSaveDTO;

public interface FeeService {

    ResFeeListDTO getFeeManageList(ReqFeeListDTO reqFeeListDTO) throws Exception;

    ResFeeSaveDTO saveFeeMng(String adminUuid, ReqSaveFeeDTO reqSaveFeeDTO) throws Exception;

    ResFeeDetailDTO getFeeDetail(ReqFeeDetailDTO reqFeeDetailDTO) throws Exception;

    ResFeeHistoryListDTO getFeeHistoryList(ReqFeeHistoryDTO reqFeeHistoryDTO);
}
