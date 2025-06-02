package com.ssg.pjt.bo.menu.dto;

import java.util.List;

import com.ssg.pjt.biz.dto.MenuMasterDTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ResMenuDTO {
    private String resultCode;
    private String resultMsg;
    private List<MenuMasterDTO> resultData;
}
