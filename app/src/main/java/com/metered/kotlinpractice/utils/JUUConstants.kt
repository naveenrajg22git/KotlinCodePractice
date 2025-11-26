package com.metered.kotlinpractice.utils

import android.os.Build

object JUUConstants {
    const val CONSTVAL = "Google.com"

    const val OTPKEY: String = "otp_key"
    const val LOCATION_REQUEST = 11
    const val ISDEFAULT_LANGUAGEISLOADED = "isdefault_languageisloaded"
    const val fl: Int = 1
    const val FIELDLABEL: Int = 1
    const val  MESSAGELABEL: Int = 2
    const val TERMS: Int = 3
    const val REJECT: Int = 0
    const val ACCEPT: Int = 1
    const val PRIORITY: Int = 1
    const val ADDRESS_PROOF: String = "2"
    const val DL_PURPOSECODE: String = "6"
    const val RC_PURPOSECODE: String = "2"
    const val VEHICLEPIC_PURPOSECODE: String = "18"
    const val VEHICLEPIC_INTERIOR: String = "34"
    const val FC_PURPOSECODE: String = "5"
    const val PERMIT_PURPOSECODE: String = "4"
    const val INSURANCE_PURPOSECODE: String = "3"
    const val EMISSION_PURPOSECODE: String = "6" // Document Code
    const val VEHICLETAX_PURPOSECODE: String = "31"
    const val PANCARD_DOCCODE: String = "7"
    const val PERSONAL_PURPOSECODE: String = "13"
    const val PAYMENT_QR_CODE: String = "37"
    const val DEFAULT_LANGCODE: Int = 3
    const val DEFAULT_CITYCODE: Int = 10000 //4
    const val DEFAULT_AGENCYCODE: Int = 4
    const val DEFAULT_LADIESPREFEREDCODE: Int = 3
    const val RESULT: Int = 100
    const val BACKGROUND_SERVICE_FLOW: Int = 400
    const val BACKGROUND_SERVICE_NO_RECORDS: Int = 401
    const val CUSTOMER_REFERRAL_CODE = 17
    const val STATE = "State"
    const val DISTRICT = "District"
    const val CITY = "city"
    const val E_PAYMENTS = "e_payments"
    const val BANKACCOUNT = "bankaccount"
    const val SMARTPHONE = "smartphone"
    const val GST = "gst"
    const val LEASED = "leased"
    const val GSTNUMBER = "gstnumber"
    const val DRIVER_STATUS = "driver_status"
    const val IS_SESSION_EXPIRED = "is_session_expired"
    const val GOOGLELANGUAGECODE = "googlelanguagecode"
    const val STOPRIDE_MSG = "stopride_msg"
    const val STOPRIDE_FLAG = "stopride_flag"
    const val DID = "did"
    const val DRIVER_NEW_NUMBER = "driver_new_number"
    const val WAIT_TIMEDELAY = "wait_timedelay"
    const val ODDHOURFROM = "oddhourfrom"
    const val ODDHOURTO = "oddhourto"
    const val REGULARDRIVINGHOURS = "regulardrivinghours"
    const val OFFONDUTY = "OFFONDUTY"
    const val HUB_OFFONDUTY = "hub_offonduty"
    const val HUB_INITIATE_RIDE = "hub_initiate_ride"
    const val INITIATE_OTPRIDE = "initiate_otpride"
    const val DRIVER_PHOTO_CHANGE = "driver_photo_change"
    const val DRIVERNAME = "drivername"
    const val DL_NUMBER = "dl_number"
    const val DL_DOB = "dl_dob"
    const val UPI_ID = "upi_id"
    const val DOCUMENT_MANDATORY = "document_mandatory"
    const val EMAIL_ID = "email_id"
    const val PERMISSION_GRANTED = "permission_granted"
    const val AMOUNT_END_RIDE = "amount_end_ride"
    const val ALTERNATENUMBER = "alternatenumber"
    const val GENDER = "gender"
    const val LADIES_ONLY = "ladies_only"
    const val AGENCY = "agency"
    const val AGENCY_OPTION = "agency_option"
    const val TCTEXT = "tctext"
    const val LOGIN_VEHICLE_DETAILS = "login_vehicle_details"
    const val LIECENSEDATA = "liecensedata"
    const val TYPEOFCASH = "typeofcash"
    const val VEHICLE_OWNERID = "vehicle_ownerid"
    const val ACTIVE_COUNTER = "active_counter"
    const val FREE_COUNTER = "free_counter"
    const val DISABLE_ACTIVECOUNTER = "disable_activecounter"
    const val OTP_VALIDATED = "otp_validated"
    const val STARTRIDE_FACECHECK = "startride_facecheck"
    const val STOP_RIDE = "stop_ride"
    const val API_STATUS = "api_status"
    const val HAMBERGUR_OPEN_CLOSE = "hambergur_open_close"
    const val TEMP_VEHICLE_OWNERID = "temp_vehicle_ownerid"
    const val DISTANCE = "distance"
    const val TIME_ELAPSED = "time_elapsed"
    const val VEHICLE_NO = "vehicle_no"
    const val TECHINAL_REASON = "techinal_reason"
    const val CUSTOMER_STOPRIDE_DRIVER = "customer_stopride_driver"
    const val AUTH_TOKEN = "token"
    const val BEARER = "Bearer "
    const val VEHICLEOWNERID = "vehicleownerid"
    const val TERMS_KEY = "terms_key"
    const val VEHICLE_TERMS = 2
    const val DRIVER_TERMS = 1
    const val RECEIVER_TAG = "receiver_tag"
    const val RECEIVER_CODE = "receiver_code"
    const val INVOICE_SENT = "invoice_sent"
    const val RECEIVER: String = "receiver"// Firebase service
    const val RIDES_LIST = "rides_list"
    const val AUTHORIZATION = "Authorization"
    const val TRANSACTION_CODE2 = "transaction_code2"
    const val EP_AMOUNT = "ep_amount"
    const val RIDE_STATUS = "ride_status"
    const val RESENDOTP_TIME = "resendotp_time"
    const val CANCELRIDE_ENABLE_TIME = "cancelride_enable_time"
    const val RESENDOTP_COUNTER = "resendotp_counter"
    const val USER_WHICH_SCREEN = "user_which_screen"
    const val CUSTOM_TOKEN = "custom_token"
    const val UID = "uid"
    const val SCREEN_SPECIFIC_PATH = "screenspecific/driver/"
    const val OTP_BASE_PATH = "otp_base_path"
    const val FIREBASEOTP = "firebaseotp"
    const val STORED_VERIFICATIONID = "storedVerificationId"
    const val NO_HUBS = "no_hubs"
    const val OUTSIDE_METROMITRA_SERVICE = "outside_metromitra_service"
    const val DRIVER_WILLINGMSG = "driver_willingmsg"
    const val PLANB_FLAG = "planb_flag"
    const val DRIVER_WILLINGMSG_CANCEL = "driver_willingmsg_cancel"
    const val DROP_ADDRESS = "drop_address"
    const val METROMITRA_INOUT_MSG = "metromitra_inout_msg"
    const val DASHBOARD_FLAG = "dashboard_flag"
    const val DASHBOARD_BALANCE_FLAG = "dashboard_balance_flag"
    const val VEHICLE_ARRIVE_ERROR = "vehicle_arrive_error"
    const val HUBID_MAP = "hubid_map"
    const val LOCATION_PINGSTARTTIME = "location_pingstarttime"
    const val LOCATION_INTERVAL = "location_interval"
    const val LOCATION_PINGENDTIME = "location_pingendtime"
    const val LOCATIONCHECK = "locationcheck"
    const val FRONTEND_SESSIONTIME = "frontend_sessiontime"
    const val LOCATIONPING = "locationping" //later comment becoz to call location api
    const val CANCELRIDE_APPLICABLE_HUBAPI = "cancelride_applicable_hubapi"
    const val LOCATION_DYNAMIC_FLAG = "location_dynamic_flag"
    const val BIDSCREEN = 1
    const val BIDSCREEN_6 = 5
    const val UPCOMINGSCREEN = 3
    const val UNPURCHASED_SCREEN = 4

