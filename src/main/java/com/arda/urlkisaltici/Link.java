package com.arda.urlkisaltici;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "linkler")
public class Link {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 16)
    private String kod;

    @Column(name = "hedef_url", nullable = false, length = 2048)
    private String hedefUrl;

    @Column(name = "olusturma_zamani", nullable = false)
    private Instant olusturmaZamani = Instant.now();

    protected Link() {
    }

    public Link(String kod, String hedefUrl) {
        this.kod = kod;
        this.hedefUrl = hedefUrl;
    }

    public String getKod() {
        return kod;
    }

    public String getHedefUrl() {
        return hedefUrl;
    }
}
