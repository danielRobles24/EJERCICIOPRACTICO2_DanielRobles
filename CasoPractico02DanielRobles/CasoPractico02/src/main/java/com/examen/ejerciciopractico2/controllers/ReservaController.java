package com.examen.ejerciciopractico2.controllers;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.examen.ejerciciopractico2.service.ReservaService;

@Controller
@RequestMapping("/reservas")
public class ReservaController {
  private final ReservaService service;
  public ReservaController(ReservaService s){ this.service = s; }

  @GetMapping("/mias")
  public String mias(@AuthenticationPrincipal User user, Model model){
    model.addAttribute("reservas", service.listarPorUsuario(user.getUsername()));
    return "reservas/mias";
  }

  @PostMapping("/hacer/{funcionId}")
  public String hacer(@PathVariable Long funcionId,
                      @RequestParam(defaultValue="1") int cantidad,
                      @AuthenticationPrincipal User user){
    service.reservar(funcionId, user.getUsername(), cantidad);
    return "redirect:/reservas/mias";
  }

  @GetMapping("/cancelar/{id}")
  public String cancelar(@PathVariable Long id, @AuthenticationPrincipal User user){
    service.cancelar(id, user.getUsername());
    return "redirect:/reservas/mias";
  }
}