    // Service ticket updation
    const val SERVICE_TICKETID_DL = 30
    const val SERVICE_TICKETID_ADDRESS = 35
    const val SERVICE_TICKETID_RC = 32
    const val SERVICE_TICKETID_PERMIT = 31
    const val SERVICE_TICKETID_VEHICLE_TAX = 33
    const val SERVICE_TICKETID_INSURANCE = 34
    const val SERVICE_TICKETID_PAN_NO = 40
    const val SERVICE_TICKETID_EMISSION_CERTIFICATE = 52
    const val SERVICE_TICKETID_VEHICLE_PICTURE = 55
    const val SERVICE_TICKETID_FC = 24
    const val SERVICE_TICKETID_CNG_FC = 54
    const val SERVICE_TICKETID_METER_CERTIFICATE = 53
    const val SERVICE_TICKETID_QRCODE = 56

    //Document Code
    const val DOCUMENT_CODE_DL = 1
    const val DOCUMENT_CODE_RC = 2
    const val DOCUMENT_CODE_PERMIT = 4
    const val DOCUMENT_CODE_VEHICLE_TAX = 31
    const val DOCUMENT_CODE_INSURANCE = 3
    const val DOCUMENT_CODE_EMISSION_CERTIFICATE = 6//puc
    const val DOCUMENT_CODE_PAN_NO = 7

    const val FRONT = 1
    const val BACK = 2
    const val FROM_WHERE = "fromwhere"
    const val BUY_AMOUNT = "buy_amount"
    const val BUYLEAD_SIDEMENU = "buylead_sidemenu"
    const val IMAGEPOSITION = "imageposition"
    const val IMAGEURI = "imageuri"
    const val IMAGE_POSITION = "imageposition"
    const val IMAGE_URI = "imageuri"
    const val BACK_IMAGE_URI = "back_image_uri"
    const val CROP_FRAGMENT = "cropimage"
    const val UPDATE_DOCUMENTS = "update_documents"
    const val UPDATE_ADDRESS = "update_address"
    const val UPDATE_DL = "update_dl"
    const val UPDATE_RC = "update_rc"
    const val UPDATE_EMISSION_CERTIFICATE = "update_emission_certificate"
    const val UPDATE_PERMIT = "update_permit"
    const val UPDATE_INSURANCE = "update_insurance"
    const val UPDATE_VEHICLE_TAX = "update_vehicle_tax"
    const val UPLOAD_PROFILE_DOCUMENT = "upload_profile_document"

    const val CURRENT_SCREEN = "current_screen"
    const val CURRENT_SCREEN_FRAGMENT = 0
    const val PUSH_NOTIFICATION_COUNT = "push_notification_count"
    const val UPDATE_QR_CODE = "update_qr_code"
    const val FORE_GROUND = "fore_ground"


    const val DL_FRONT_IMAGE = "dl_front_image"
    const val DL_BACK_IMAGE = "dl_back_image"

    const val RC_FRONT_IMAGE = "rc_front_image"
    const val RC_BACK_IMAGE = "rc_back_image"


    const val VEHICLEPIC_FRONT_IMAGE = "vehiclepic_front_image"
    const val VEHICLEPIC_BACK_IMAGE = "vehiclepic_back_image"


    const val ADDRESS_FRONT_IMAGE = "address_front_image"
    const val ADDRESS_BACK_IMAGE = "address_back_image"
    const val DASHBOARD_BACK_FLOW = "dashboard_back_flow"
    const val ATTACH_VEHICLE = 5 //attach vehicle flag 5
    const val MASTER_RATE_CARD = 5 //Master Rate Card flag 5
    const val DASHBOARD = 50

    //Login Flow T&C to Subscribe Fragment
    const val DAILY_SUBSCRIPTIONCHARGE = "dailysubscriptioncharge"
    const val DAILY_SUBSCRIPSTATUS = "dailySubscripStatus"
    const val DAILY_SUBSCRIPMD = "dailySubscripMd"
    const val POPUP_CONTENT_IMAGES = "popup_content_images"
    const val POPUP_CONTENT_NEEDED = "popup_content_needed"
    const val POPUP_CONTENT_TEXT = "popup_content_text"
    const val POPUP_CONTENT_IMMEDIATE = "popup_content_immediate"


    const val FORcity = 16
    const val RATEkmcity = 43
    const val RATEmincity = 44
    const val FREEDISTANCEcity = 42
    const val MINIMUMAMOUNTcity = 41
    const val CONVIENCE_CHARGE = 147
    const val CITYRIDE = 1
    const val AIRPORT = 3
    const val HOURLY = 2
    const val OUTSTATION = 4
    const val PERSON = 1
    const val SELFIE = 10
    const val DL = 2
    const val ADDRESSPROOF = 3
    const val RC = 4
    const val VEHICLEPIC = 55//changing 5 to 55
    const val PERMIT = 6
    const val BANK_ACCOUNT = 77//changing 7 to 77
    const val INSURANCE = 888
    const val VEHICLE_TAX = 999
    const val EMISSION = 15
    const val PERSONAL_DETAILS = 99
    const val VEHICLE_PIC_INTERIOR = 34
    const val QRCODE_IMAGE = 37


    const val DLCODE = "1"
    const val driverCODE = "17"
    const val driver = 4
    const val BUSINESSENTITYTYPECODE = 3
    const val IS_MOBILE_NUMBER_AUTHENTICATED = "is_mobile_number_authenticated"
    const val IS_VEHICLE_PICTURES_AUTHENTICATED = "is_vehicle_pictures_authenticated"
    const val IS_ADDRESS_DOCUMENTS_UPLOADED = "is_address_authenticated"
    const val IS_RC_DOCUMENTS_UPLOADED = "is_rc_authenticated"
    const val IS_FC_DOCUMENTS_UPLOADED = "is_fc_authenticated"
    const val IS_PERMIT_DOCUMENTS_UPLOADED = "is_permit_authenticated"
    const val IS_INSURANCE_DOCUMENTS_UPLOADED = "is_insurance_authenticated"
    const val IS_EMISSION_DOCUMENTS_UPLOADED = "is_emission_authenticated"
    const val IS_VEHICLETAX_DOCUMENTS_UPLOADED = "is_vehicletax_authenticated"
    const val IS_BANK_DOCUMENTS_UPLOADED = "is_bank_documents_uploaded"
    const val IS_OWNERSHIP_DOCUMENTS_UPLOADED = "is_ownership_documents_uploaded"
    const val IS_DL_DOCUMENTS_UPLOADED = "is_dl_documents_uploaded"
    const val IS_PERSON_DOCUMENTS_UPLOADED = "is_person_documents_uploaded"
    const val IS_LANGUAGE_SELECTED = "is_language_selected"
    const val LANGUAGE_ID_SELECTED = "language_id_selected"
    const val CHANGE_LANGUAGE_VERSION = "change_language_version"
    const val SERIAL_NUMBER = "serial_number"
    const val MOBILE_NUMBER = "mobile_number"
    const val COUNTRY_ISD_CODE = "country_isd_code"
    const val DEVICE_ID = "device_id"
    const val FIREBASE_PUSH_TOKEN = "firebase_push_token"
    const val driver_ID = "driver_id"
    const val NEW_DRIVER_ID = "new_driver_id"
    const val REGISTRATION_TERMS_CONDITION = "registration_terms_condition"
    const val DLNOFOR_REGISTRATION = "dlnofor_registration"
    const val LEADS_REMAINING = "leads_remaining"
    const val GST_NUMBER = "gst_number"
    const val UPDATE_ADDRESS_FRONT = "update_address_front"
    const val UPDATE_ADDRESS_BACK = "update_address_back"
    const val ADDRESS_SPINNER_ENABLE = "ADDRESS_SPINNER_ENABLE"
    const val ADDRESS_PROOF_DOCUMENTCODE = "Address_Proof_DocumentCode"
    const val TIME_TO_CANCEL = "time_to_cancel"
    const val ISMETERED = "ismetered"
    const val END_DISTANCE_MTR = "end_distance_mtr"
    const val BUISNESSTYPECODE = "buisnesstypecode"
    const val NONCITYRIDE8_RIDES = "noncityride8_rides"
    const val HOURLY_VEHICLE_REACHED = "hourly_vehicle_reached"
    const val OUTSTATION_VEHICLE_REACHED = "outstation_vehicle_reached"
    const val HOURLYGOODS_VEHICLE_REACHED = "hourlygoods_vehicle_reached"
    const val OUTSTATIONGOODS_VEHICLE_REACHED = "outstationgoods_vehicle_reached"
    const val ISOUTSTATION_RIDE = "isoutstation_ride"
    const val CITY_CODE = "city_code"
    const val CITY_NAME = "city_name"
    const val VEHICLE_ID = "vehicle_id"
    const val RIDEID = "rideid"
    const val QOUTE_ID = "qoute_id"
    const val INITIAL_INVOICE_FLOW = "initial_invoice_flow"
    const val IS_DRIVER_REGISTERED = "is_driver_registered"
    const val ISTERMSACCEPTED = "istermsaccepted"
    const val ISDOCUMENTSUBMITTED = "isdocumentsubmitted"
    const val FROM_ROOT_PERSON: String = "from_root_person"
    const val FROM_ROOT_DL: String = "from_root_dl"
    const val FROM_ROOT: String = "from_root"
    const val ATTACH_VEHICLE_ATTACHMENT: String = "attach_vehicle_attachment"
    const val BUSSINESSCODE: String = "bussinesscode"
    const val BUSSINESS_TYPE_CODE: String = "bussiness_type_code"
    const val RIDE_TYPECODE: String = "ride_typecode"
    const val RIDECODE: String = "ridecode"
    const val IS_PROCEED_ATTACHMENT: String = "is_proceed_attachment"
    const val IS_DRIVER_ATTACHED: String = "is_driver_attached"
    const val IS_DRIVER_VEHICLE_ATTACHED: String = "is_driver_vehicle_attached"
    const val VEHICLE_ATTACHMENT: String = "vehicle_attachment"
    const val VEHICLE_DETAILS: String = "vehicle_details"
    const val PLACE_OPERATION: String = "place_operation"
    const val OTHER_DETAILS: String = "other_details"
    const val SERVICELINE: String = "serviceline"
    const val MASTER_CITYRIDE: String = "master_cityride"
    const val MASTER_OUTSTATION_RIDE: String = "master_outstation_ride"
    const val MASTER_GOODS_RIDE: String = "master_goods_ride"
    const val DESTINATION_TYPE: String = "destination_type"
    const val VEHICLETYPE_CODE: String = "vehicletype_code"
    const val UPDATE_VEHICLE_DOC_CODE: String = "update_vehicle_doc_code"
    const val UPDATE_EXISTING_DOC: String = "update_existing_doc"
    const val UPDATE_DL_HOLD: String = "dl_hold"
    const val UPDATE_RC_HOLD: String = "rc_hold"
    const val UPDATE_ADDRESS_PROOF_HOLD: String = "address_proof_hold"
    const val UPDATE_PROFILE_HOLD: String = "profile_hold"
    const val ISAC: String = "isac"
    const val ISMETER: String = "ismeter"
    const val VEHICLE_MAKE: String = "vehicle_make"
    const val VEHICLE_MODEL: String = "vehicle_model"
    const val FUEL_MODEL: String = "fuel_model"
    const val VEHICLE_NUMBER: String = "vehicle_number"
    const val REFERRAL_CODE: String = "referral_code"
    const val VEHICLE_STATUS: String = "vehicle_status"
    const val RIDE_DESTINATION: String = "ride_destination"
    const val SOSNUMBER: String = "sosnumber"
    const val LOGIN_DATASTORED: String = "login_datastored"
    const val IS_LOGOUTSUCCESS = "logoutsuccessfull"
    const val LANGUAGE_CODE = "language_code"
    const val FIREBASE_PUSHNOTIFICATION_TOKEN = "firebase_pushnotification_token"

