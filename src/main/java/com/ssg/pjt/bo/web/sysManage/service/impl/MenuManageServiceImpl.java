package com.ssg.pjt.bo.web.sysManage.service.impl;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.dto.SrchMenuDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.MenuManageMapper;
import com.ssg.pjt.biz.jdbc.oracle.mapper.MenuMapper;
import com.ssg.pjt.bo.web.sysManage.service.MenuManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class MenuManageServiceImpl implements MenuManageService {
    @Autowired
    MenuManageMapper menuManageMapper;


    @Override
    public MenuMasterDTO createMenu(MenuMasterDTO menuMasterDTO) {
        // TODO: 실제 구현 필요
        // 1. 입력 검증
        // 2. 중복 메뉴 코드 체크
        // 3. DB 저장 로직 추가
        if(menuMasterDTO.getUpperMenuCd().equals(menuMasterDTO.getMenuCode())){
            menuMasterDTO.setUpperMenuCd("");
            menuMasterDTO.setMenuCode(menuManageMapper.selectNextMenuUpperCode());
            menuMasterDTO.setMenuDept("1");
            if(menuMasterDTO.getSortSeq()==null){
                menuMasterDTO.setSortSeq(menuManageMapper.selectNextMenuUpperSeq());
            }

        }else{
            menuMasterDTO.setMenuCode(menuManageMapper.selectNextMenuCode(menuMasterDTO.getUpperMenuCd()));
            menuMasterDTO.setUpperMenuUuid(menuManageMapper.selectUpperMenuUuid(menuMasterDTO.getUpperMenuCd()));
            menuMasterDTO.setMenuDept("2");
            if(menuMasterDTO.getSortSeq()==null){
                menuMasterDTO.setSortSeq(menuManageMapper.selectNextMenuSeq(menuMasterDTO.getUpperMenuCd()));
            }
        }
        menuManageMapper.insertMenu(menuMasterDTO);
        return menuMasterDTO;
    }

    @Override
    public MenuMasterDTO updateMenu(MenuMasterDTO menuMasterDTO) {
        // TODO: 실제 구현 필요
        // 1. 입력 검증
        // 2. 존재하는 메뉴인지 확인
        // 3. DB 업데이트 로직 추가
        menuManageMapper.updateMenu(menuMasterDTO);
        return menuMasterDTO;
    }

    @Override
    public void deleteMenu(String menuCd) {
        // TODO: 실제 구현 필요
        // 1. 메뉴 존재 확인
        // 2. 하위 메뉴 존재 여부 확인
        // 3. DB 삭제 로직 추가
        menuManageMapper.deleteMenu(menuCd);
    }

    @Override
    public MenuMasterDTO getMenuByCode(String menuCd) {
        // TODO: 실제 구현 필요
        // 메뉴 코드로 단일 메뉴 조회
        return menuManageMapper.selectMenuByCode(menuCd);
    }

    @Override
    public List<MenuMasterDTO> getMenuTree() {
        // TODO: 실제 계층형 메뉴 트리 구현 필요
        List<MenuMasterDTO> allMenus = menuManageMapper.selectMenuList(new SrchMenuDTO());

        // 간단한 트리 구성 로직 (최상위 메뉴만 반환)
/*        return allMenus.stream()
                .filter(menu -> menu.getMenuDept().equals("1"))
                .collect(Collectors.toList());*/
        return allMenus;
    }

    @Override
    public List<MenuMasterDTO> searchMenu(SrchMenuDTO searchCriteria) {
            return menuManageMapper.selectMenuList(searchCriteria);
    }
}
