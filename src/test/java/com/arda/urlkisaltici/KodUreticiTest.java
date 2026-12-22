package com.arda.urlkisaltici;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KodUreticiTest {

    private final KodUretici uretici = new KodUretici();

    @Test
    void kodUzunluguDogru() {
        assertEquals(KodUretici.UZUNLUK, uretici.uret().length());
    }

    @Test
    void kodSadeceIzinliKarakterlerIcerir() {
        for (int i = 0; i < 100; i++) {
            assertTrue(uretici.uret().matches("[a-zA-Z0-9]{7}"));
        }
    }

    @Test
    void kodlarFarkliUretilir() {
        assertNotEquals(uretici.uret(), uretici.uret());
    }
}
