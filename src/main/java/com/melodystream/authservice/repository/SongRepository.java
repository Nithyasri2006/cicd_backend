package com.melodystream.authservice.repository;

import com.melodystream.authservice.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SongRepository extends JpaRepository<Song, Long> {
}


