/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.anime_manager.controller;

import com.example.anime_manager.domain.Anime;
import com.example.anime_manager.requests.AnimePostRequestBody;
import com.example.anime_manager.requests.AnimePutRequestBody;
import com.example.anime_manager.service.AnimeService;
import java.time.LocalDateTime;
import com.example.anime_manager.util.DataUtil;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author tengen
 */
@RestController
@RequestMapping("anime-manager")
@Log4j2
@AllArgsConstructor

public class AnimeController {

    private final DataUtil dateUtil;
    private final AnimeService animeService;

    //Metodo GET=> procura
    @GetMapping
    public ResponseEntity<List<Anime>> list() {
        log.info(dateUtil.formatlocalDateTimeToDataBseStyle(LocalDateTime.now()));
        return new ResponseEntity<>(animeService.listAll(), HttpStatus.OK);
    }

    //Metodo POST => Cria
    @PostMapping
    public ResponseEntity<Anime> save(@RequestBody AnimePostRequestBody animePostRequestBody) {
        return new ResponseEntity<>(animeService.save(animePostRequestBody), HttpStatus.CREATED);
    }

    //Metodo DELETE => Deleta/Apaga
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        animeService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //Metodo Put => Actualiza todo o objecto
    @PutMapping
    public ResponseEntity<Void> replace(@RequestBody AnimePutRequestBody animePutRequestBody) {
        animeService.replace(animePutRequestBody);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }
}
