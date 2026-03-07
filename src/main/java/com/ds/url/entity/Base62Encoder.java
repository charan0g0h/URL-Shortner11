package com.ds.url.entity;


public class Base62Encoder {

    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static String encode(long id) {

        StringBuilder shortUrl = new StringBuilder();

        while (id > 0) {
            int remainder = (int)(id % 62);
            shortUrl.append(BASE62.charAt(remainder));
            id = id / 62;
        }

        return shortUrl.reverse().toString();
    }
}
