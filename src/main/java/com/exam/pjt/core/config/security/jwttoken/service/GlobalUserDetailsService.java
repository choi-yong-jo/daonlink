package com.exam.pjt.core.config.security.jwttoken.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.exam.pjt.core.utils.StringUtils;
import com.exam.pjt.core.utils.logs.LogUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class GlobalUserDetailsService implements UserDetailsService {

    private final PasswordEncoder cPasswordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String sOperation = LogUtils.getOperation(GlobalUserDetailsService.class,"loadUserByUsername");
        log.info( sOperation + " >>> ["+username+"]" );

        Map<String, Object> pMap = new HashMap<String, Object>();
        pMap.put("loginId", username);

        return null;
//        return createUserDetails( cMemberMapper.selectMemberInfo(pMap) );
    }

    private UserDetails createUserDetails( Map<String, Object> pMap )
    {
        String userId = StringUtils.nullToBlank(pMap.get("login_id"));
        String passwd = StringUtils.nullToBlank(pMap.get("passwd"));
        log.info( cPasswordEncoder.encode( passwd ) );

        UserDetails d = User.builder()
        .username( userId )
        .password( cPasswordEncoder.encode( passwd ) )
        .roles( "USER_ROLE" )
        .build();

        log.info( d.toString() );

        return User.builder()
                .username( userId )
                .password( cPasswordEncoder.encode( passwd ) )
                .roles( "USER_ROLE" )
                .build();
    }

}
