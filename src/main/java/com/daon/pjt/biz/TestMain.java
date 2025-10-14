package com.daon.pjt.biz;

import java.io.IOException;


import lombok.extern.slf4j.Slf4j;

/**
 * Test Main
 *
 */
@Slf4j
public class TestMain {

    public static void main(String[] args) throws IOException {


//        exp=1754358978859, iat=1754357772
//        ;
//
//        log.info("{}", System.currentTimeMillis());
//        log.info("{}", new Date( ( new Date() ).getTime() + 60 ) );
//        log.info("{}",  new Date() );
//
//        Date date = new Date( (long) 1754357772 * 1000 );
//
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//        log.info("## date:{}",  sdf.format(new Date( ( new Date() ).getTime() + 60 ) ) );
//        log.info("## date:{}",  date );
//        log.info("## date:{}",  sdf.format(date ) );

//        String s = "<img src=\"x\" onerror=\"alert(document.cookie)\">";
//
//        String ss = StringEscapeUtils.escapeHtml4(  s );
//
//        log.info("## date:{}",  ss );

//




//        int rowCount = 184000;
//        String outputFile = "C:/testData/tbl_telemetry_service_history.csv";
////        String outputFile = "C:/testData/tbl_resend_invoice_history.csv";
//
//        // 포맷터 정의 (마이크로초 6자리 + 오프셋)
//        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS XXX");
//
//        // 기준 시간 (2025-04-16T16:26:35.633450+09:00 형태)
//        OffsetDateTime baseDate = OffsetDateTime.of(
//                2025, 4, 22, 16, 26, 35,   // 년,월,일,시,분,초
//                633_450_000,               // 나노초 (633450μs = 633_450_000ns)
//                ZoneOffset.ofHours(9)
//        );

//        // 1) 헤더 정의
//        List<String> headers = Arrays.asList(
//                "resend_invoice_history_id"
//                ,"subscription_purchase_main_id"
//                ,"vehicle_id"
//                ,"user_id"
//                ,"customer_name"
//                ,"bill_peroid"
//                ,"resend_type"
//                ,"resend_info"
//                ,"resent_time"
//                ,"reason"
//                ,"is_info_encrpted"
//                ,"resend_successyn"
//                ,"resend_failreason"
//        );
//        List<String> headers = Arrays.asList(
//                "telemetry_service_history_id"
//                ,"telemetry_service_type"
//                ,"vehicle_id"
//                ,"service_time"
//                ,"service_time_offset"
//                ,"service_status"
//        );
//
//        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
//            // 헤더 출력
//            pw.println(String.join(",", headers));
//
//            for (int i = 18500; i < rowCount; i++) {
//                String registrationDate = dtf.format(baseDate.plusSeconds(i));
////
////                List<String> row = Arrays.asList(
////                        String.valueOf(i)
////                        , "99999999"
////                        , "1071"
////                        , "999"+String.valueOf(i)
////                        , "홍길동"
////                        , "2025-04"
////                        , "1"
////                        , "fbd26df45c07a8bc272690409bbf8a8f1dac44f8"
////                        , registrationDate
////                        , ""
////                        , "false"
////                        , ""
////                        , ""
////                );
//
//                List<String> row = Arrays.asList(
//                        String.valueOf(i)
//                        , "2"
//                        , "1071"
//                        , registrationDate
//                        , "9"
//                        , ""
//                );
//
//                pw.println(String.join(",", row));
//            }
//        }
//
//        System.out.println("CSV 파일 생성 완료: " + outputFile);



//        log.info(" dateTime : {}", ExpireTime.DAY);
//        log.info(" dateTime : {}", ExpireTime.MONTH );
//        log.info(" dateTime add : {}", new Date( ( new Date().getTime() + (60*1000) ) ));
//        log.info(" dateTime add : {}", new Date( ( new Date().getTime() + (60*1000 * 30) ) ));
//        log.info(" dateTime add : {}", new Date( ( new Date().getTime() + (60*1000 * 30) ) ));
//
//
////        String sClass = AES256.encrypt( "net.sf.log4jdbc.sql.jdbcapi.DriverSpy" );
////        String sUrl = AES256.encrypt( "jdbc:log4jdbc:postgresql://13.209.46.105:5432/daonplan?currentSchema=public" );
////        String sUserName = AES256.encrypt( "daonplan" );
////        String sPassword = AES256.encrypt( "Daonplan!#@$" );
////
////        log.info(sClass);
////        log.info(sUrl);
////        log.info(sUserName);
////        log.info(sPassword);
//
////        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
////        encryptor.setProvider(new BouncyCastleProvider());
////        encryptor.setPoolSize(2);
////        encryptor.setPassword("Password");
////        encryptor.setAlgorithm("PBEWithMD5AndDES");
//
//        StandardPBEStringEncryptor pbeEnc = new StandardPBEStringEncryptor();
//        pbeEnc.setAlgorithm("PBEWithMD5AndDES");
//        pbeEnc.setPassword("j09121j209js9dqoaps90");
//
//        String plainText = "test";
//        String encryptedText = pbeEnc.encrypt(plainText);
//        String decryptedText = pbeEnc.decrypt(encryptedText);
//        System.out.println("Enc:"+encryptedText+", Dec:"+decryptedText);
//
//
//
//        log.info("" + UUID.randomUUID());


    }

}
