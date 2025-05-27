package com.exam.pjt.platform.toyota.service;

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

public interface ToyotaTestService {

    public ResLoginDTO login( ReqLoginDTO pReqLoginDTO ) throws Exception;

    public ResSearchServiceSubscriberDTO searchServiceSubscriber( ReqSearchServiceSubscriberDTO pReqSearchServiceSubscriberDTO)  throws Exception;

    public ResCustomerAccountDetailsDTO customerAccountDetails( int pUserId, int pVehicleId )  throws Exception;

    public ResSubscriptionAccountDetailsDTO subscriptionAccountDetails( int pSubscriptionId )  throws Exception;

    public ResVehicleDetailsDTO vehicleDetails( int pVehicleId )  throws Exception;

    public ResGetSubscriptionDetailsDTO getSubscriptionDetails( int pSubscriptionId )  throws Exception;

    public ResServiceFeaturesDTO serviceFeatures( int pSubscriptionId )  throws Exception;

    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo( int pSubscriptionId )  throws Exception;

    /**
     * 4.3.91 프로비저닝 기록 가져오기
     * @param pReqProvHistoryDTO
     * @return
     * @throws Exception
     */
    public ResProvHistoryDTO provHistory( ReqProvHistoryDTO pReqProvHistoryDTO ) throws Exception;
    /**
     * 4.3.92 콜백 목록
     * @param pReqGetCallBackListDTO
     * @return
     * @throws Exception
     */
    public ResGetCallBackListDTO getCallBackList( ReqGetCallBackListDTO pReqGetCallBackListDTO ) throws Exception;



}
