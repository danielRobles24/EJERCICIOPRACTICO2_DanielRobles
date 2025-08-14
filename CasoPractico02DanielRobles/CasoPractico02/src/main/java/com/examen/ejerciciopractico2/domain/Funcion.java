/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity @Table(name = "funciones")
@Getter @Setter @NoArgsConstructor
public class Funcion {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  private Pelicula pelicula;

  private LocalDateTime fechaHora;
  private String sala;
  private BigDecimal precio;
  private Integer cupoTotal = 100;
  private Integer cupoDisponible = 100;
}
