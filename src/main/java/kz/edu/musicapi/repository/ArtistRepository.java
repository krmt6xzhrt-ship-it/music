package kz.edu.musicapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import kz.edu.musicapi.entity.Artist;

@Repository
public interface ArtistRepository extends JpaRepository<Artist, Long> {
}
