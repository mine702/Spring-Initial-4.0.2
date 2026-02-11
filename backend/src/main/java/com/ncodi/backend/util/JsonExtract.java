package com.ncodi.backend.util;

import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;

@Component
public class JsonExtract {
    public static String textRequired(JsonNode obj, String fieldName) {
        JsonNode n = obj.get(fieldName);
        if (n == null || n.isNull() || n.asText().trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid data: missing or empty field: /root/props/" + fieldName);
        }
        return n.asText();
    }

    public static Boolean boolRequired(JsonNode obj, String fieldName) {
        JsonNode n = obj.get(fieldName);
        if (n == null || n.isNull()) {
            throw new IllegalArgumentException("Invalid data: missing field: /root/props/" + fieldName);
        }

        // JSON boolean
        if (n.isBoolean()) return n.booleanValue();

        // JSON number (0/1)
        if (n.isNumber()) {
            int v = n.intValue();
            if (v == 0) return false;
            if (v == 1) return true;
            throw new IllegalArgumentException("Invalid data: not a boolean (expected 0 or 1): /root/props/" + fieldName);
        }

        // JSON string
        if (n.isTextual()) {
            String s = n.asText().trim();
            if (s.isEmpty()) {
                throw new IllegalArgumentException("Invalid data: missing or empty field: /root/props/" + fieldName);
            }
            String lower = s.toLowerCase();

            if (lower.equals("true") || lower.equals("1") || lower.equals("yes") || lower.equals("y") || lower.equals("on")) {
                return true;
            }
            if (lower.equals("false") || lower.equals("0") || lower.equals("no") || lower.equals("n") || lower.equals("off")) {
                return false;
            }

            throw new IllegalArgumentException("Invalid data: not a boolean: /root/props/" + fieldName);
        }

        throw new IllegalArgumentException("Invalid data: not a boolean: /root/props/" + fieldName);
    }


    /**
     * 필수 Long 필드 (숫자/문자열 숫자 둘 다 허용하려면 추가 처리 가능)
     */
    public static Long longRequired(JsonNode obj, String fieldName) {
        JsonNode n = obj.get(fieldName);
        if (n == null || n.isNull()) {
            throw new IllegalArgumentException("Invalid data: missing field: /root/props/" + fieldName);
        }
        if (n.isNumber()) return n.longValue();
        if (n.isTextual()) {
            try {
                return Long.parseLong(n.asText());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid data: not a number: /root/props/" + fieldName, e);
            }
        }
        throw new IllegalArgumentException("Invalid data: not a number: /root/props/" + fieldName);
    }

    /**
     * 필수 Double 필드 (숫자/문자열 숫자 둘 다 허용)
     */
    public static Double doubleRequired(JsonNode obj, String fieldName) {
        JsonNode n = obj.get(fieldName);
        if (n == null || n.isNull()) {
            throw new IllegalArgumentException("Invalid data: missing field: /root/props/" + fieldName);
        }
        if (n.isNumber()) return n.doubleValue();
        if (n.isTextual()) {
            String s = n.asText().trim();
            if (s.isEmpty()) {
                throw new IllegalArgumentException("Invalid data: missing or empty field: /root/props/" + fieldName);
            }
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid data: not a double: /root/props/" + fieldName, e);
            }
        }
        throw new IllegalArgumentException("Invalid data: not a double: /root/props/" + fieldName);
    }
}
