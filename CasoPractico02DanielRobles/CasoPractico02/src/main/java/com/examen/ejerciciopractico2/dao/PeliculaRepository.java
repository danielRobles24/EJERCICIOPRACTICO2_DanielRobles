/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examen.ejerciciopractico2.domain.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {}
