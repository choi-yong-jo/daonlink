package com.ssg.pjt.core.config.security.jwttoken.service;

import com.ssg.pjt.biz.common.admin.BizAdmin;
import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.admin.mapper.BizAdminMapper;
import com.ssg.pjt.biz.jdbc.oracle.mapper.LoginMapper;
import com.ssg.pjt.core.config.api.constant.ADMIN_ROLE;
import com.ssg.pjt.core.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class GlobalUserDetailsService implements UserDetailsService {

    private final BizAdmin cBizAdmin;

    /**
     *
     * @param username the username identifying the user whose data is required.
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails cUserDetails = null;
        log.info("username:{}",username);
        try {
            cUserDetails = createUserDetails( cBizAdmin.findOneByLoginId( username ) );
        } catch (Exception e) {
            log.error("loadUserByUsername :: {}", e.getLocalizedMessage() );
        }
        return cUserDetails;
    }

    /**
     *
     * @param bizAdminDTO
     * @return
     */
    private UserDetails createUserDetails( BizAdminDTO bizAdminDTO ) {

        log.info("bizAdminDTO.getAdminLoginId() : {}", bizAdminDTO.getAdminLoginId());
        log.info("bizAdminDTO.getAdminPw() : {}", bizAdminDTO.getAdminPw());
        return User.builder().username( bizAdminDTO.getAdminLoginId() ).password( bizAdminDTO.getAdminPw() ).roles(ADMIN_ROLE.ADMIN).build();
    }

}
