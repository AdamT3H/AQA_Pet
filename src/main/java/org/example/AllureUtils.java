package org.example;

import io.qameta.allure.Attachment;
import com.fasterxml.jackson.databind.ObjectMapper;

public class AllureUtils {

    @Attachment(value = "{name}", type = "application/json")
    public static String attachJson(String name, Object obj) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (Exception e) {
            return "{ \"error\": \"Failed to serialize object\" }";
        }
    }
}