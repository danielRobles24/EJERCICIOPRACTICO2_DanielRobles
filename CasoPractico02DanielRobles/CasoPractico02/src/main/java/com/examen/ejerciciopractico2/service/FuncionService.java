/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.service;

import java.util.List;
import com.examen.ejerciciopractico2.domain.Funcion;

public interface FuncionService {
  List<Funcion> listar();
  Funcion guardar(Funcion f);
  void eliminar(Long id);
  Funcion buscar(Long id);
}