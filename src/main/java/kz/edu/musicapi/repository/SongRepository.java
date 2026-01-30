package kz.edu.musicsapi.repository;

import kz.edu.musicsapi.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SongRepository extends JpaRepository<Song, Long> {
    // Методы для работы с песнями
}