    const val MAXPERKMCHARGE: String = "maxperkmcharge"
    const val MAXPERMINUTECHARGE: String = "maxperminutecharge"
    const val MINPERKMCHARGE: String = "minperkmcharge"
    const val MINPERMINUTECHARGE: String = "minperminutecharge"
    const val MINFREEDISTANCE: String = "minfreedistance"
    const val MINIMUMAMOUNTLIMIT: String = "minimumamountlimit"
    const val MINIMUMCONVIENCEVALUE: String = "minimumconviencevalue"

    const val RIDE_DIRECTIONS: String = "ride_directions"
    const val DRIVER_HOME_SCREEN: String = "driver_home_screen"
    const val ISTRACKING_SCREEN: String = "istracking_screen"
    const val INVOICE_SCREEN: String = "invoice_screen"
    const val INITIAL_INVOICE_SCREEN: String = "initial_invoice_screen"
    const val INVOICE_SCREEN_DONE: String = "invoice_screen_done"
    const val INVOICE_OBJECT: String = "invoice_object"
    const val ENDRIDE_OBJECT: String = "endride_object"
    const val BUYLEAD_PAID_ADDRESS: String = "buylead_paid_address"

    const val MINIMUMAMOUNT: String = "minimumamount"
    const val MINDISTANCE: String = "mindistance"
    const val RATEKM: String = "ratekm"
    const val RATEMIN: String = "ratemin"
    const val CONVIENCEVALUE: String = "conviencevalue"

    const val ISPROFILE = "isprofile"
    const val PRIORITY_CODE = "priority"
    const val PRIORITY_NEXT = "priority_next"
    const val PRIORITY_RECEIVER_CODE: Int = 400 // PRIORITY_RECEIVER_CODE
    const val PRIORITY_RECEIVER: String = "priority_receiver"// PRIORITY_RECEIVER service
    const val VC = "vc"
    const val PENDING_AMOUNT = "pending_amount"
    const val IS_ABOUTUS = "is_aboutUs"
    const val ACCOUNT_BALANCE = "account_balance"
    const val RECHARGE_AMOUNT = "Recharge_Amount"
    const val SCREEN_NAME = "ScreenName"
    const val DASHBOARD_HOME = "home"
    const val CURRENCY_SYMBOL = "currency_symbol"
    const val EXTRAS = "extras"
    const val DRIVERTCURL = "drivertcurl"
    const val PRIVACY_POLICYURL = "privacy_policyurl"
    const val ISSUBSCRIBED_TONAGARA = "isSubscribedToNagara"
    const val ISPROMPT_UPDATE = "isprompt_update"

    //Driver Language
    const val ENGLISH_LANGUAGE = "en"
    const val KANNADA_LANGUAGE = "kn"
    const val HINDI_LANGUAGE = "hi"
    const val TAMIL_LANGUAGE = "ta"
    const val GUJARAT_LANGUAGE = "gu"
    const val TELUGU_LANGUAGE = "te"
    const val BENGALI_LANGUAGE = "bn"
    const val MALAYALAM_LANGUAGE = "ml"
    const val MARATHI_LANGUAGE = "mr"
    const val PUNJABI_LANGUAGE = "pa"
    const val KASHMIR_LANGUAGE = "ks"
    const val ORIYA_LANGUAGE = "or"
    const val INDIA = "_IN"


    const val VEHICLE_DOCUMENT_SUBMITTED = "vehicle_document_submitted"
    const val CHECKFORADDREPROOF = "checkforaddreproof"

    const val QR_CODE_IMAGE = "qr_code_image"
    const val QR_CODE_IMAGE_UPLOADED = "qr_code_image_uploaded"
    const val DL_MANDATORY = "dl_mandatory"
    const val ADDRESS_MANDATORY = "address_mandatory"
    const val PHOTO_MANDATORY = "photo_mandatory"
    const val QR_CODE_MANDATORY = "qr_code_mandatory"
    const val RC_MANDATORY = "rc_mandatory"
    const val VEHICLE_PIC_MANDATORY = "vehicle_pic_mandatory"
    const val EMISSION_MANDATORY = "emission_mandatory"
    const val PERMIT_MANDATORY = "permit_mandatory"
    const val VEHICLETAX_MANDATORY = "vehicletax_mandatory"
    const val INSURANCE_MANDATORY = "insurance_mandatory"
    const val OTHER_DRIVER_VEHICLE_DOCS = "other_driver_vehicle_docs"
    const val OTHER_DRIVER_VEHICLE_TYPE = "other_driver_vehicle_type"
    const val UPLOADED_DOCS = "uploaded_docs"
    const val DRIVER_VEHICLE_DOCS = "driver_vehicle_docs"
    const val ADDRESSPROOF_FRONT = "addressproof_front"
    const val ADDRESSPROOF_BACK = "addressproof_back"

    const val ADDRESSPROOF_FRONT_TEMP = "addressproof_front_temp"
    const val ADDRESSPROOF_BACK_TEMP = "addressproof_back_temp"

    const val DL_FRONT = "dl_front"
    const val DL_BACK = "dl_back"

    const val DL_FRONT_TEMP = "dl_front_temp"
    const val DL_BACK_TEMP = "dl_back_temp"

    const val RC_FRONT = "rc_front"
    const val RC_BACK = "rc_back"

    const val RC_FRONT_TEMP = "rc_front_temp"
    const val RC_BACK_TEMP = "rc_back_temp"

    const val FC_FRONT = "fc_front"


