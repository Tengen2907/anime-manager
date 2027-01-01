/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.anime_manager.repository;

import com.example.anime_manager.domain.Anime;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author tengen
 */
public interface AnimeRepository extends JpaRepository<Anime, Long>{

}
