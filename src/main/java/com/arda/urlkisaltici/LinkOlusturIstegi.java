package com.arda.urlkisaltici;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record LinkOlusturIstegi(
        @NotBlank
        @Size(max = 2048)
        @Pattern(regexp = "^https?://.+", message = "URL http:// veya https:// ile baslamali")
        String url) {
}