    const val PERMIT_FRONT = "permit_front"


    const val INSURANCE_FRONT = "insurance_front"
    const val EMISSION_FRONT = "emission_front"

    const val VEHICLETAX_FRONT = "vehicletax_front"
    const val VEHICLEOWN_FRONT = "vehicleown_front"

    const val VEHICLE_FRONT_TEMP = "vehicle_front_temp"
    const val VEHICLE_BACK_TEMP = "vehicle_back_temp"

    const val ACCOUNT_FRONT = "account_front"

    const val PERSON_PHOTO = "person_photo"

    const val VEHICLE_PIC_FRONT = "vehicle_pic_front"
    const val VEHICLE_PIC_BACK = "vehicle_pic_back"
    const val VEHICLE_PIC_INTERIOR_FRONT = "vehicle_pic_interior_front"
    const val VEHICLE_PIC_INTERIOR_BACK = "vehicle_pic_interior_back"
    const val RIdE_ID = "ride_id"
    const val ENOUGH_RIDES_ONDUTY = "enough_rides_onduty"
    const val ENOUGH_BALANCE = "enough_balance"
    const val PAYMENT_GATEWAY_CASE = "payment_gateway_case"
    const val penalty = "penalty"
    const val SAVE_TIMETO_PICKUP_CANCEL = "save_timeto_pickup_cancel"
    const val SAVE_TIMETO_PICKUP_CANCEL1 = "save_timeto_pickup_cancel1"
    const val HOURLY_TIMETO_PICKUP_CANCEL = "hourly_timeto_pickup_cancel"
    const val OUSTATION_TIMETO_PICKUP_CANCEL = "oustation_timeto_pickup_cancel"
    //        const val OPERATORID_DEFAULT = 6
    const val OPERATORID_AUTO_METRO_MITRA = 8//MetroMitra 2,esamudaay 7 ,Pune 6,elsalvador 3
    //Profile Edit Document Upload Flow
    const val EXISTING_DOCUMENT = "existing_document"
    const val FIELDCOUNT = "fieldcount"
    const val MESSAGECOUNT = "messagecount"
    const val FIELDID_LANGCOUNT = "fieldid_langcount"
    const val MESSAGEID_LANGCOUNT = "messageid_langcount"
    const val REFERALL_CODE = "referral_code"
    const val REFERALL_CODE_PLAYSTORE = "referall_code_playstore"

    const val TIDVALIDATE = 301
    const val SIDVALIDATE = 986148
    const val TIDSUBMIT = 401
    const val SIDSUBMIT = 986148
    const val TID_INITIATE_RIDE = 701
    const val SID_INITIATE_RIDE = 123
    const val GETLANGUAGEAPICODE = 1
    const val SENDLANGUAGEAPICODE = 2
    const val GETCOUNTRYLIST = 3
    const val VALIDATEOTP = 5
    const val RESENDOTP = 6
    const val GETSTATELIST = 7
    const val GETDISTRICTLIST = 8
    const val GETCITYLIST = 9
    const val POSTREGESTRATION = 10
    const val POSTUPLOADADDRESSPROOF = 11
    const val POSTACCEPTTERMS = 12
    const val POSTDOCUMENTTYPES = 13
    const val POSTUPLOADDL = 14
    const val POSTUPLOADPERSONALPHOTO = 15
    const val DRIVER_PROFILE = 16
    const val DRIVER_CANCEL_RIDE = 19
    const val DRIVER_KOOKO_CALL = 20
    const val DRIVER_SOS_NUMBER = 21
    const val BANK_DETAILS_ERROR = 40
    const val EMAIL_DETAILS_ERROR = 41
    const val SUBSCRIPTION_ERROR = 42
    const val DRIVER_ACCOUNT_BAL = 22
    const val DRIVER_ACCOUNT_TRANSACTION = 23
    const val DRIVER_QOUTE_WITHDRAWAL = 24
    const val DRIVER_NOT_INTERESTED = 25
    const val RIDE_DIRECTION_API = 26
    const val VEHICLE_ARRIVE = 27
    const val DRIVER_CONFIRM_CANCEL_RIDE = 28
    const val DRIVER_FACE_VALIDATION = 29
    const val PAST_RIDES = 34
    const val MORE_PAST_RIDES = 35
    const val END_RIDE_SUBMIT_API = 30
    const val REDUCTION_REASON = 31
    const val ADDITIONAL_REASON = 32
    const val SENDING_INVOICE = 33
    const val CASH_PAYMENT_CONFIRMATION = 34
    const val VALIDATETOKEN = 35
    const val VALIDATETOKEN_NUM = 36
    const val ABOUTUS_TERMS = 38
    const val VEHICLE_VERIFICATION = 42
    const val PRIVACY_POLICY = 49
    const val SERVICE_TICKET = 101
    const val GET_VEHICLE_DOCUMENT = 102
    const val GET_VEHICLE_INFO = 103
    const val LATITUDE = "latitude"
    const val LONGITUDE = "longitude"
    const val BEARING = "bearing"
    const val ACCURACY = "accuracy"
    const val RIDE_DETAILS = "ride_details"
    const val SHOULD_SHOWBOTTOMSHEET = "should_showbottomsheet"
    const val result: Int = 100 // Firebase service
    const val resultCode: Int = 200 // Firebase service

    // Driver is in which screen
    const val BID_SCREEN = 201
    const val CUSTOMER_TRACKING = 101
    const val CUSTOMER_STOPPED_RIDE = 95
    const val FLOATING_ICON_STOP = 1011
    const val INVOICE_TRANSACTION_REF = 102
    const val INVOICE_TRANSACTION_VAL = "invoice_transaction_val"
    const val FIREBASE_BACKGROUND_SCREEN = "firebase_background_screen"
    const val FIREBASE_PUSH_NOTIFICATION = "firebase_push_notification"
    const val QOUTE_REJECT_MSG = "qoute_reject_msg"
    const val FIREBASE_LISTENING_FLAG = "firebase_listening_flag"
    const val ENDRIDE_DIALOGSHOW = "endride_dialogshow"
    const val UPCOMING_TAB = 5
    const val DIALY_SUBSCRIPTION_SESSION_END = 701
    const val DIALY_SUBSCRIPTION_SESSION = 702
    const val HUB_DIALY_SUBSCRIPTION = 5001
    const val UPCOMING_8 = 8
    const val ONGOING_TAB = 21
    const val DASHBOARD_TRACKING = 22
    const val RIDE_CANCELLED = 51 // ride is cancelled from and receiving Daf 50  Dam 6
    const val ADDITIONAL_BUYLEAD = 201
    const val ACCOUNT_BALANCE_CHECK = 202
    const val RIDE_REQUEST_PACKAGE = 203
    const val DRIVER_MOBILE_NUMBER_CHANGE = 204
    const val UPLOAD_CITY_RIDE_DETAILS = 205
    const val GET_CITY_RIDE_DETAILS = 206
    const val UPDATE_MASTER_RATE_CARD = 207
    const val BINARY_PATH_CONVERSION = 208
    const val GET_EPAYMENT_STATEMENT = 209
    const val GET_EPAYMENT_DETAILED_STATEMENT = 210
    const val GET_COMPLETE_STATEMENT = 211
    const val GET_EMAILID = 212
    const val DRIVER_FEED_BACK = 213
    const val UPLOADOUTSTATION_RIDEDETAILS = 214
    const val GET_GOODSDATA = 215
    const val UPDATE_GOODSDATA = 216
    const val RIDE_RESPONSEBY_RIDEID = 217
    const val GET_QUOTEREQUEST = 218
    const val BUY_RIDEREQUEST = 219
    const val END_DUTYREQUEST = 220
    const val INITIALINVOICE_DATAREQUEST = 221
    const val INVOICE_SUBMITREQ = 222
    const val GET_PERSONALDETAILS = 223
    const val UPDATE_PERSONALDETAILS = 224
    const val UPLOAD_OUTSTATIONRIDEDETAILS = 225
    const val GET_OUTSTATIONDATA = 226
    const val UPDATE_OUTSTATIONDATA = 227
    const val GET_BANKDETAILS = 228
    const val GET_ADDRESSDETAILS = 229
    const val GET_TAXDETAILS = 230
    const val UPDATE_BANKREQ = 231
    const val PANCARD_UPLOADREQ = 232
    const val UPLOAD_PERSONPICTURE = 233
    const val CHECK_FORCOMPARE = 234
    const val START_RIDEREQUEST = 235
    const val GETCUSRATE_REASONREQ = 236
    const val BALANCE_CHECK_API = 237
    const val LOGIN_REQUEST = 238
    const val CHECK_TERMS = 239
    const val CHECK_VEHICLETERMS = 240
    const val CHECK_LOGINUPDATE = 241
    const val POST_DECLINETERMS = 242
    const val POST_HOURLY_RATECARD = 245
    const val IMAGEPICKER_WIDTH = 1500
    const val IMAGEPICKER_HEIGHT = 1500


