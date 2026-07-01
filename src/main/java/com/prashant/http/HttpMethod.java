package com.prashant.http;

public enum HttpMethod {
    GET, HEAD;
    public static final int MAX_VALUE;

    static {
        int tempMax = -1;
        for (HttpMethod method : HttpMethod.values()) {
            if (method.name().length() > tempMax) {
                tempMax = method.name().length();
            }
        }
        MAX_VALUE = tempMax;
    }
}
