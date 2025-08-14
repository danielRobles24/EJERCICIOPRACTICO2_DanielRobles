/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.serviceimpl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.examen.ejerciciopractico2.dao.*;
import com.examen.ejerciciopractico2.domain.*;
import com.examen.ejerciciopractico2.service.ReservaService;

@Service
@Transactional
public class ReservaServiceImpl implements ReservaService {
  private final ReservaRepository reservaRepo;
  private final FuncionRepository funcionRepo;
  private final UsuarioRepository usuarioRepo;

  public ReservaServiceImpl(ReservaRepository r, FuncionRepository f, UsuarioRepository u){
    this.reservaRepo = r; this.funcionRepo = f; this.usuarioRepo = u;
  }

  public List<Reserva> listarPorUsuario(String username){
    return reservaRepo.findAll().stream()
      .filter(r -> r.getUsuario().getUsername().equalsIgnoreCase(username))
      .toList();
  }

  public Reserva reservar(Long funcionId, String username, int cantidad){
    Funcion f = funcionRepo.findById(funcionId).orElseThrow();
    if (f.getCupoDisponible() < cantidad) throw new RuntimeException("Sin cupo disponible");
    Usuario u = usuarioRepo.findByUsername(username).orElseThrow();
    f.setCupoDisponible(f.getCupoDisponible() - cantidad);
    Reserva r = new Reserva();
    r.setFuncion(f); r.setUsuario(u); r.setCantidad(cantidad);
    funcionRepo.save(f);
    return reservaRepo.save(r);
  }

  public void cancelar(Long reservaId, String username){
    Reserva r = reservaRepo.findById(reservaId).orElseThrow();
    if (!r.getUsuario().getUsername().equalsIgnoreCase(username))
      throw new RuntimeException("No permitido");
    Funcion f = r.getFuncion();
    f.setCupoDisponible(f.getCupoDisponible() + r.getCantidad());
    reservaRepo.delete(r);
    funcionRepo.save(f);
  }
}