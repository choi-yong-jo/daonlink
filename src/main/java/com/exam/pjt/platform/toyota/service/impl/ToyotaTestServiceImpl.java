package com.exam.pjt.platform.toyota.service.impl;

import com.exam.pjt.core.utils.DateUtils;
import com.exam.pjt.platform.toyota.dto.customeraccountdetails.AccountDetailsDTO;
import com.exam.pjt.platform.toyota.dto.customeraccountdetails.ResCustomerAccountDetailsDTO;
import com.exam.pjt.platform.toyota.dto.customeraccountdetails.SignUpTermsFlagsDTO;
import com.exam.pjt.platform.toyota.dto.getcallbacklist.ReqGetCallBackListDTO;
import com.exam.pjt.platform.toyota.dto.getcallbacklist.ResGetCallBackListDTO;
import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.*;
import com.exam.pjt.platform.toyota.dto.getvehiclesubscriberinfo.ResGetVehicleSubscriberInfoDTO;
import com.exam.pjt.platform.toyota.dto.login.ReqLoginDTO;
import com.exam.pjt.platform.toyota.dto.login.ResLoginDTO;
import com.exam.pjt.platform.toyota.dto.provhistory.ReqProvHistoryDTO;
import com.exam.pjt.platform.toyota.dto.provhistory.ResProvHistoryDTO;
import com.exam.pjt.platform.toyota.dto.servicefeatures.ResServiceFeaturesDTO;
import com.exam.pjt.platform.toyota.dto.servicefeatures.ServiceFeaturesDTO;
import com.exam.pjt.platform.toyota.dto.servicesubscriber.*;
import com.exam.pjt.platform.toyota.dto.subscriptionaccountdetails.ResSubscriptionAccountDetailsDTO;
import com.exam.pjt.platform.toyota.dto.subscriptionaccountdetails.SubUsersDTO;
import com.exam.pjt.platform.toyota.dto.subscriptionaccountdetails.SubscriberDetailsDTO;
import com.exam.pjt.platform.toyota.dto.vehicledetail.DeviceDetailsDTO;
import com.exam.pjt.platform.toyota.dto.vehicledetail.ResVehicleDetailsDTO;
import com.exam.pjt.platform.toyota.dto.vehicledetail.VehicleDetailsDTO;
import com.exam.pjt.platform.toyota.service.ToyotaTestService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ToyotaTestServiceImpl implements ToyotaTestService {

    @Override
    public ResLoginDTO login(ReqLoginDTO pReqLoginDTO) throws Exception {

        String expireAt = DateUtils.getTimeStamp();

        return ResLoginDTO.builder()
                .userId(125488768)
                .token( UUID.randomUUID().toString() )
                .expireAt( expireAt )
                .pwdChangeRequired( false )
                .fullName("홍길동")
                .ctiId( 57846848 )
                .roleTypeId( (short) 2 )
                .roleType( "사용자" )
                .ctiDeviceNo( "1588-5254" )
                .featureCode( "" )
                .build();
    }

    @Override
    public ResSearchServiceSubscriberDTO searchServiceSubscriber(
            ReqSearchServiceSubscriberDTO pReqSearchServiceSubscriberDTO) throws Exception {
        List<CustomerAccountDetailsDTO> alCustomerAccountDetailsDTO = new ArrayList<>();
        List<SubsriberAccountDetailsDTO> alSubsriberAccountDetailsDTO = new ArrayList<>();

        CustomerAccountDetailsDTO cCustomerAccountDetailsDTO1 = CustomerAccountDetailsDTO.builder()
                .customerUserId( 15459487 )
                .customerFullName( "홍두깨" )
                .customerLoginName( "홍두깨" )
                .customerBirthday( "2020-11-12" )
                .isOwner( false )
                .build();

        alCustomerAccountDetailsDTO.add(cCustomerAccountDetailsDTO1);

        alCustomerAccountDetailsDTO.add( cCustomerAccountDetailsDTO1 );

        CustomerAccountDetailsDTO cCustomerAccountDetailsDTO2 = CustomerAccountDetailsDTO.builder()
                .customerUserId( 15454187 )
                .customerFullName( "홍길동" )
                .customerLoginName( "홍길동" )
                .customerBirthday( "2020-12-12" )
                .isOwner( false )
                .build();

        alCustomerAccountDetailsDTO.add( cCustomerAccountDetailsDTO2 );

        String sSubscribedDate = DateUtils.getTimeStamp();

        SubsriberAccountDetailsDTO cSubsriberAccountDetailsDTO1 = SubsriberAccountDetailsDTO.builder()
                .fullName( "홍두깨")
                .birthday( "2020-12-12")
                .subscriberMobileNo( "010-5587-1234")
                .salesModelCode( "SDIFWIJFDI")
                .salesModelName( "차량이름")
                .vin( UUID.randomUUID().toString() )
                .vehicleId( 241241 )
                .subscriptionId( 5252 )
                .licensePlateNo( "15라1234")
                .subscriptionStatuId( (short )0 )
                .subscriptionStatus( "구매예정" )
                .subscribedDate( sSubscribedDate)
                .subscriptionCreatedDate( sSubscribedDate )
                .activationDate( sSubscribedDate )
                .build();

        alSubsriberAccountDetailsDTO.add(cSubsriberAccountDetailsDTO1);

        SubsriberAccountDetailsDTO cSubsriberAccountDetailsDTO2 = SubsriberAccountDetailsDTO.builder()
                .fullName( "홍길동")
                .birthday( "2020-12-12")
                .subscriberMobileNo( "010-1230-1234")
                .salesModelCode( "DKWUDfi29")
                .salesModelName( "차량이름")
                .vin( UUID.randomUUID().toString() )
                .vehicleId( 15648768 )
                .subscriptionId( 1548 )
                .licensePlateNo( "15거5548")
                .subscriptionStatuId( (short )0 )
                .subscriptionStatus( "구매예정" )
                .subscribedDate( sSubscribedDate)
                .subscriptionCreatedDate( sSubscribedDate )
                .activationDate( sSubscribedDate )
                .build();

        alSubsriberAccountDetailsDTO.add(cSubsriberAccountDetailsDTO2);



        ServiceSubscribersDTO cServiceSubscribersDTO = ServiceSubscribersDTO.builder()
                                                        .customerAccountDetails(alCustomerAccountDetailsDTO)
                                                        .subsriberAccountDetails(alSubsriberAccountDetailsDTO)
                                                        .build();

        List<Object> alServiceSubscribers = new ArrayList<>();
        alServiceSubscribers.add( cServiceSubscribersDTO );

        return ResSearchServiceSubscriberDTO.builder()
                .serviceSubscribers( alServiceSubscribers )
                .build();
    }

    @Override
    public ResCustomerAccountDetailsDTO customerAccountDetails(int pUserId, int pVehicleId) throws Exception {
        SignUpTermsFlagsDTO cSignUpTermsFlagsDTO = SignUpTermsFlagsDTO.builder()
                .personalInfoAccessTerms(false)
                .personalInfoMarketingTerms(false)
                .personalInfoConsignmentTerms(false)
                .build();

        String sExpireAt = DateUtils.getTimeStamp();

        AccountDetailsDTO cAccountDetailsDTO = AccountDetailsDTO.builder()
                .customerUserId(pUserId)
                .vehicleId(pVehicleId)
                .expireAt(sExpireAt)
                .customerFullName("")
                .customerLoginName("")
                .customerTypeId( (short) 0)
                .customerType("")
                .email("")
                .birthday("")
                .genderId("")
                .gender("")
                .isEmailVerified(false)
                .isDocumentVerified(false)
                .isActive(false)
                .isOwner(false)
                .isDormancy(false)
                .businessRegNo("")
                .corporationRegNo("")
                .managerName("")
                .signUpTermsFlags( cSignUpTermsFlagsDTO )
                .build();

        return ResCustomerAccountDetailsDTO.builder()
                .accountDetails( cAccountDetailsDTO )
                .build();
    }

    @Override
    public ResSubscriptionAccountDetailsDTO subscriptionAccountDetails(int pSubscriptionId) throws Exception {

        SubUsersDTO cSubUsersDTO = SubUsersDTO.builder()
                .subUserId(0)
                .subUserFullName(null)
                .subUserLoginName(null)
                .subUserBirthday(null)
                .subUserEmail(null)
                .build();


        List<SubUsersDTO> alSubUsersDTO = new ArrayList<>();
        alSubUsersDTO.add( cSubUsersDTO );

        SubscriberDetailsDTO cSubscriberDetailsDTO = SubscriberDetailsDTO.builder()
                .vehicleId(0)
                .subscriptionId(0)
                .licensePlateNo(null)
                .subscriberName(null)
                .subscriberMobileNo(null)
                .subscriberBirthday(null)
                .subscriberAddress1(null)
                .subscriberAddress2(null)
                .zipCode(null)
                .subscriptionType((short)1)
                .subscriptionTypeId(null)
                .insuranceName(null)
                .insuranceExpiryDate(null)
                .emergencyContactNo1(null)
                .emergencyContactNo2(null)
                .subUsers(alSubUsersDTO)
                .build();

        return ResSubscriptionAccountDetailsDTO.builder()
                .subscriberDetails( cSubscriberDetailsDTO )
                .build();
    }

    @Override
    public ResVehicleDetailsDTO vehicleDetails(int pVehicleId) throws Exception {


        VehicleDetailsDTO cVehicleDetailsDTO = VehicleDetailsDTO.builder()
                .vehicleId(pVehicleId)
                .salesModelCode(null)
                .salesModelName(null)
                .vin(null)
                .trimCode(null)
                .trimTop(null)
                .exteriorColorCode(null)
                .exteriorColorName(null)
                .licensePlateNo(null)
                .signOffDate(null)
                .deliveryDate(null)
                .deliveryDate(null)
                .salesDate(null)
                .currentMileage(0.0)
                .dealerCode(null)
                .dealerName(null)
                .dealerMobileNo(null)
                .dealerEmployeeCode(null)
                .dealerEmployeeName(null)
                .dealerEmpMobileNo(null)
                .isManualHVAC(false)
                .isSmartKey(false)
                .build();


        DeviceDetailsDTO cDeviceDetailsDTO = DeviceDetailsDTO.builder()
                .dCMSerialNo(null)
                .iMEI(null)
                .iCCID(null)
                .mSIN(null)
                .networkStatus((short)0)
                .networkStatusName(null)
                .networkActivatedDate(null)
                .networkContractNo((long)12165548)
                .softwareVer(null)
                .lastUpdatedDate(null)
                .build();


        return ResVehicleDetailsDTO.builder()
                .vehicleDetails(cVehicleDetailsDTO)
                .deviceDetails(cDeviceDetailsDTO)
                .build();

    }

    @Override
    public ResGetSubscriptionDetailsDTO getSubscriptionDetails(int pSubscriptionId) throws Exception {


        SubscriptionDetailsDTO cSubscriptionDetailsDTO = SubscriptionDetailsDTO.builder()
                .subscriptionId(null)
                .subscriptionStatusId(null)
                .subscriptionStatus(null)
                .subscribedDate(null)
                .subscriptionCreatedDate(null)
                .activationDate(null)
                .build();


        BasicPlanDetailsDTO cBasicPlanDetailsDTO = BasicPlanDetailsDTO.builder()
                .servicePlanTypeId(null)
                .servicePlanType(null)
                .servicePlanId(null)
                .servicePlanName(null)
                .serviceStartDate(null)
                .serviceEndDate(null)
                .servicePlanFee(null)
                .serviceAppliedStartDate(null)
                .serviceAppliedEndDate(null)
                .isDefault(true)
                .promotionId(null)
                .promotionName(null)
                .promotionDiscountFee(null)
                .promotionDiscountRate(null)
                .promotionPeriod(null)
                .promotionStartDate(null)
                .promotionEndDate(null)
                .build();

        List<BasicPlanDetailsDTO> alBasicPlanDetailsDTO = new ArrayList<>();
        alBasicPlanDetailsDTO.add(cBasicPlanDetailsDTO);

        ServicePlanDetailsDTO cServicePlanDetailsDTO = ServicePlanDetailsDTO.builder()
                .monthlyFee(null)
                .monthlyDiscountFee(null)
                .monthlyFeeToPay(null)
                .projectCode(null)
                .basicPlanDetails(alBasicPlanDetailsDTO)
                .build();

        PremiumPlanDetailsDTO cPremiumPlanDetailsDTO = PremiumPlanDetailsDTO.builder()
                .servicePlanTypeId(null)
                .servicePlanType(null)
                .servicePlanId(null)
                .servicePlanName(null)
                .serviceStartDate(null)
                .isDefault(true)
                .servicePlanFee(null)
                .promotionId(null)
                .promotionName(null)
                .promotionDiscountFee(null)
                .promotionDiscountRate(null)
                .promotionPeriod(null)
                .promotionStartDate(null)
                .promotionEndDate(null)
                .build();

        List<PremiumPlanDetailsDTO> alPremiumPlanDetailsDTO = new ArrayList<>();
        alPremiumPlanDetailsDTO.add(cPremiumPlanDetailsDTO);

        GoodWillDTO cGoodWillDTO = GoodWillDTO.builder()
                .servicePlanId(null)
                .servicePlanName(null)
                .promotionId(null)
                .promotionName(null)
                .discountPeriod(null)
                .discountFee(null)
                .discountRate(null)
                .appliedMonth(null)
                .goodWillStartDate(null)
                .goodWillEndDate(null)
                .build();

        List<GoodWillDTO> alGoodWillDTO = new ArrayList<>();
        alGoodWillDTO.add( cGoodWillDTO );

        GoodWillDetailsDTO cGoodWillDetailsDTO = GoodWillDetailsDTO.builder()
                .goodWillId(null)
                .goodWillApplyDate(null)
                .goodWillProviderId(null)
                .goodWillProviderName(null)
                .goodWillReason(null)
                .goodWill( alGoodWillDTO )
                .build();

        MobileNetworkDetailDTO cMobileNetworkDetailDTO = MobileNetworkDetailDTO.builder()
                .dCMSerialNo(null)
                .iMEI(null)
                .mSIN(null)
                .iCCID(null)
                .networkServiceStatusId(null)
                .networkServiceStatus(null)
                .networkOpenDate(null)
                .networkContractNo(null)
                .build();


        return ResGetSubscriptionDetailsDTO.builder()
                .subscriptionDetails( cSubscriptionDetailsDTO )
                .servicePlanDetails( cServicePlanDetailsDTO )
                .alPremiumPlanDetails( alPremiumPlanDetailsDTO )
                .goodWillDetails(cGoodWillDetailsDTO)
                .mobileNetworkDetail(cMobileNetworkDetailDTO)
                .build();
    }

    @Override
    public ResServiceFeaturesDTO serviceFeatures(int pSubscriptionId) throws Exception {


        ServiceFeaturesDTO cServiceFeaturesDTO = ServiceFeaturesDTO.builder()
                .serviceFeatureId(null)
                .serviceFeatureName(null)
                .build();

        List<ServiceFeaturesDTO> alServiceFeaturesDTO = new ArrayList<>();
        alServiceFeaturesDTO.add(cServiceFeaturesDTO);

        com.exam.pjt.platform.toyota.dto.servicefeatures.BasicPlanDetailsDTO cBasicPlanDetailsDTO = com.exam.pjt.platform.toyota.dto.servicefeatures.BasicPlanDetailsDTO.builder()
                .servicePlanId(null)
                .servicePlanName(null)
                .appliedStatus(null)
                .expiryDate(null)
                .serviceFeatures(alServiceFeaturesDTO)
                .build();

        List<com.exam.pjt.platform.toyota.dto.servicefeatures.BasicPlanDetailsDTO> alBasicPlanDetails = new ArrayList<>();
        alBasicPlanDetails.add(cBasicPlanDetailsDTO);

        ServiceFeaturesDTO cServiceFeaturesDTOe = ServiceFeaturesDTO.builder()
                .serviceFeatureId(null)
                .serviceFeatureName(null)
                .build();

        List<ServiceFeaturesDTO> alServiceFeaturesDTOe = new ArrayList<>();
        alServiceFeaturesDTOe.add(cServiceFeaturesDTOe);

        com.exam.pjt.platform.toyota.dto.servicefeatures.PremiumPlanDetailsDTO cPremiumPlanDetailsDTO = com.exam.pjt.platform.toyota.dto.servicefeatures.PremiumPlanDetailsDTO.builder()
                .servicePlanId(null)
                .servicePlanName(null)
                .appliedStatus(null)
                .expiryDate(null)
                .serviceFeatures(alServiceFeaturesDTOe)
                .build();

        List<com.exam.pjt.platform.toyota.dto.servicefeatures.PremiumPlanDetailsDTO> alPremiumPlanDetails = new ArrayList<>();
        alPremiumPlanDetails.add(cPremiumPlanDetailsDTO);


        com.exam.pjt.platform.toyota.dto.servicefeatures.ServicePlanDetailsDTO cServicePlanDetailsDTO = com.exam.pjt.platform.toyota.dto.servicefeatures.ServicePlanDetailsDTO.builder()
                .basicPlanDetails(alBasicPlanDetails)
                .PremiumPlanDetails(alPremiumPlanDetails)
                .build();

        return ResServiceFeaturesDTO.builder()
                .servicePlanDetails( cServicePlanDetailsDTO )
                .build();
    }

    @Override
    public ResGetVehicleSubscriberInfoDTO getVehicleSubscriberInfo(int pSubscriptionId) throws Exception {
        return null;
    }

    @Override
    public ResProvHistoryDTO provHistory(ReqProvHistoryDTO pReqProvHistoryDTO) throws Exception {
        return null;
    }

    /**
     * 4.3.92 콜백 목록
     * @param pReqGetCallBackListDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResGetCallBackListDTO getCallBackList(ReqGetCallBackListDTO pReqGetCallBackListDTO) throws Exception {
        return null;
    }









}
