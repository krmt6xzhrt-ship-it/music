package kz.edu.musicsapi.repository;

import kz.edu.musicsapi.entity.Artist;  // Импортируем класс Artist
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
    // Методы для работы с артистами
}
