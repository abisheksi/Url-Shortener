package com.example.shorten.utils;


public class Base62Encoder {

    private static final String base64 = "01234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public static String encode(Long value) {

        StringBuilder stringBuilder = new StringBuilder();

        while (value > 0) {

            int tempIndex = (int) (value % 62);
            stringBuilder.append(base64.charAt(tempIndex));

            value /= 62;
        }

        return stringBuilder.reverse().toString();


    }
}
