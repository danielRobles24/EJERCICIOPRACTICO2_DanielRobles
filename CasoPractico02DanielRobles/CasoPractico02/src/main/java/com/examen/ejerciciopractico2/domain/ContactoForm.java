package com.examen.ejerciciopractico2.domain;

import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;

@Getter @Setter
public class ContactoForm {
  @NotBlank(message = "El nombre es obligatorio")
  private String nombre;

  @NotBlank @Email(message = "Correo inválido")
  private String email;

  @NotBlank(message = "Escribe tu mensaje")
  @Size(max = 1000, message = "Máximo 1000 caracteres")
  private String mensaje;
}
