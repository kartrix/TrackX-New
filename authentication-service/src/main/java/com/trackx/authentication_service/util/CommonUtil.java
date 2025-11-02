package com.trackx.authentication_service.util;

public class CommonUtil {

public static boolean isNeitherNullOrEmpty(String str){
    return !(str == null || str.isEmpty());
}

public static boolean isNeitherNullOrEmptyObj(Object object){
    return !(object == null || object.toString().isEmpty());
}





}
