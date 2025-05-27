package com.exam.pjt.core.config.security.jwttoken.provider;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.stream.Collectors;

import com.exam.pjt.core.api.constant.ResultCode;
import com.exam.pjt.core.exception.AuthenticationException;
import com.exam.pjt.core.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.exam.pjt.core.config.security.constant.SecurityConst;
import com.exam.pjt.core.utils.StringUtils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtTokenProvider {

    private static byte[] jwtTokenKey;

    @Value("${jwt.tokenKey}")
    public void setJwtTokenKey( String sJwtTokenKey )
    {
        jwtTokenKey = sJwtTokenKey.getBytes();
    }

    /**
     * RefreshToken 생성
     */
    public String createRefreshToken()
    {
        return Jwts.builder()
                .setExpiration( new Date( new Date().getTime() + 86400000 ))
                .signWith(SignatureAlgorithm.HS256, jwtTokenKey)
                .compact();
    }

    /**
     * AccessToken 생성
     */
    public String createAccessToken( Authentication cAuthentication )
    {
        String authorities = cAuthentication.getAuthorities().stream()
                .map( GrantedAuthority::getAuthority )
                .collect( Collectors.joining(",") );

        return Jwts.builder()
                .setSubject(cAuthentication.getName())
                .claim("auth", authorities)
                .setExpiration( new Date( new Date().getTime() + ( 60*30 ) ) )
                .signWith(SignatureAlgorithm.HS256, jwtTokenKey)
                .compact();
    }

 // Jwt 토큰을 복호화하여 토큰에 들어있는 정보를 꺼내는 메서드
    public Authentication getAuthentication(String accessToken) {
        // Jwt 토큰 복호화
        Claims claims = parseClaims(accessToken);

        if (claims.get("auth") == null) {
            log.error("권한 정보가 없는 토큰입니다.");
            throw new AuthenticationException( ResultCode.E9005, ResultCode.E9005_MSG );
        }

        // 클레임에서 권한 정보 가져오기
        Collection<? extends GrantedAuthority> authorities = Arrays.stream(claims.get("auth").toString().split(","))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());

        // UserDetails 객체를 만들어서 Authentication return
        // UserDetails: interface, User: UserDetails를 구현한 class
        UserDetails principal = new User(claims.getSubject(), "", authorities);
        return new UsernamePasswordAuthenticationToken(principal, "", authorities);
    }

    // 토큰 정보를 검증하는 메서드
    public boolean validateToken(String pToken) {
        if( StringUtils.isNotNull( pToken ) )
        {
            Jwts.parser().setSigningKey( jwtTokenKey ).parseClaimsJws( pToken );
            return true;
        }
        return false;
    }

    // accessToken
    private Claims parseClaims(String pToken) {
        try {
            return Jwts.parser().setSigningKey( jwtTokenKey ).parseClaimsJws( pToken ).getBody();
        } catch (ExpiredJwtException e) {
            return e.getClaims();
        }
    }

    /**
     * HttpServletRequest Jwt 권한 token 수집
     * @param request
     * @return
     */
    public static String reserveToken( HttpServletRequest request )
    {
        String bearerToken = request.getHeader( SecurityConst.AUTHORIZATION );
        if( StringUtils.isNotNull( bearerToken ) && bearerToken.startsWith( SecurityConst.AUTH_HEADER_PREFIX  ) )
        {
            return bearerToken.substring( 7 );
        }

        return "";
    }

}
