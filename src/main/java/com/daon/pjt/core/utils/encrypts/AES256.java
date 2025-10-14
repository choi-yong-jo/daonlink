package com.daon.pjt.core.utils.encrypts;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.daon.pjt.core.utils.StringUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public final class AES256 {
    private static String fix1;
    private static String fix2;

    @Value(value = "${encrypt.fix1}" )
    public void setFix1( String pFix1 )
    {
        this.fix1 = pFix1;
    }

    @Value(value = "${encrypt.fix2}" )
    public void setFix2( String pFix2 )
    {
        this.fix2 = pFix2;
    }

    /**
     * AES256 암호화
     * @param pStr : 암호화할 문자
     * @return 암호화 된 값
     */
    public static String encrypt( String pStr )
    {
        String sKey = StringUtils.getOtpFix(fix1, fix2);
        return encryptAES256(pStr, sKey, sKey);
    }

    /**
     * AES256 복호화
     * @param pStr : 복호화할 문자
     * @return 복호화 된 값
     */
    public static String decrypt( String pStr )
    {
        String sKey = StringUtils.getOtpFix(fix1, fix2);
        return decryptAES256(pStr, sKey, sKey);
    }

    /**
     * AES Base64 암호화
     * @param sTxt 암호화 대상 String
     * @param sKey 암/복호화 KEY
     * @param sIv  암/복호화 IV
     * @return
     */
    public static String encryptAES256( String sTxt, String sKey, String sIv )
    {
        String encStr = "";

        try {

            byte[] bTxt = sTxt.getBytes("UTF-8");
            byte[] bKey = sKey.getBytes("UTF-8");
            byte[] bIv = sIv.getBytes("UTF-8");

            Cipher cipher = Cipher.getInstance("AES/GCM/PKCS5Padding");
            SecretKeySpec keySpec = new SecretKeySpec( bKey, "AES");
            IvParameterSpec ivParamSpec = new IvParameterSpec(bIv);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivParamSpec);

            byte[] encrypted = cipher.doFinal( bTxt );

            encStr = Base64.getEncoder().encodeToString( encrypted );

        } catch (Exception e) {
            log.error( e.getMessage() );
        }

        return encStr;
    }

    /**
     * AES Base64 복호화
     * @param sTxt 복호화 대상 String
     * @param sKey 암/복호화 KEY
     * @param sIv  암/복호화 IV
     * @return
     */
    public static String decryptAES256( String sTxt, String sKey, String sIv )
    {
        String sStr = "";

        try {

            byte[] bTxt = sTxt.getBytes("UTF-8");
            byte[] bKey = sKey.getBytes("UTF-8");
            byte[] bIv = sIv.getBytes("UTF-8");

            Cipher cipher = Cipher.getInstance("AES/GCM/PKCS5Padding");
            SecretKeySpec keySpec = new SecretKeySpec(bKey, "AES");
            IvParameterSpec ivParamSpec = new IvParameterSpec(bIv);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, ivParamSpec);

            byte[] decrypt = Base64.getDecoder().decode( bTxt );

            byte[] decrypted = cipher.doFinal( decrypt );

            sStr = new String( decrypted );

        } catch (Exception e) {
            log.error( e.getMessage() );
        }

        return sStr;
    }
}