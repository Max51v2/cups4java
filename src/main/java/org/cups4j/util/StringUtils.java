package org.cups4j.util;

import java.time.Duration;

public class StringUtils {

    public static Boolean isNotBlank(String string){

        if(string == null){
            //Nothing
        }
        else{
            if(string.trim().isEmpty()){
                //Nothing
            }
            else{
                return true;
            }
        }

        return false;
    }


    public static Boolean isBlank(String string){

        if(string == null){
            //Nothing
        }
        else{
            if(string.trim().isEmpty()){
                //Nothing
            }
            else{
                return false;
            }
        }

        return true;
    }


    public static String substringAfter(String string, String pattern){

        return string.substring(string.indexOf(pattern) + pattern.length());
    }


    public static String substringBefore(String string, String pattern){

        return string.substring(0, string.indexOf(pattern));
    }
}