    //My rides ActiveFlow
    const val ACTIVE_RIDE_CITYRIDE = "active_ride_cityride"
    const val TRANSACTION_REFNO = "transaction_refno"
    const val INVOICE_PAYMENTYPECODE = "invoice_paymentypecode"
    const val AMOUNT_COLLECTED = "amount_collected"
    const val BUS_RIDETYPECODE = "bus_ridetypecode"
    const val RIDESTATUS_CODE = "ridestatus_code"
    const val STARTRIDE_SCREEN_FLOW = "startride_screen_flow"
    const val DAF_FLAG = "dam_flag"
    const val VEHICLEARRIVE_ENABLE = "vehiclearrive_enable"
    const val END_DUTYSTATUS = "end_dutystatus"
    const val PICKUPADDRESS = "pickupAddress"
    const val DROPPOINTADDRESS = "droppointaddress"
    const val METROZONESEARCH = "metroZoneSearch"
    const val HUBNAMELIST = "hubnameList"
    const val HUBIDLIST = "hubidList"
    const val FROMDISTANCE = "fromdistance"
    const val TODISTANCE = "todistance"
    val manufacturer = Build.MANUFACTURER // Manufacturer name (e.g., "vivo" for Vivo devices)
    val model = Build.MODEL // Device model (e.g., "Vivo XYZ")
    val osVersion = Build.VERSION.SDK_INT // Android OS version
    const val DRIVER_QUEUE_TIME = "driver_queue_time"
    const val DRIVER_PROFILE_PIC = "driver_profile_pic"

/*    const val BASE_URL = BuildConfig.ENDPOINT_BASE_URL
    const val METRO_MITRA_BASE_URL = BuildConfig.METRO_MITRA_BASE_URL
    const val TRACKING_URL = BuildConfig.TRACKING_URL*/

    /*
     * development jmdevndrvreg_jwt
     * Base url + Jwt Token(method) + alias name + endpoint
     */

    /* const val DRV_REGISRTATION_JWT = "jmdevndrvreg_jwt/" // without token
     const val DRV_REGISRTATION = "jmdevndrvreg/" // with token
     const val DRV_LOGIN_JWT = "jmdevndrvlogin_jwt"
     const val DRV_LOGIN = "jmdevndrvlogin"
     const val DRV_VEHICLE_REG = "jmdevnvehreg"
     const val DRV_EDIT_JWT = "jmdevndrvedit_jwt"
     const val DRV_EDIT = "jmdevndrvedit"
     const val DRV_INVOICE = "jmdevpdrvgeninvoice"
     const val RIDE_REQGET = "jmdevnridereqget/"
     const val DRV_REGISTRATION_P = "jmdevpdrvreg"
     const val DRV_QUOTE = "jmdevnprovidequote"
     const val PRODUCER_KAFKA = "jmdevpproducer"
     const val DRV_BID = "jmdevndrvbid"
     const val CANCEL_RIDE = "jmdevpdrvcancelride"
     const val ACCOUNT = "jmdevnaccount"
     const val BALANCE_ACCOUNT = "account"
     const val PAYMENT_GATEWAY = "jmdevppaymentgateway"
     const val TRANSACTION = "jmdevntransaction"
     const val QUOTE_WITHDRAWAL = "jmdevpquotewithdrawal"
     const val RIDE_DIRECTION = "jmdevpgetridedirections"
     const val VEHILE_ARRIVE = "jmdevpvehiclearrived_jwt"
     const val START_RIDE = "jmdevpstartride"
     const val PERMISSION_HELPLINE = "jmdevpstartride_jwt"
     const val PAST_RIDE = "jmdevpdrvpastrides"
     const val RATING = "jmdevnduringridedrv"
     const val ENDRIDE = "jmdevpendride"
     const val CASH_CONFIRMATION = "jmdevpdcashpayment"
     const val FEEDBACK_SUBMIT = "jmdevndrvfeedback"
     const val JWT_TOKEN = "jmdevnwebtokens_jwt"
     const val DRV_PRIVACY_POLICY = "jmdevnridedirections"
     const val QUOTE_VALIDITY_LOGIN = "jmdevncusquoterecieve"
     const val QUOTE_DETAILS_LOGIN = "jmdevpdrvgetride"
     const val GET_RIDE_DETAILS = "jmdevpdrvgetride"
     const val BINARY_FILE_DATA = "jmdevnvehreg"
     const val SUPPORT_SERVICE_TICKET = "jmdevpsupoorts"
     const val RIDE_REQ_PACKAGE = "jmdevpbuylead"
     const val ADDITIONAL_BUY_LEAD = "jmdevpbuylead"
     const val DRV_CUSTOM_TOKEN = "jmdevpsupoorts"
     const val GENERATE_TOKEN = "jmdevpfbtoken_jwt"
     const val BUY_LEAD_REQUEST = "jmdevpbuylead"
     const val SOS_CALL = "jmdevpsosdriver"
     const val GET_INITIAL_QUOTE = "providequote"
     const val LASTMILE = "jmdevplastmile"
     const val HUB_LOGIN = "jmdevphublogin"
     const val HUB_DRIVERQUEUE = "jmdevpdriverqueue"
     const val HUB_ENDRIDE = "jmdevpendride"
     const val LST_ORDER_CONFIRMATION = "jmdevplstorderconfirmation"
     const val GET_QR_CODE = "jmdevpchatbototpvalidation"
     const val DRIVER_INITIATE = "jmdevplstdriverride"*/

    /**
     * production jmprodndrvreg
     */
    const val GET_BANK_DETAILS = "station_information.json"
    const val DRV_REGISRTATION_JWT = "jmprodndrvreg_jwt/" // without token
    const val DRV_REGISRTATION = "jmprodndrvreg/" // with token jmdevpdrvreg
    const val DRV_LOGIN_JWT = "jmprodndrvlogin_jwt"
    const val DRV_LOGIN = "jmprodndrvlogin"
    const val DRV_VEHICLE_REG = "jmprodnvehreg"
    const val DRV_EDIT_JWT = "jmprodndrvedit_jwt"
    const val DRV_EDIT = "jmprodndrvedit"
    const val DRV_INVOICE = "jmprodpdrvgeninvoice"
    const val DRV_REGISTRATION_P = "jmprodpdrvreg"
    const val DRV_QUOTE = "jmprodnprovidequote"
    const val PRODUCER_KAFKA = "jmprodpproducer"
    const val DRV_BID = "jmprodndrvbid"
    const val CANCEL_RIDE = "jmprodpdrvcancelride"
    const val ACCOUNT = "jmprodnaccount"
    const val BALANCE_ACCOUNT = "jmprodnaccount"
    const val PAYMENT_GATEWAY  = "jmprodppaymentgateway"
    const val TRANSACTION  = "jmprodntransaction"
    const val QUOTE_WITHDRAWAL  = "jmprodpquotewithdrawal"
    const val RIDE_DIRECTION  = "jmprodpgetridedirections"
    const val VEHILE_ARRIVE  = "jmprodpvehiclearrived"
    const val START_RIDE  = "jmprodpstartride"
    const val PERMISSION_HELPLINE  = "jmprodpstartride_jwt"
    const val PAST_RIDE  = "jmprodpdrvpastrides"
    const val RATING  = "jmprodnduringridedrv"
    const val ENDRIDE  = "jmprodpendride"
    const val BUY_LEAD_REQUEST = "jmprodpbuylead"
    const val CASH_CONFIRMATION = "jmprodpdcashpayment"
    const val FEEDBACK_SUBMIT = "jmprodndrvfeedback"
    const val JWT_TOKEN = "jmprodnwebtokens_jwt"
    const val DRV_PRIVACY_POLICY = "jmprodnridedirections"
    const val QUOTE_VALIDITY_LOGIN = "jmprodncusquoterecieve"
    const val QUOTE_DETAILS_LOGIN = "jmprodpdrvgetride"
    const val GET_RIDE_DETAILS = "jmprodpdrvgetride"
    const val BINARY_FILE_DATA = "jmprodnvehreg"
    const val SUPPORT_SERVICE_TICKET = "jmprodpsupoorts"
    const val RIDE_REQ_PACKAGE = "jmprodpbuylead"
    const val ADDITIONAL_BUY_LEAD = "jmprodpbuylead"
    const val DRV_CUSTOM_TOKEN = "jmprodpsupoorts"
    const val GENERATE_TOKEN = "jmprodpfbtoken"
    const val SOS_CALL = "jmprodpsosdriver"
    const val GET_INITIAL_QUOTE = "jmprodnprovidequote"
    const val LASTMILE = "jmprodplastmile"
    const val HUB_LOGIN = "jmprodphublogin"
    const val HUB_DRIVERQUEUE = "jmprodpdriverqueue"
    const val HUB_ENDRIDE = "jmprodpendride"
    const val LST_ORDER_CONFIRMATION = "jmprodplstorderconfirmation"
    const val GET_QR_CODE = "jmprodpchatbototpvalidation"
    const val DRIVER_INITIATE = "jmprodplstdriverride"

