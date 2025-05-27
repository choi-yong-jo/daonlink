package com.exam.pjt.platform.toyota.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.exam.pjt.core.utils.logs.LogUtils;
import com.exam.pjt.platform.toyota.dto.customeraccountdetails.ResCustomerAccountDetailsDTO;
import com.exam.pjt.platform.toyota.dto.getcallbacklist.ReqGetCallBackListDTO;
import com.exam.pjt.platform.toyota.dto.getcallbacklist.ResGetCallBackListDTO;
import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.ResGetSubscriptionDetailsDTO;
import com.exam.pjt.platform.toyota.dto.getvehiclesubscriberinfo.ResGetVehicleSubscriberInfoDTO;
import com.exam.pjt.platform.toyota.dto.login.ReqLoginDTO;
import com.exam.pjt.platform.toyota.dto.login.ResLoginDTO;
import com.exam.pjt.platform.toyota.dto.provhistory.ReqProvHistoryDTO;
import com.exam.pjt.platform.toyota.dto.provhistory.ResProvHistoryDTO;
import com.exam.pjt.platform.toyota.dto.servicefeatures.ResServiceFeaturesDTO;
import com.exam.pjt.platform.toyota.dto.servicesubscriber.ReqSearchServiceSubscriberDTO;
import com.exam.pjt.platform.toyota.dto.servicesubscriber.ResSearchServiceSubscriberDTO;
import com.exam.pjt.platform.toyota.dto.subscriptionaccountdetails.ResSubscriptionAccountDetailsDTO;
import com.exam.pjt.platform.toyota.dto.vehicledetail.ResVehicleDetailsDTO;
import com.exam.pjt.platform.toyota.service.ToyotaTestService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 공통코드 Controller
 *
 */
@Slf4j
@RequiredArgsConstructor
@RestController
public class ToyotaTestController {

    private final ToyotaTestService cToyotaTestService;

    /**
     * [Current]
     * 4.3.1 Login
     * 4.3.1 로그인
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     * CCW 로그인 처리
     * 입력된 자격 증명의 유효성을 검사하고 30분 만료 후 인증 토큰과 사용자에 관한 추가 정보를 반환합니다.
     */
    @PostMapping( value = "/CCW/T1/Login" )
    public ResLoginDTO login( HttpServletRequest reqeust , HttpServletResponse response , @RequestBody ReqLoginDTO pReqLoginDTO ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "login");

        log.info( sOperation +  pReqLoginDTO.toString() ) ;

