package com.examen.ejerciciopractico2.service;

import java.util.List;
import com.examen.ejerciciopractico2.domain.Usuario;

public interface UsuarioService {
  List<Usuario> listar();
  Usuario crear(String username, String rawPassword, String rolNombre);
  void eliminar(Long id);
}