    //driver/jmdevndrvreg
    const val GET_ALLLANGUAGES = DRV_REGISRTATION_JWT + "jmdevndrvreg/getallapplanguage"
    const val POST_LANGUAGECODE = DRV_REGISRTATION_JWT + "jmdevndrvreg/getlabelsbylangcode"
    const val GET_COUNTRYLIST = DRV_REGISRTATION_JWT + "jmdevndrvreg/getcountrylist"
    const val POST_SENDMOBILENUMBER = DRV_REGISRTATION_JWT + "jmdevndrvreg/sendotp"
    const val POST_CHANGE_MOBILE_NUMBER = DRV_EDIT + "/jmdevndrvedit/request_otp"// JRD-399
    const val POST_UPDATE_MOBILE_NUMBER = DRV_EDIT + "/jmdevndrvedit/update_mobileno"// JRD-400
    const val POST_VALIDATEOTP = DRV_REGISRTATION_JWT + "jmdevndrvreg/validateotp"
    const val GET_STATELIST = DRV_REGISRTATION_JWT + "jmdevndrvreg/statedistrictcity/getstates"
    const val POST_DISTRICTLIST =
        DRV_REGISRTATION_JWT + "jmdevndrvreg/statedistrictcity/getdistricts"
    const val POST_CITYLIST = DRV_REGISRTATION_JWT + "jmdevndrvreg/statedistrictcity/getcities"
    const val POST_REGISTRATION = DRV_REGISRTATION_JWT + "jmdevndrvreg/drivertempregister"
    const val POST_UPLOAD_ADDRESSPROOF = DRV_REGISTRATION_P + "/jmdevpdrvreg/uploaddocs"
    const val POST_ACCEPTTERMS = DRV_REGISRTATION + "jmdevndrvreg/tcstatus"
    const val POST_ADDRESSTYPES = DRV_REGISRTATION + "jmdevndrvreg/getdoclist"

    //DL upload and driver photo upload
    const val POST_UPLOAD_DL = DRV_REGISTRATION_P + "/jmdevpdrvreg/upload_dl"
    const val POST_UPLOAD_driver_PHOTO = DRV_REGISTRATION_P + "/jmdevpdrvreg/upload_profile_pic"
    const val COMPARE_IMAGES = DRV_REGISTRATION_P + "/jmdevpdrvreg/compare"
    const val COMPARE_IMAGES1 = DRV_REGISTRATION_P + "/jmdevpdrvreg/compare?"

    const val DRIVER_LOGIN = DRV_LOGIN + "/jmdevndrvlogin/login"
    const val CHECK_TCCHECK = DRV_LOGIN_JWT + "/jmdevndrvlogin/tandcCheck"
    const val CHECK_TCCHECK_VEHICLE = DRV_LOGIN_JWT + "/jmdevndrvlogin/vowtandcCheck"
    const val POST_FACE_VALIDATION_REQUIREMENT = DRV_LOGIN_JWT + "/jmdevndrvlogin/faceValidation"
    const val POST_ACCEPTTERMS_CHECK = DRV_LOGIN + "/jmdevndrvlogin/tandcAccept"
    const val POST_ACCEPVEHICLETTERMS_CHECK = DRV_LOGIN + "/jmdevndrvlogin/vowtandcAccept"
    const val POST_RIDE_STATUS = DRV_LOGIN + "/jmdevndrvlogin/vowtandcAccept"
    const val POST_RIDE_REQUEST = DRV_LOGIN + "/jmdevndrvlogin/getrideinfo"//JRD 246
    const val POST_SUSPENTION = DRV_LOGIN + "/jmdevndrvlogin/suspensionValidation"
    const val POST_GET_RIDE_INFO_API = DRV_LOGIN + "/jmdevndrvlogin/get_reinstalled_rideinfo"
    const val POST_DAILY_SUBSCRIPTION_API = DRV_LOGIN + "/jmdevndrvlogin/dailySubscription"
    const val POST_FIRST_TIME_LOGIN_API = DRV_LOGIN + "/jmdevndrvlogin/firstTimeLoginCheck"
    const val POST_LOGIN_UPDATE_API = DRV_LOGIN + "/jmdevndrvlogin/firstTimeLoginUpdate"
    const val POST_VEHICLE_VERIFICATION = DRV_LOGIN + "/jmdevndrvlogin/verifyVehicle"
    const val POST_RIDE_INFO_REINSTALL =
        DRV_LOGIN + "/jmdevndrvlogin/get_reinstalled_rideinfo" // JRD-318

    const val POST_ACCEPTTERMS_VEHICLE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/commonvehicle/TCaccept"
    const val POST_DECLINETERMS_VEHICLE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/commonvehicle/TCreject"
    const val POST_VEHICLEBYTYPE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/business/getbybusinesstypecode"
    const val POST_REFERRAL_CODE = DRV_VEHICLE_REG + "/jmdevnvehreg/verifyreferralcode"
    const val PING_API = "/"
    const val GET_VEHICLE_MAKE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/vehiclemake/getbybusinesstypecode"
    const val GET_FUEL_TYPE = DRV_VEHICLE_REG + "/jmdevnvehreg/fuel/getrequired"
    const val GET_BODY_TYPE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/vehicletype/getbyvehiclemodelcode"
    const val POST_VEHICLEMODEL_MAKECODE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/vehiclemodel/getbyvehiclemakecode"
    const val POST_VEHICLEDATA =
        DRV_VEHICLE_REG + "/jmdevnvehreg/commonvehicle/addnewvehicle"//124
    const val GET_VEHICLESTATE = DRV_VEHICLE_REG + "/jmdevnvehreg/statedistrictcity/getstates"
    const val POST_DISTRICTLIST_VEHICLE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/statedistrictcity/getdistricts"
    const val POST_CITYLIST_VEHICLE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/statedistrictcity/getcities"
    const val POST_UPLOADDOCUMENTS = DRV_VEHICLE_REG + "/jmdevnvehreg/vehicledocumentstemp/add"
    const val POST_CITYRIDE_DETAIL =
        DRV_VEHICLE_REG + "/jmdevnvehreg/commonvehicle/addcityridemasterratecardtemp"
    const val POST_OUTSTATIONRIDE_DETAIL =
        DRV_VEHICLE_REG + "/jmdevnvehreg/outstationmasterratecardtemp/add"
    const val POST_MIN_MAX_VALUE =
        DRV_VEHICLE_REG + "/jmdevnvehreg/vehiclemodel/md_cityridemaxandminrateoverridedetails"
    const val POST_BANK_DETAILS =
        DRV_VEHICLE_REG + "/jmdevnvehreg/get/bankdetails" // ifsc code validate
    const val GET_EMAIL_ID = DRV_VEHICLE_REG + "/jmdevnvehreg/get/emailid"

    const val POST_CITY_RIDE_LIMITS = DRV_QUOTE + "/jmdevnprovidequote/charges/getratelimits"
    const val POST_QUOTE_REQUEST = DRV_QUOTE + "/jmdevnprovidequote/vehiclequote/getinitialbids"


    const val POST_UPDATE_LOCATION = PRODUCER_KAFKA + "/jmdevpproducer/produce/kafka"//internal
    const val POST_VALIDATE_BID = PRODUCER_KAFKA + "/jmdevpproducer/produce/kafka"
    const val POST_BID_SUBMIT = PRODUCER_KAFKA + "/jmdevpproducer/produce/kafka"

    const val CHECK_BALANCE = BALANCE_ACCOUNT + "/account/accountBalanceCheck" // Production

