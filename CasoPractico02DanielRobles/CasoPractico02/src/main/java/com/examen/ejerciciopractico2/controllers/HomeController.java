package com.examen.ejerciciopractico2.controllers;

import com.examen.ejerciciopractico2.service.FuncionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Collections;

@Controller
public class HomeController {

  private final FuncionService funcionService;
  public HomeController(FuncionService funcionService){ this.funcionService = funcionService; }

  @GetMapping({"/", "/inicio"})
  public String inicio() { return "index"; }

  @GetMapping("/cartelera")
  public String cartelera(Model model) {
    var funciones = funcionService != null ? funcionService.listar() : Collections.emptyList();
    if (funciones == null) funciones = Collections.emptyList();
    model.addAttribute("funciones", funciones);
    return "cartelera";
  }

  @GetMapping("/login")
  public String login() { return "login"; }
}
