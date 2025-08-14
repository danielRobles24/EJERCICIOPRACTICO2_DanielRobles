package com.examen.ejerciciopractico2.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.examen.ejerciciopractico2.domain.Pelicula;
import com.examen.ejerciciopractico2.service.PeliculaService;

@Controller
@RequestMapping("/admin/peliculas")
public class PeliculaController {
  private final PeliculaService service;
  public PeliculaController(PeliculaService service){ this.service = service; }

  @GetMapping
  public String lista(Model model){
    model.addAttribute("peliculas", service.listar());
    model.addAttribute("pelicula", new Pelicula());
    return "admin/peliculas";
  }

  @PostMapping("/guardar")
  public String guardar(@ModelAttribute Pelicula p){
    service.guardar(p);
    return "redirect:/admin/peliculas";
  }

  @GetMapping("/eliminar/{id}")
  public String eliminar(@PathVariable Long id){
    service.eliminar(id);
    return "redirect:/admin/peliculas";
  }
}
