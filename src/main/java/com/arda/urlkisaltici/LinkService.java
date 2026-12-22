package com.arda.urlkisaltici;

import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class LinkService {

    private final LinkRepository repository;
    private final KodUretici kodUretici;

    public LinkService(LinkRepository repository, KodUretici kodUretici) {
        this.repository = repository;
        this.kodUretici = kodUretici;
    }

    public Link olustur(String hedefUrl) {
        String kod;
        do {
            kod = kodUretici.uret();
        } while (repository.existsByKod(kod));
        return repository.save(new Link(kod, hedefUrl));
    }

    public Optional<Link> bul(String kod) {
        return repository.findByKod(kod);
    }
}
