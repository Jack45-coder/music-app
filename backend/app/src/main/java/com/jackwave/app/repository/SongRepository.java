package com.jackwave.app.repository;

import com.jackwave.app.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SongRepository extends JpaRepository<Song, Long> {
    Optional<Song> findByJamendoId(Long jamendoId);
}
