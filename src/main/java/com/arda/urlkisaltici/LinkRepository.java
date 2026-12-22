package com.arda.urlkisaltici;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LinkRepository extends JpaRepository<Link, Long> {
    Optional<Link> findByKod(String kod);

    boolean existsByKod(String kod);
}
