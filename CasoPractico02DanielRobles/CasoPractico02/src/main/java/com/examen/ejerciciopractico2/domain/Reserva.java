/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "reservas")
@Getter @Setter @NoArgsConstructor
public class Reserva {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false) private Usuario usuario;
  @ManyToOne(optional = false) private Funcion funcion;

  private Integer cantidad = 1;
  private LocalDateTime fechaReserva = LocalDateTime.now();
}
