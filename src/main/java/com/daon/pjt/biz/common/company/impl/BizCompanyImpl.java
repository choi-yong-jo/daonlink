package com.daon.pjt.biz.common.company.impl;

import com.daon.pjt.biz.common.company.BizCompany;
import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import com.daon.pjt.biz.common.company.mapper.BizCompanyMstMapper;
import com.daon.pjt.core.utils.StringUtils;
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
     */
    @Override
    public BizCompanyMstDTO findOne(String pCompanyUuid) {
        BizSrchCompanyMstDTO cBizSrchCompanyMstDTO = BizSrchCompanyMstDTO.builder()
                .srchCompanyCd(pCompanyUuid)
                .build();
        return cBizCompanyMstMapper.select(cBizSrchCompanyMstDTO).get(0);
    }

    /**
     *
     * @param pBizSrchCompanyMstDTO
     * @return
     */
    @Override
    public List<BizCompanyMstDTO> findList(BizSrchCompanyMstDTO pBizSrchCompanyMstDTO) {
        return cBizCompanyMstMapper.select(pBizSrchCompanyMstDTO);
    }

    /**
     *
     * @return
     */
    @Override
    public List<BizCompanyMstDTO> findAllList() {
        return cBizCompanyMstMapper.selectAll();
    }

    /**
     *
     * @param pBizCompanyMstDTO
     */
    @Override
    public void executeSave(BizCompanyMstDTO pBizCompanyMstDTO) {
        if (StringUtils.isNull(pBizCompanyMstDTO.getCompanyUuid())) {
            this.executeAdd(pBizCompanyMstDTO);
        } else {
            this.executeModify(pBizCompanyMstDTO);
        }
    }

    /**
     *
     * @param pBizCompanyMstDTO
     */
    @Override
    public void executeAdd(BizCompanyMstDTO pBizCompanyMstDTO) {
        cBizCompanyMstMapper.insert(pBizCompanyMstDTO);
    }

    /**
     *
     * @param pBizCompanyMstDTO
     */
    @Override
    public void executeModify(BizCompanyMstDTO pBizCompanyMstDTO) {
        cBizCompanyMstMapper.update(pBizCompanyMstDTO);
    }

    /**
     *
     * @param pBizCompanyMstDTO
     */
    @Override
    public void executeRemove(BizCompanyMstDTO pBizCompanyMstDTO) {
        cBizCompanyMstMapper.delete(pBizCompanyMstDTO);
    }
}
