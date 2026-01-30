package kz.edu.musicapi.controller;

import kz.edu.musicsapi.entity.Artist;  // Правильный импорт сущности
import kz.edu.musicsapi.repository.ArtistRepository;  // Правильный импорт репозитория
import org.springframework.web.bind.annotation.*;  // Стандартный импорт для Spring MVC

import java.util.List;

@RestController
@RequestMapping("/api/artists")  // Контроллер для обработки запросов по пути "/api/artists"
public class ArtistController {

    private final ArtistRepository artistRepository;

    // Конструктор для инъекции репозитория
    public ArtistController(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    // Получить всех артистов
    @GetMapping
    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }

    // Получить артиста по ID
    @GetMapping("/{id}")
    public Artist getArtistById(@PathVariable Long id) {
        return artistRepository.findById(id).orElseThrow(() -> new RuntimeException("Artist not found"));
    }

    // Добавить нового артиста
    @PostMapping
    public Artist addArtist(@RequestBody Artist artist) {
        return artistRepository.save(artist);
    }
}
