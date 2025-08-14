package com.examen.ejerciciopractico2.controllers;

import com.examen.ejerciciopractico2.dao.RolRepository;
import com.examen.ejerciciopractico2.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/usuarios")
public class AdminUsuarioController {
  private final UsuarioService service;
  private final RolRepository rolRepo;
  public AdminUsuarioController(UsuarioService s, RolRepository r){ this.service = s; this.rolRepo = r; }

  @GetMapping
  public String lista(Model model){
    model.addAttribute("usuarios", service.listar());
    model.addAttribute("roles", rolRepo.findAll());
    return "admin/usuarios";
  }

  @PostMapping("/crear")
  public String crear(@RequestParam String username,
                      @RequestParam String password,
                      @RequestParam String rol){
    service.crear(username, password, rol);
    return "redirect:/admin/usuarios";
  }

  @GetMapping("/eliminar/{id}")
  public String eliminar(@PathVariable Long id){
    service.eliminar(id);
    return "redirect:/admin/usuarios";
  }
}