    const val POST_BID_VALUES = GET_INITIAL_QUOTE + "/providequote/vehiclequote/getinitialbids" // Production
    //Driver Bid
    const val POST_CONFIRM_RIDE_STATUS =
        DRV_BID + "/jmdevndrvbid/elgibledriver/confqoirm_riderequest"// JRD-240
    const val POST_GET_RIDE_REQUEST = DRV_BID + "/jmdevndrvbid/ride/getriderequest" // Jrd 229
    const val POST_NOT_INTERESTED_RIDEID = DRV_BID + "/jmdevndrvbid/ride/deleteriderequest"

    const val POST_BUY_REQUEST = BUY_LEAD_REQUEST + "/jmdevpbuylead/buylead"// Production

    //drv edit without jwt token
    const val POST_EARLIER_COMPLAINTS = DRV_EDIT + "/jmdevndrvedit/getearliercomplaint"
    const val POST_SUPPORT_TICKETS = DRV_EDIT + "/jmdevndrvedit/earliersupportticket"
    const val POST_SUBMIT_TICKETS = DRV_EDIT + "/jmdevndrvedit/submitcomplaint"
    const val POST_END_DUTY = DRV_EDIT + "/jmdevndrvedit/end_duty"
    const val POST_GET_PROFILE_DATA = DRV_EDIT + "/jmdevndrvedit/getprofileinfo"
    const val POST_GET_BANK_DATA = DRV_EDIT + "/jmdevndrvedit/getbankaccdetails"
    const val POST_ADDRESS_DATA = DRV_EDIT + "/jmdevndrvedit/getaddress"
    const val POST_TAX_DATA = DRV_EDIT + "/jmdevndrvedit/gettaxinfo"
    const val POST_GET_PERSONAL_DATA = DRV_EDIT + "/jmdevndrvedit/getothrpersonalinfo"
    const val POST_UPDATE_BANK_DATA = DRV_EDIT + "/jmdevndrvedit/updateBankAcc" // JRD-385
    const val POST_UPDATE_PROFILE_DATA = DRV_EDIT + "/jmdevndrvedit/updateprofileinfo"
    const val POST_UPDATE_OTHER_DETAILS = DRV_EDIT + "/jmdevndrvedit/updateagencydrivingoption"
    const val POST_GET_REFERENCE_DETAILS = DRV_EDIT + "/jmdevndrvedit/getdriverreferralbydriverid"
    const val POST_GET_ABOUT_DETAILS = DRV_EDIT + "/jmdevndrvedit/getaboutus"
    const val POST_GET_EPAYMENT_STATMENT = DRV_EDIT + "/jmdevndrvedit/epayment_statement" //
    const val POST_GET_MINISTATMENT = DRV_EDIT + "/jmdevndrvedit/getministatement"//JRD-331
    const val POST_EPAYMENT_DETAILED_STATEMENT =
        DRV_EDIT + "/jmdevndrvedit/detailed_epaymntstmnt"//JRD-334
    const val POST_JUURIDE_DETAILED_STATEMENT =
        DRV_EDIT + "/jmdevndrvedit/detailed_accountstmnt"//JRD-333
    const val POST_GET_EMAILID = DRV_EDIT + "/jmdevndrvedit/getemailidbydid"

    //drv edit with token
    const val POST_DRIVER_PROFILE = DRV_EDIT + "/jmdevndrvedit/getaccountinfobydriverid"
    const val POST_UPDATE_LANG_DATA = DRV_EDIT + "/jmdevndrvedit/updatelangcode"
    const val POST_TERMS_COND = DRV_EDIT + "/jmdevndrvedit/gettandcofdriver"

    //Master Rate Cards Get and Update
    const val POST_GET_CITYRATE_CARDS = DRV_EDIT + "/jmdevndrvedit/getcityratecards"
    const val POST_UPDATE_CITY_MASTERCARD = DRV_EDIT + "/jmdevndrvedit/update_cityratecardsbyid"
    const val POST_UPDATE_CITYRATECARDS_BYID =
        DRV_EDIT + "/jmdevndrvedit/update_cityratecardsbyid"

    //Outstation
    const val POST_OUTSTATIONRATE_CARDS = DRV_EDIT + "/jmdevndrvedit/getoutstationratecards"
    const val POST_UPDATE_OUTSTATIONRATE_CARDS =
        DRV_EDIT + "/jmdevndrvedit/update_outstationratecards"

    //Goods
    const val POST_GET_GOODS_DATA = DRV_EDIT + "/jmdevndrvedit/getoutstationratecards"
    const val POST_UPDATE_GOODS_DATA = DRV_EDIT + "/jmdevndrvedit/update_outstationratecards" //JRD 329

    const val POST_DRIVER_CONFIRM_CANCEL_RIDE = CANCEL_RIDE + "/jmdevpdrvcancelride/confirmCancelRide"
    const val POST_DRIVER_CANCEL_RIDE = CANCEL_RIDE + "/jmdevpdrvcancelride/onestepcancel"

    //const val POST_KOOKO_CALL = "jmdevpstartride_jwt/jmdevpkookoo/call" //Development
    const val POST_KOOKO_CALL = START_RIDE + "/jmdevpkookoo/call" // Production

    //const val POST_SOS_NUMBER = "jmdevpsosdriver/jmdevpsosdriver/process" //JRD-273 //Development
    const val POST_SOS_NUMBER = SOS_CALL + "/jmdevpsosdriver/process" //JRD-273 //Production

    const val POST_ACC_BALANCE_CHECK = ACCOUNT + "/jmdevnaccount/accountBalanceCheck"
    const val POST_ACC_TRANSACTION_CONFIRM = ACCOUNT + "/jmdevnaccount/confirmTransaction"
    const val POST_ACCOUNT_BALANCE = ACCOUNT + "/jmdevnaccount/accountBalanceCheck" //internal


    const val POST_PAYMENT_ORDER_API = PAYMENT_GATEWAY + "/jmdevppaymentgateway/raiseOrder"
    const val POST_CONFIRM_TRANSACTION_API =
        TRANSACTION + "/jmdevntransaction/confirmTransaction"

    const val POST_ACCOUNT_TRANSACTION =
        TRANSACTION + "/jmdevntransaction/confirmTransaction" // internal_secure
    const val POST_QOUTE_WITHDRAWAL =
        QUOTE_WITHDRAWAL + "/jmdevpquotewithdrawal/quoteWithdrawal"
    const val POST_GET_RIDE_DIRECTION =
        RIDE_DIRECTION + "/jmdevpgetridedirections/process" //JRD-284
    const val POST_VEHICLE_ARRIVE = VEHILE_ARRIVE + "/jmdevpvehiclearrived/process"

    const val POST_START_RIDE = START_RIDE + "/jmdevpstartride/startRide"
    const val POST_PAST_RIDES = PAST_RIDE + "/jmdevpdrvpastrides/get"
    const val POST_MORE_PAST_RIDES = PAST_RIDE + "/jmdevpdrvpastrides/more"
    const val POST_SINGLE_PAST_RIDES = PAST_RIDE + "/jmdevpdrvpastrides/single"

    const val POST_GETCUS_RATE_REASON =
        RATING + "/jmdevnduringridedrv/customerreason/getcusratereason" //JRD-241
    const val POST_GETRIDE_STATUS_CODE =
        RATING + "/jmdevnduringridedrv/getstatuscode" // JRD-319

    const val POST_END_RIDE_SUBMIT_API = ENDRIDE + "/jmdevpendride/process"

    //Invoice Apis
    const val POST_INITIAL_INVOICE_DATA =
        DRV_INVOICE + "/jmdevpdrvgeninvoice/get_initial_invoice"
    const val POST_GET_REDUTION_REASON =
        DRV_INVOICE + "/jmdevpdrvgeninvoice/get_reduction_reason"
    const val POST_GET_ADDITIONAL_REASON =
        DRV_INVOICE + "/jmdevpdrvgeninvoice/get_additional_reason"
    const val POST_INVOICE_SUBMIT_API = DRV_INVOICE + "/jmdevpdrvgeninvoice/invoice_submit"
    const val POST_SENDING_INVOICE = DRV_INVOICE + "/jmdevpdrvgeninvoice/sending_invoice"

