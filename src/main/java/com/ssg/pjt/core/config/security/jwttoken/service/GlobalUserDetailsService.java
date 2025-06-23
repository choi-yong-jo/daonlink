package com.ssg.pjt.core.config.security.jwttoken.service;

import com.ssg.pjt.biz.jdbc.oracle.mapper.LoginMapper;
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

    @Autowired
    LoginMapper loginMapper;

    /**
     *
     * @param username the username identifying the user whose data is required.
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("sUserId", username);

        return createUserDetails(loginMapper.selectAdminMOne(pMap));
    }

    /**
     *
     * @param pMap
     * @return
     */
    private UserDetails createUserDetails(Map<String, Object> pMap) {
        String userId = StringUtils.nullToBlank(pMap.get("ADMIN_LOGIN_ID"));
        String passwd = StringUtils.nullToBlank(pMap.get("ADMIN_PW"));

        return User.builder().username(userId).password(passwd).roles("USER_ROLE").build();
    }

}
