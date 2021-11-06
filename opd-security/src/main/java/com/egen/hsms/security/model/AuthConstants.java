package com.egen.hsms.security.model;

import java.text.SimpleDateFormat;

public class AuthConstants {

    public static final String[] PUBLIC_RESOURCE_URL = {
            "/"           
            , "/swagger-resources/**"
            , "/components**"
            , "/**/swagger-ui.html"
            , "/webjars/**"
            , "/v2/api-docs/**"
            , "/assets/**"
            , "/actuator/**"
    };


    public static final SimpleDateFormat FORMAT_DD_MM_YYYY = new SimpleDateFormat("dd-MM-yyyy");
    public static final SimpleDateFormat FORMAT_YYYY_MM_DD = new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat EMERGENCY_DATE_VIEW_FORMAT = new SimpleDateFormat("dd-MM-yyyy HH:mm");

    public static final String MOBILE_REGEX_TEMPLATE = "(^\\+[0-9]{11}$|^00[0-9]{11}$|^0[0-9]{9}$)";
    public static final String PHONE_REGEX_TEMPLATE = "(^\\+[0-9]{11}$|^00[0-9]{11}$|^0[0-9]{9}$)";

}
