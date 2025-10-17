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

    private final BizCompanyMstMapper bizCompanyMstMapper;

    /**
     *
     * @param companyUuid : 업체고유id
     * @return
     */
    @Override
    public BizCompanyMstDTO findOne(String companyUuid) {
        BizSrchCompanyMstDTO bizSrchCompanyMstDTO = BizSrchCompanyMstDTO.builder()
                .companyUuid(companyUuid)
                .build();
        return bizCompanyMstMapper.select(bizSrchCompanyMstDTO).get(0);
    }

    /**
     *
     * @param bizSrchCompanyMstDTO
     * @return
     */
    @Override
    public List<BizCompanyMstDTO> findList(BizSrchCompanyMstDTO bizSrchCompanyMstDTO) {
        return bizCompanyMstMapper.select(bizSrchCompanyMstDTO);
    }

    /**
     *
     * @param bizSrchCompanyMstDTO
     * @return
     */
    @Override
    public Integer count(BizSrchCompanyMstDTO bizSrchCompanyMstDTO) {
        return bizCompanyMstMapper.count(bizSrchCompanyMstDTO);
    }

    /**
     *
     * @param bizCompanyMstDTO
     */
    @Override
    public void executeSave(BizCompanyMstDTO bizCompanyMstDTO) {
        if (StringUtils.isNull(bizCompanyMstDTO.getCompanyUuid())) {
            this.executeAdd(bizCompanyMstDTO);
        } else {
            this.executeModify(bizCompanyMstDTO);
        }
    }

    /**
     *
     * @param bizCompanyMstDTO
     */
    @Override
    public void executeAdd(BizCompanyMstDTO bizCompanyMstDTO) {
        bizCompanyMstMapper.insert(bizCompanyMstDTO);
    }

    /**
     *
     * @param bizCompanyMstDTO
     */
    @Override
    public void executeModify(BizCompanyMstDTO bizCompanyMstDTO) {
        bizCompanyMstMapper.update(bizCompanyMstDTO);
    }

    /**
     *
     * @param companyUuid
     */
    @Override
    public void executeRemove(String companyUuid) {
        BizCompanyMstDTO removeDTO = BizCompanyMstDTO.builder()
                .companyUuid(companyUuid)
                .delYn("Y")
                .build();

        bizCompanyMstMapper.update(removeDTO);
    }

}
