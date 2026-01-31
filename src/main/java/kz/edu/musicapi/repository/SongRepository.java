package kz.edu.musicapi.repository;

import kz.edu.musicapi.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SongRepository extends JpaRepository<Song, Long> {
    // Методы для работы с песнями
}
