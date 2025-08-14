/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.security;

import com.examen.ejerciciopractico2.dao.UsuarioRepository;
import com.examen.ejerciciopractico2.domain.Usuario;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {
  private final UsuarioRepository repo;
  public CustomUserDetailsService(UsuarioRepository repo){ this.repo = repo; }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Usuario u = repo.findByUsername(username)
      .orElseThrow(() -> new UsernameNotFoundException("Usuario no existe"));
    var auths = u.getRoles().stream()
      .map(r -> new org.springframework.security.core.authority.SimpleGrantedAuthority(r.getNombre()))
      .collect(Collectors.toSet());
    return new org.springframework.security.core.userdetails.User(
      u.getUsername(), u.getPassword(), u.isEnabled(), true, true, true, auths
    );
  }
}