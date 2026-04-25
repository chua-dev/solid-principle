package com.java.solid_principle.constant.web;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

public class WebConstant {
    private final static String APPNAME = "solid-server";

    private final static String V1 = "/v1";

    public static final String OPEN_API_PREFIX = APPNAME + "/open/api" + V1;

    public static final String WEB_PREFIX = APPNAME + "/api" + V1;
}