    const val POST_CASH_PAYMENT_CONFIRMATION = CASH_CONFIRMATION + "/jmdevpdcashpayment/confirm"
    const val POST_FEEDBACK_SUBMIT =
        FEEDBACK_SUBMIT + "/jmdevndrvfeedback/addcustomerrating" // Driver Feedback
    const val POST_JWT_TOKEN = JWT_TOKEN + "/jmdevnwebtokens/generate_jwt"
    const val POST_PRIVACY_POLICY = DRV_PRIVACY_POLICY + "/jmdevnridedirections/privacy_policy"
    const val POST_QUOTE_VALIDITY_LOGIN =
        QUOTE_VALIDITY_LOGIN + "/jmdevncusquoterecieve/getquotevalidity" // JRD-316-JCA 91 { "quoteid"  : ["31413", "1231331"] }
    const val POST_QUOTE_DETAILS_LOGIN =
        QUOTE_DETAILS_LOGIN + "/jmdevpdrvgetride/get_quote" //JRD-317-JCA 89 {qouteid

    const val POST_GET_RIDE_DETAILS = GET_RIDE_DETAILS + "/jmdevpdrvgetride/get_ride" // JRD-320
    const val POST_BINARY_FILE_DATA = BINARY_FILE_DATA + "/jmdevnvehreg/binaryfiledatabypath"
    const val POST_SERVICE_TICKET =
        SUPPORT_SERVICE_TICKET + "/jmdevpsupoorts/driver/create_support_ticket_for_docs" //JRD-352
    const val POST_GET_VEHICLE_DOCUMENT = DRV_EDIT + "/jmdevndrvedit/getvehdocuments" //JRD-360
    const val POST_PAN_CARD = "/" + DRV_EDIT +"/jmdevndrvedit/uploadotherdocs" //JRD-367
    const val POST_VEHICLE_DETAILS_INFO =
        "/" + DRV_EDIT + "/jmdevndrvedit/get_vehicleinfo" //JRD-354
    const val GET_RIDE_REQ_PACKAGE =
        "/" + RIDE_REQ_PACKAGE + "/jmdevpbuylead/get_riderequest_packages" //JRD-389
    const val POST_ADDITIONAL_BUY_LEAD =
        "/" + ADDITIONAL_BUY_LEAD + "/jmdevpbuylead/additional_buylead" //JRD-390
    const val POST_CUSTOM_TOKEN =
        "/" + DRV_CUSTOM_TOKEN + "/jmdevpsupoorts/get_customtoken_details" //JRD-390
    const val POST_GENERATE_TOKEN =
        "/" + GENERATE_TOKEN + "/jmdevpfbtoken/generate_token" //JRD-390

    const val POST_LOGOUT = "/"+DRV_EDIT + "/jmdevndrvedit/logoff" //JRD-390
    const val POST_GOVERNMENT_RATE = BUY_LEAD_REQUEST + "/jmdevpbuylead/govtrate"// Production
    const val POST_HELPLINE = "/"+START_RIDE + "/jmdevphelp/helpline"
    const val POST_HELPLINE_PERMISSION = "/"+PERMISSION_HELPLINE + "/jmdevphelp/helpline"
    const val POST_HOURLY_MASTER_ADD = DRV_VEHICLE_REG + "/jmdevnvehreg/hourlyridemasterratecardtemp/add"
    const val POST_HOURLY_MASTER_GETALL = DRV_VEHICLE_REG + "/jmdevnvehreg/hourlyridemasterratecardtemp/getall"
    const val POST_HOURLY_MASTER_DRIVERID = DRV_VEHICLE_REG + "/jmdevnvehreg/hourlyridemasterratecardtemp/getbydriverid"
    const val POST_HOURLY_MASTER_DRIVER_VEHICLEID = DRV_VEHICLE_REG + "/jmdevnvehreg/hourlyridemasterratecardtemp/getbydriveridandvehicleid"
    const val POST_HOURLY_GET_RATECARD = DRV_EDIT + "/jmdevndrvedit/gethourlyratecards"
    const val POST_HOURLY_UPDATE_RATECARD = DRV_EDIT + "/jmdevndrvedit/update_hourlyratecardsbyid"
    const val POST_HOURLY_DEFAULT_RATE = BUY_LEAD_REQUEST + "/jmdevpbuylead/hourlydefaultrate"
    const val POST_OFFONDUTY = BUY_LEAD_REQUEST + "/jmdevpbuylead/offdutybutton"
    const val POST_FIREBASE_OTP_VALIDATE = DRV_REGISRTATION_JWT + "jmdevndrvreg/afterfirebase"
    const val POST_OPERATORID_URL =  DRV_REGISRTATION_JWT + "jmdevndrvreg/customizedlogo"
    const val POST_DRIVERFACE_CHECK =  DRV_REGISRTATION_JWT + "jmdevndrvreg/driverfacecheck"
    const val POST_LASTMILE =  LASTMILE + "/jmdevplastmile/demandcheckbycitycode"
    const val POST_HUB_DETAILS =  LASTMILE + "/jmdevplastmile/demandcheck"
    const val POST_APPLICABLE_HUBS =  HUB_LOGIN + "/jmdevphublogin/applicablehubs"
    const val POST_HUB_OFFDUTY =  HUB_LOGIN + "/jmdevphublogin/hub_offduty"
    const val POST_HUB_DRIVERQUEUE =  HUB_DRIVERQUEUE + "/jmdevpdriverqueue/driverqueue"
    const val POST_HUB_ENDRIDE =  HUB_ENDRIDE + "/jmdevpendride/lite_process"
    const val POST_DRIVER_INITIATE_RIDE =  PRODUCER_KAFKA  + "/jmdevpproducer/produce/kafka"
    const val POST_HUB_INITIATE_RIDE =  HUB_LOGIN  + "/jmdevphublogin/ishub_onduty"
    const val POST_TAKE_BREAK =  HUB_LOGIN  + "/jmdevphublogin/break"
    const val POST_HUB_LIST =  HUB_LOGIN  + "/jmdevphublogin/hublist"
    const val POST_PREFERENCE_LITE =  HUB_LOGIN  + "/jmdevphublogin/driverpreferencelite"
    const val POST_AREA_LIST =  HUB_LOGIN  + "/jmdevphublogin/arealist"
    const val POST_ANYTYPEOF_ZONES =  HUB_LOGIN  + "/jmdevphublogin/anyride"
    const val POST_PICKUP_CONFIRM =  HUB_DRIVERQUEUE + "/jmdevpdriverqueue/driverwillingness_yes"
    const val POST_PICKUP_NO = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/driverwillingness_no"
    const val POST_HUB_NAMELIST = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/gethubnamelist"
    const val POST_HUB_SELECTED_LIST = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/defaultpreference"
    const val POST_DIST_PREFERENCE = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/dist_preference"
    const val POST_DRIVERPREFERENCE = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/driverpreference"
    const val POST_EXPECTED_DRIVER_DOCS = DRV_REGISTRATION_P + "/jmdevpdrvreg/driverdocuments"
    const val POST_EXPECTED_VEHICLE_DOCS = DRV_REGISTRATION_P + "/jmdevpdrvreg/vehicledocuments"
    const val POST_PAYMENT_RECEIVED = HUB_ENDRIDE + "/jmdevpendride/chatbot_payment"
    const val POST_ACCEPT_RIDE = LST_ORDER_CONFIRMATION + "/jmdevplstorderconfirmation/lstordconfirm"
    const val POST_IGNORE_RIDE = LST_ORDER_CONFIRMATION + "/jmdevplstorderconfirmation/ignore"
    const val POST_SEND_SMS = LST_ORDER_CONFIRMATION + "/jmdevplstorderconfirmation/sendsms"
    const val POST_CANCELRIDE_UNBLOCK = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/cancelride_edgecase"
    const val POST_OTP_RIDE = LST_ORDER_CONFIRMATION + "/jmdevplstorderconfirmation/otpvalidation"//Intiate Ride For Pune
    const val POST_QRCODE = GET_QR_CODE + "/jmdevpchatbototpvalidation/getRideQrCode"
    const val POST_REFRESH_DRIVER_FREE = CANCEL_RIDE + "/jmdevpdrvcancelride/driver_free"
    const val POST_APPUPDATE = DRV_REGISRTATION_JWT + "/jmdevndrvreg/appversion"//to check in app update
    const val POST_DRIVER_INITIATE = DRIVER_INITIATE + "/jmdevplstdriverride/initiateride"
    const val POST_SUBSCRIPTIONPLAN = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/getsubscriptiondetail"
    const val POST_SUBSCRIPTIONPLAN_INSERT = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/insertsubscriptiondetail"
    const val POST_CHOOSE_SUBSCRIPTION = HUB_DRIVERQUEUE + "/jmdevpdriverqueue/chooseSubscription"
}
