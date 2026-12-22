package com.arda.urlkisaltici;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class LinkController {

    private final LinkService service;
    private final String baseUrl;

    public LinkController(LinkService service, @Value("${app.base-url}") String baseUrl) {
        this.service = service;
        this.baseUrl = baseUrl;
    }

    @PostMapping("/api/linkler")
    public ResponseEntity<Map<String, String>> olustur(@Valid @RequestBody LinkOlusturIstegi istek) {
        Link link = service.olustur(istek.url());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("kod", link.getKod(), "kisaUrl", baseUrl + "/" + link.getKod()));
    }

    @GetMapping("/{kod:[a-zA-Z0-9]{7}}")
    public ResponseEntity<Void> yonlendir(@PathVariable String kod) {
        return service.bul(kod)
                .map(link -> ResponseEntity.status(HttpStatus.FOUND)
                        .header(HttpHeaders.LOCATION, link.getHedefUrl())
                        .<Void>build())
                .orElse(ResponseEntity.notFound().build());
    }
}
