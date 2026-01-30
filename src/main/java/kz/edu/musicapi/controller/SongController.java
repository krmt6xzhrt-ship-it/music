package kz.edu.musicapi.controller;

import kz.edu.musicsapi.entity.Song;
import kz.edu.musicsapi.repository.SongRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/songs")
public class SongController {

    private final SongRepository songRepository;

    // Конструктор для инъекции репозитория
    public SongController(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    // Получить все песни
    @GetMapping
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    // Получить песню по ID
    @GetMapping("/{id}")
    public Optional<Song> getSongById(@PathVariable Long id) {
        return songRepository.findById(id);
    }

    // Добавить новую песню
    @PostMapping
    public Song addSong(@RequestBody Song song) {
        return songRepository.save(song);
    }
}
