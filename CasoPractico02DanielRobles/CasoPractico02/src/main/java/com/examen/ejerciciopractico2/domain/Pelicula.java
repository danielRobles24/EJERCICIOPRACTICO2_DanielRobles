/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "peliculas")
@Getter @Setter @NoArgsConstructor
public class Pelicula {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false) private String titulo;
  @Column(length = 1000)   private String descripcion;
  private String genero;
  private Integer duracionMin; // minutos
  private boolean activa = true;
}
