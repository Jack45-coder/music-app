package com.jackwave.app.repository;

import com.jackwave.app.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    Optional<Album> findByJamendoId(Long jamendoId);
}
