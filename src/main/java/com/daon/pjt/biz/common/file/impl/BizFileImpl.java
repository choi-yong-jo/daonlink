package com.daon.pjt.biz.common.file.impl;

import com.daon.pjt.biz.common.file.BizFile;
import com.daon.pjt.biz.common.file.dto.BizFileDTO;
import com.daon.pjt.biz.common.file.dto.BizMultipartFileDTO;
import com.daon.pjt.biz.common.file.dto.BizSrchFileDTO;
import com.daon.pjt.biz.common.file.mapper.BizFileMapper;
import com.daon.pjt.core.utils.StringUtils;
import com.daon.pjt.core.utils.file.FileUtils;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizFileImpl implements BizFile {

    private final BizFileMapper bizFileMapper;

    /**
     * 첨부파일 추가
     * @param bizMultipartFileDTO
     * @return
     */
    @Override
    public String executeSave(BizMultipartFileDTO bizMultipartFileDTO) {
        String atchmflCnncUuid = StringUtils.nullToBlank(bizMultipartFileDTO.getAtchmflCnncUuid());

        // 첨부파일 연결 고유ID가 없으면 새로 생성한다.
        if(atchmflCnncUuid.isEmpty()) {
            atchmflCnncUuid = bizFileMapper.getAtchmflCnncUuid();
        }

        for(MultipartFile file : bizMultipartFileDTO.getFiles()) {
            try {
                BizFileDTO bizFileDTO = FileUtils.upload(file);
                bizFileDTO.setAtchmflCnncUuid(atchmflCnncUuid);
                bizFileDTO.setCrtrUuid(bizMultipartFileDTO.getCrtrUuid());
                bizFileDTO.setModrUuid(bizMultipartFileDTO.getModrUuid());

                bizFileMapper.insert(bizFileDTO);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        // 첨부파일연결고유ID를 입력한다.
        bizMultipartFileDTO.setAtchmflCnncUuid(atchmflCnncUuid);

        return bizMultipartFileDTO.getAtchmflCnncUuid();
    }

    /**
     * 게시글 다건 조회
     *
     * @param bizSrchFileDTO
     * @return
     */
    @Override
    public List<BizFileDTO> findList(BizSrchFileDTO bizSrchFileDTO) {
        return bizFileMapper.selectList(bizSrchFileDTO);
    }

    /**
     * 첨부파일 삭제
     * @param bizSrchFileDTO
     * @param modrUuid
     */
    @Override
    public void executeRemove(BizSrchFileDTO bizSrchFileDTO, String modrUuid) {
        List<BizFileDTO> fileList = findList(bizSrchFileDTO);

        for(BizFileDTO fileDTO : fileList) {
            try {
                FileUtils.delete(fileDTO.getFilePathUrl()); // 첨부파일 물리 삭제
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        BizFileDTO bizFileDTO = BizFileDTO.builder()
                .atchmflCnncUuid(bizSrchFileDTO.getAtchmflCnncUuid())
                .fileUuid(bizSrchFileDTO.getFileUuid())
                .modrUuid(modrUuid)
                .build();

        bizFileMapper.deleteFile(bizFileDTO);
    }

    /**
     * 첨부파일 다운로드
     * @param response
     * @param bizSrchFileDTO
     */
    @Override
    public void fileDownload(HttpServletResponse response, BizSrchFileDTO bizSrchFileDTO) {
        List<BizFileDTO> fileList = findList(bizSrchFileDTO);

        for(BizFileDTO fileDTO : fileList) {
            try {
                FileUtils.download(response, fileDTO.getFilePathUrl(), fileDTO.getViewFileNm());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * 첨부파일 미리보기
     * @param response
     * @param bizSrchFileDTO
     */
    @Override
    public void filePrevew(HttpServletResponse response, BizSrchFileDTO bizSrchFileDTO) {
        List<BizFileDTO> fileList = findList(bizSrchFileDTO);

        for(BizFileDTO fileDTO : fileList) {
            try {
                FileUtils.filePrevew(response, fileDTO.getFilePathUrl(), fileDTO.getViewFileNm());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
