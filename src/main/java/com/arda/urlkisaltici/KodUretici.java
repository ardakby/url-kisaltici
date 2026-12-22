package com.arda.urlkisaltici;

import org.springframework.stereotype.Component;
import java.security.SecureRandom;

@Component
public class KodUretici {

    static final String KARAKTERLER =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    static final int UZUNLUK = 7;

    private final SecureRandom random = new SecureRandom();

    public String uret() {
        StringBuilder sb = new StringBuilder(UZUNLUK);
        for (int i = 0; i < UZUNLUK; i++) {
            sb.append(KARAKTERLER.charAt(random.nextInt(KARAKTERLER.length())));
        }
        return sb.toString();
    }
}
