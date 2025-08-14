package com.examen.ejerciciopractico2.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.examen.ejerciciopractico2.service.*;
import com.examen.ejerciciopractico2.domain.Funcion;

@Controller
@RequestMapping("/admin/funciones")
public class FuncionController {
  private final FuncionService funcionService;
  private final PeliculaService peliculaService;
  public FuncionController(FuncionService fs, PeliculaService ps){ this.funcionService = fs; this.peliculaService = ps; }

  @GetMapping
  public String lista(Model model){
    model.addAttribute("funciones", funcionService.listar());
    model.addAttribute("peliculas", peliculaService.listar());
    model.addAttribute("funcion", new Funcion());
    return "admin/funciones";
  }

  @PostMapping("/guardar")
  public String guardar(@ModelAttribute Funcion f, @RequestParam Long peliculaId){
    f.setPelicula(peliculaService.buscar(peliculaId));
    if (f.getCupoDisponible() == null) f.setCupoDisponible(f.getCupoTotal());
    funcionService.guardar(f);
    return "redirect:/admin/funciones";
  }

  @GetMapping("/eliminar/{id}")
  public String eliminar(@PathVariable Long id){
    funcionService.eliminar(id);
    return "redirect:/admin/funciones";
  }
}
