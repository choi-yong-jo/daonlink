package com.daon.pjt.biz.common.company.impl;

import com.daon.pjt.biz.common.company.BizCompany;
import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import com.daon.pjt.biz.common.company.mapper.BizCompanyMstMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizCompanyImpl implements BizCompany {

    private final BizCompanyMstMapper cBizCompanyMstMapper;

    /**
     *
     * @param pCompanyUuid : 업체고유id
     * @return
     * @throws Exception
     */
    @Override
    public BizCompanyMstDTO findOne(String pCompanyUuid) throws Exception {
        BizSrchCompanyMstDTO cBizSrchCompanyMstDTO = BizSrchCompanyMstDTO.builder()
                .srchCompanyCd(pCompanyUuid)
                .build();
        return cBizCompanyMstMapper.select(cBizSrchCompanyMstDTO).get(0);
    }

    /**
     *
     * @param pBizSrchCompanyMstDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCompanyMstDTO> findList(BizSrchCompanyMstDTO pBizSrchCompanyMstDTO) throws Exception {
        return cBizCompanyMstMapper.select(pBizSrchCompanyMstDTO);
    }

    /**
     *
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCompanyMstDTO> findAllList() throws Exception {
        return cBizCompanyMstMapper.selectAll();
    }

    @Override
    public void executeSave(BizCompanyMstDTO dto) throws Exception {
        
    }

    @Override
    public void executeAdd(BizCompanyMstDTO dto) throws Exception {

    }

    @Override
    public void executeModify(BizCompanyMstDTO dto) throws Exception {

    }

    @Override
    public void executeRemove(BizCompanyMstDTO dto) throws Exception {

    }
}
