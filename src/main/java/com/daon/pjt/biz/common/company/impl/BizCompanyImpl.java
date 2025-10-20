package com.daon.pjt.biz.common.company.impl;

import com.daon.pjt.biz.common.company.BizCompany;
import com.daon.pjt.biz.common.company.dto.BizCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import com.daon.pjt.biz.common.company.mapper.BizCompanyHisMapper;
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
    private final BizCompanyHisMapper bizCompanyHisMapper;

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
        return bizCompanyMstMapper.selectOne(bizSrchCompanyMstDTO);
    }

    /**
     *
     * @param bizSrchCompanyMstDTO
     * @return
     */
    @Override
    public List<BizCompanyMstDTO> findList(BizSrchCompanyMstDTO bizSrchCompanyMstDTO) {
        return bizCompanyMstMapper.selectList(bizSrchCompanyMstDTO);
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
            //등록
            this.executeAdd(bizCompanyMstDTO);

            BizCompanyHisDTO bizCompanyHisDTO = BizCompanyHisDTO.builder()
                    .companyUuid(bizCompanyMstDTO.getCompanyUuid())
                    .changeTypCd("C")
                    .build();
            this.executeAddHis(bizCompanyHisDTO);
        } else {
            if (this.findOne(bizCompanyMstDTO.getCompanyUuid()) != null) {
                //수정
                this.executeModify(bizCompanyMstDTO);

                BizCompanyHisDTO bizCompanyHisDTO = BizCompanyHisDTO.builder()
                        .companyUuid(bizCompanyMstDTO.getCompanyUuid())
                        .changeTypCd("U")
                        .build();
                this.executeAddHis(bizCompanyHisDTO);
            } else {
                throw new RuntimeException("[ERROR] 존재하지 않는 UUID");
            }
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

    @Override
    public List<BizCompanyHisDTO> findHisList(BizSrchCompanyHisDTO bizSrchCompanyHisDTO) {
        return bizCompanyHisMapper.selectList(bizSrchCompanyHisDTO);
    }

    @Override
    public Integer countHis(BizSrchCompanyHisDTO bizSrchCompanyHisDTO) {
        return bizCompanyHisMapper.count(bizSrchCompanyHisDTO);
    }

    @Override
    public void executeAddHis(BizCompanyHisDTO bizCompanyHisDTO) {
        bizCompanyHisMapper.insert(bizCompanyHisDTO);
    }

}