        return cToyotaTestService.login(pReqLoginDTO);
    }
    /**
     * [Current]
     * 4.3.2 Search Service Subscribers List
     * 4.3.2 서비스 가입자 리스트 조회
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     * CCW 서비스 가입자 리스트 조회
     * 입력된 자격 증명의 유효성을 검사하고 30분 만료 후 인증 토큰과 사용자에 관한 추가 정보를 반환합니다.
     */
    @PostMapping( value = "/CCW/T1/SearchServiceSubscriber" )
    public ResSearchServiceSubscriberDTO searchServiceSubscriber( HttpServletRequest reqeust , HttpServletResponse response , @RequestBody ReqSearchServiceSubscriberDTO pReqSearchServiceSubscriberDTO ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "login");


        log.info( sOperation +  pReqSearchServiceSubscriberDTO.toString() ) ;


        return cToyotaTestService.searchServiceSubscriber(pReqSearchServiceSubscriberDTO);
    }

    /**
     * [Current]
     * 4.3.3 Get Customer Details
     * 4.3.3 고객 정보 상세
     * @param reqeust
     * @param userId : 고객의 사용자 ID
     * @param vehicleId : 고유 내부 차량 ID
     * @param response
     * @return
     * @throws Exception
     */
    @GetMapping( value = "/CCW/T1/CustomerAccountDetails/{userId}/{vehicleId}" )
    public ResCustomerAccountDetailsDTO customerAccountDetails( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int userId, @PathVariable int vehicleId ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "login");

        return cToyotaTestService.customerAccountDetails(userId, vehicleId);

    }
    /**
     * [Deprecated]
     * 4.3.4 Get Subscription Account Details
     * 4.3.4 서비스 가입 계정 상세정보
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
    @GetMapping( value = "/CCW/T1/SubscriptionAccountDetails/{subscriptionId}" )
    public ResSubscriptionAccountDetailsDTO subscriptionAccountDetails( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "subscriptionaccountdetails");

        return cToyotaTestService.subscriptionAccountDetails(subscriptionId);
    }

    /**
     * [Deprecated]
     * 4.3.5 Get Vehicle Details
     * 4.3.5 차량 상세 정보 조회
     * @param reqeust
     * @param vehicIeId : 고유 내부 차량 ID
     * @param response
     * @return
     * @throws Exception
     */
    @GetMapping( value = "/CCW/T1/VehicleDetails/{vehicIeId}" )
    public ResVehicleDetailsDTO vehicleDetails( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int vehicIeId ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "vehicleDetails");

        return cToyotaTestService.vehicleDetails( vehicIeId );
    }

    /**
     * [Deprecated]
     * 4.3.6 Get Subscription Details
     * 4.3.6 가입신청서 상세 정보 가져오기
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
    @GetMapping( value = "/CCW/T1/GetSubscriptionDetails/{subscriptionId}" )
    public ResGetSubscriptionDetailsDTO getSubscriptionDetails( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getSubscriptionDetails");

        return cToyotaTestService.getSubscriptionDetails( subscriptionId );
    }

    /**
     * [Deprecated]
     * 4.3.7 Get Service Feature List
     * 4.3.7 서비스 기능 목록 조회
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
    @GetMapping( value = "/CCW/T1/ServiceFeatures/{subscriptionId}" )
    public ResServiceFeaturesDTO serviceFeatures( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "serviceFeatures");

        return cToyotaTestService.serviceFeatures( subscriptionId );
    }
    /**
     * [Deprecated]
     * 4.3.8 Get subscriber & Vehicle Info (Sync with subscriber & Vehicle)
     * 4.3.8 가입자 및 차량정보 조회
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");

        return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
    }
    /**
     * [Deprecated]
     * 4.3.9 Get Call History
     * 4.3.8 통화 기록 가져오기
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//        return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.10 Create Call Log
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//        return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.11 Update Call Log
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.11 Update Call Log
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.12	Send SMS
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.13 Find Vin
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.14	Get Activated Subscription List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.15 Get Activated Subscription Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.16 Update Customer Account Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.17 Hold Subscription History
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.18 Close Active Service
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.19 Subscription Status Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.20 Service Plan List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.21 Current Service Plan Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.22 Initiate Stolen Vehicle Tracking
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.23 Get Vehicle Tracking Result
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.24 Stop Stolen Vehicle Tracking Service
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.25 Get Recent POI
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.26 Send POI Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.27 Get Vehicle Tracking Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.28 Get Current Vehicle Location
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.29 Consultation Type Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.30 Get Vehicle Tracking Status
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.31 Tendency Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.32 Consultation Result Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.33 CallerType Result Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.34 Resend Introduction SMS
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.35 Reset Password from Call Center
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.36 Get Customer Payment History
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.37 Get DCM Replace History
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.38 Get New DCM List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.39 Get Vehicle Current DCM
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.40 Request DCM Replace
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.41 Get Call Transfer Teams
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.42 Call Type Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.43 Authenticate User Documents
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.44 Change Service Plan History
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.45 Make Immediate Payment
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.46 Update Subscription Account Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.47 Get Service Plans for Vehicle
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.48 Get Voice of Claim List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.49 Create Voice of Claim
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.50 Update Voice of Claim
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.51 Get VOC Category
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.52 Get VOC Level
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.53 Return Vehicle Purchase
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.54 Get CallCenter Agents List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.55 IVR ServiceType Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.56 Concierge PathType Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.57 AnyCar Dispatch
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.58 Get Infotainment Log List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.59 Get Infotainment Log Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.60 Get AnyCar Dispatch List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.61 Get AnyCar Dispatch Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.62 Get Billing YearMonth DropDown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.63 Resend Invoice
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.64 Get GoodWill Plans Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.65 Apply GoodWill
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.66 GoodWill History
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.67 VOC Status for Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.68 Get Service Plans for Paid Transistion
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.69 SMS Category Dropdown
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.70	SMS Sentence List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.71	SMS Sentence Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.72	Create SMS Sentence
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.73	Update SMS Sentence
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.74	Delete SMS Sentence
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.75 Update Customer
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.76 Corporate Sign Up Document Verification List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.77 Corporate Sign Up Document Verification Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.78 Corporate Sign Up Document Verification Details with Preview
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.77 Corporate Sign Up Document Verification Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.79 Download Corporate Sign Up Document Verification
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.80 Verify Corporate Sign Up Document
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.81 Subscription Document Verification List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.82 Subscription Document Verification Details
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.83 Subscription Document Verification Details with Preview
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.84 Verify Subscription Document
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.85 SMS Category List
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.86 Create SMS Category
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.87 Update SMS Category
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Deprecated]
     * 4.3.88 Find Vin Multi (Bulk Registration)
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.89	Get SMS Send History
     * @param reqeust
     * @param subscriptionId : 고유한 내부 구독 ID
     * @param response
     * @return
     * @throws Exception
     */
