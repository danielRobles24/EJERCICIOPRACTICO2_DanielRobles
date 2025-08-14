/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "Roles")
@Getter @Setter @NoArgsConstructor
public class Rol {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String nombre; // ROLE_ADMIN | ROLE_USER
}
