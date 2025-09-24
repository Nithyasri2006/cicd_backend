package com.melodystream.authservice.controller;

import com.melodystream.authservice.model.Song;
import com.melodystream.authservice.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api/songs")
public class SongController {

    @Autowired
    private SongRepository songRepository;

    @GetMapping
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Song> createSong(@RequestBody Song song) {
        Song saved = songRepository.save(song);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadSong(@RequestParam("file") MultipartFile file,
                                        @RequestParam("title") String title,
                                        @RequestParam("artist") String artist,
                                        @RequestParam(value = "imageUrl", required = false) String imageUrl) throws IOException {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty");
        }
        Path uploadDir = Paths.get("uploads");
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }
        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path destination = uploadDir.resolve(filename);
        Files.copy(file.getInputStream(), destination);

        Song song = new Song();
        song.setTitle(title);
        song.setArtist(artist);
        song.setImageUrl(imageUrl);
        song.setSrcUrl("/media/" + filename);
        Song saved = songRepository.save(song);
        return ResponseEntity.ok(saved);
    }
}


