package com.examen.ejerciciopractico2.serviceimpl;

import com.examen.ejerciciopractico2.dao.RolRepository;
import com.examen.ejerciciopractico2.dao.UsuarioRepository;
import com.examen.ejerciciopractico2.domain.Rol;
import com.examen.ejerciciopractico2.domain.Usuario;
import com.examen.ejerciciopractico2.service.UsuarioService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service @Transactional
public class UsuarioServiceImpl implements UsuarioService {
  private final UsuarioRepository usuarioRepo;
  private final RolRepository rolRepo;
  private final PasswordEncoder encoder;

  public UsuarioServiceImpl(UsuarioRepository u, RolRepository r, PasswordEncoder e) {
    this.usuarioRepo = u; this.rolRepo = r; this.encoder = e;
  }

  public List<Usuario> listar(){ return usuarioRepo.findAll(); }

  public Usuario crear(String username, String rawPassword, String rolNombre){
    usuarioRepo.findByUsername(username).ifPresent(u -> { throw new RuntimeException("Usuario ya existe"); });
    Rol rol = rolRepo.findByNombre(rolNombre).orElseThrow(() -> new RuntimeException("Rol no existe"));
    Usuario u = new Usuario();
    u.setUsername(username);
    u.setPassword(encoder.encode(rawPassword)); // guarda encriptado
    u.setEnabled(true);
    u.setRoles(Set.of(rol));
    return usuarioRepo.save(u);
  }

  public void eliminar(Long id){ usuarioRepo.deleteById(id); }
}
