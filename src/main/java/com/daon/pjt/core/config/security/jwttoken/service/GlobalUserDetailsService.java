package com.daon.pjt.core.config.security.jwttoken.service;

import com.daon.pjt.biz.common.admin.BizAdmin;
import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.core.constant.ADMIN_ROLE;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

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
