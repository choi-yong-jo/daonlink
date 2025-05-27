package com.exam.pjt.core.utils;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import com.exam.pjt.core.utils.constant.ExpireTime;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.exam.pjt.core.config.security.constant.SecurityConst;
import com.exam.pjt.core.exception.BizServiceException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

/**
 *	Spring jwt token 생성 UTILS
 *
 */
@Slf4j
@Component
public final class JwtUtils {

    private static String jwtTokenKey;

    @Value("${jwt.tokenKey}")
    public void setJwtTokenKey( String sJwtTokenKey )
    {
        jwtTokenKey = sJwtTokenKey;
    }

    /**
     *
     * @param addPayload
     * @return
     */
    public static String getRefreshToken(String pSubject, Map<String, Object> addPayload )
    {
        return getJwtToken(pSubject, addPayload, ExpireTime.MONTH);
    }
    /**
     *
     * @param addPayload
     * @return
     */
    public static String getAccessToken( String pSubject, Map<String, Object> addPayload )
    {
        return getJwtToken(pSubject, addPayload, ExpireTime.MIN * 5);
    }

    /**
     * JWT reflash 토큰 생성
     * @return
     */
     public static String getJwtToken( String pSubject, Map<String, Object> addPayload, long addExpTime)
     {
         byte[] bs = jwtTokenKey.getBytes();
         return Jwts.builder()
                 .setHeader( getJwtHeader() )
                 .setClaims( getJwtPayload( addPayload ) )
                 .signWith( SignatureAlgorithm.HS256 , bs )
                 .setExpiration( new Date( ( new Date() ).getTime() + addExpTime ) )
                 .setIssuedAt( new Date() )
                 .setSubject( pSubject )
                 .compact();
     }
     /**
      * JWT reflash 토큰 생성
      * @return
      */
     public static String getJwtToken()
     {
        byte[] bs = jwtTokenKey.getBytes();
        return Jwts.builder()
                .setHeader( getJwtHeader() )
                .setClaims( getJwtPayload(null) )
                .signWith( SignatureAlgorithm.HS256 , bs )
                .setExpiration( new Date( ( new Date() ).getTime() + ExpireTime.MIN * 10 ) )
                .setIssuedAt( new Date() )
                .compact();
     }

    /**
    * JWT Header 생성
    * @return
    */
    protected static Map<String, Object> getJwtHeader()
    {
        Map<String, Object> rsMap = new HashMap<String, Object>();

        rsMap.put("typ", "JWT");
        rsMap.put("alg", "HS256");

        return rsMap;
    }
    /**
    * JWT Header 생성
    * @return
    */
    protected static Map<String, Object> getJwtPayload(Map<String, Object> pMap)
    {
        Map<String, Object> rsMap = new HashMap<String, Object>();

        long liat = System.currentTimeMillis()/1000L;

        rsMap.put("systemCode", "csms");
        rsMap.put("iat", liat);

        if( !StringUtils.isNull( pMap ) )
            rsMap.putAll( pMap );

        return rsMap;
    }

    /**
     * JWT Payload 데이터 조회
     * @param pToken
     * @return
     */
    public static Claims getJwtTokenClaim( String pToken )
    {
        byte[] bs = jwtTokenKey.getBytes();
        return Jwts.parser().setSigningKey(bs).parseClaimsJws(pToken).getBody();
    }

    /**
     * JWT Payload 데이터 값 조회
     * @param pToken
     * @return
     */
    public static String getJwtTokenValue( String pToken, String pKey )
    {
        byte[] bs = jwtTokenKey.getBytes();
        return StringUtils.nullToBlank(Jwts.parser().setSigningKey(bs).parseClaimsJws(pToken).getBody().get(pKey));
    }

    /**
     * JWT Subject 데이터 조회
     * @param pToken
     * @return
     */
    public static String getJwtTokenSubject( String pToken )
    {
        byte[] bs = jwtTokenKey.getBytes();
        return Jwts.parser().setSigningKey(bs).parseClaimsJws(pToken).getBody().getSubject();
    }

    /**
     * JWT 정상 여부 확인
     * @param pToken
     * @return
     */
    public static boolean validateJwtToken(String pToken) {
        byte[] bs = jwtTokenKey.getBytes();
        try {
          Jwts.parser().setSigningKey(bs).parseClaimsJws(pToken);
          return true;
        } catch (SignatureException e) {
            log.error("Invalid JWT signature: {}", e.getMessage());
        } catch (MalformedJwtException e) {
            log.error("Invalid JWT token: {}", e.getMessage());
        } catch (ExpiredJwtException e) {
            log.error("JWT token is expired: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            log.error("JWT token is unsupported: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            log.error("JWT claims string is empty: {}", e.getMessage());
        }

        return false;
      }

    /**
     * HttpServletRequest Jwt 권한 token 수집
     * @param request
     * @return
     */
    public static String reserveToken( HttpServletRequest request )
    {
        String bearerToken = request.getHeader( SecurityConst.AUTHORIZATION );
        if( bearerToken.startsWith( SecurityConst.AUTH_HEADER_PREFIX  ) )
        {
            return bearerToken.substring( 7 );
        }

        return "";
    }
}
