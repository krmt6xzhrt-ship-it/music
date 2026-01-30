package kz.edu.musicsapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "songs")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String genre;

    @Column(name = "duration_sec")
    private Integer durationSec;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;

    // Конструктор по умолчанию
    public Song() {
    }

    // Конструктор для удобства создания
    public Song(String title, String genre, Integer durationSec, Artist artist) {
        this.title = title;
        this.genre = genre;
        this.durationSec = durationSec;
        this.artist = artist;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getDurationSec() {
        return durationSec;
    }

    public void setDurationSec(Integer durationSec) {
        this.durationSec = durationSec;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}
