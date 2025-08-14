/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.service;

import java.util.List;
import com.examen.ejerciciopractico2.domain.Pelicula;

public interface PeliculaService {
  List<Pelicula> listar();
  Pelicula guardar(Pelicula p);
  void eliminar(Long id);
  Pelicula buscar(Long id);
}