//    @GetMapping( value = "/CCW/T1/GetVehicleSubscriberInfo/{subscriptionId}" )
//    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( HttpServletRequest reqeust , HttpServletResponse response , @PathVariable int subscriptionId ) throws Exception
//    {
//    	String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getVehicleSubscriberInfo");
//
//    	return cToyotaTestService.getVehicleSubscriberInfo( subscriptionId );
//    }
    /**
     * [Current]
     * 4.3.90 Get Resend Bill History
     * 4.3.90 청구서 재전송 내역 가져오기
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/CCW/T1/ResendBillHistory" )
    public ResGetVehicleSubscriberInfoDTO resendBillHistory( HttpServletRequest reqeust , HttpServletResponse response , @RequestBody ReqProvHistoryDTO pReqProvHistoryDTO  ) throws Exception
    {
//    	ResendBillHistory
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "resendBillHistory");

        return cToyotaTestService.getVehicleSubscriberInfo( 1 );
    }
    /**
     * [Current]
     * 4.3.91 Get Provisioning History
     * 4.3.91 프로비저닝 기록 가져오기
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     * 검색 조건에 따라 프로비저닝 전송 기록을 반환하며 SentTime 설명은 출력을 위해 정렬되어야 합니다.
     */
    @PostMapping( value = "/CCW/T1/ProvHistory" )
    public ResProvHistoryDTO provHistory( HttpServletRequest reqeust , HttpServletResponse response, @RequestBody ReqProvHistoryDTO pReqProvHistoryDTO ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "provHistory");

        return cToyotaTestService.provHistory( pReqProvHistoryDTO );
    }
    /**
     * [Current]
     * 4.3.92 Callback List
     * 4.3.92 콜백 목록
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     * 콜백 목록을 반환합니다.
     */
    @PostMapping( value = "/CCW/T1/GetCallBackList" )
    public ResGetCallBackListDTO getCallBackList( HttpServletRequest reqeust , HttpServletResponse response, @RequestBody ReqGetCallBackListDTO pReqGetCallBackListDTO ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getCallBackList");

        return cToyotaTestService.getCallBackList( pReqGetCallBackListDTO );
    }/**
     * [Current]
     * 4.3.92 Callback List
     * 4.3.92 콜백 목록
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     * 콜백 목록을 반환합니다.
     */
    @PostMapping( value = "/eapi/toyotaService" )
    public ResGetCallBackListDTO toyotaService( HttpServletRequest reqeust , HttpServletResponse response, @RequestBody ReqGetCallBackListDTO pReqGetCallBackListDTO ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ToyotaTestController.class, "getCallBackList");

        return cToyotaTestService.getCallBackList( pReqGetCallBackListDTO );
    }

}
