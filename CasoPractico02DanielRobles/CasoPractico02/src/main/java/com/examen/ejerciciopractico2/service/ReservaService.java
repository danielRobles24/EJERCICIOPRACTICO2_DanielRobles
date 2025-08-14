/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.service;

import java.util.List;
import com.examen.ejerciciopractico2.domain.Reserva;

public interface ReservaService {
  List<Reserva> listarPorUsuario(String username);
  Reserva reservar(Long funcionId, String username, int cantidad);
  void cancelar(Long reservaId, String username);
}
