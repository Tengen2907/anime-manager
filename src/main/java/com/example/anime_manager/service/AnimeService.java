/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.anime_manager.service;

import com.example.anime_manager.domain.Anime;
import com.example.anime_manager.repository.AnimeRepository;
import com.example.anime_manager.requests.AnimePostRequestBody;
import com.example.anime_manager.requests.AnimePutRequestBody;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author tengen
 */
@Service
@RequiredArgsConstructor
public class AnimeService {

    private final AnimeRepository animeRepository;

    public List<Anime> listAll() {
        return animeRepository.findAll();
    }

    public Anime findByIdOrThrowBadRequestException(long id) {
        return animeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Anime not found"
                ));
    }

    public Anime save(AnimePostRequestBody anime) {
        return animeRepository.save(
                Anime.builder()
                        .name(anime.getName())
                        .episodios(anime.getEpisodios())
                        .temporadas(anime.getTemporadas())
                        .build()
        );
    }

    public void delete(long id) {
        animeRepository.delete(findByIdOrThrowBadRequestException(id));
    }

    public void replace(AnimePutRequestBody animePutRequestBody){
        findByIdOrThrowBadRequestException(animePutRequestBody.getId());

        Anime anime = Anime.builder()
                .id(animePutRequestBody.getId())
                .name(animePutRequestBody.getName())
                .episodios(animePutRequestBody.getEpisidios())
                .temporadas(animePutRequestBody.getTemporadas())
                .build();
        animeRepository.save(anime);
    }

}
