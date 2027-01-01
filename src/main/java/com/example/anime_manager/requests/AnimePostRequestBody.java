/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.anime_manager.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author tengen
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnimePostRequestBody {
    private String name;
    private Integer episodios;
    private Integer temporadas;
}
