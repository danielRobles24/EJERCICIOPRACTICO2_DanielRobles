package com.examen.ejerciciopractico2.controllers;

import com.examen.ejerciciopractico2.domain.ContactoForm;
import com.examen.ejerciciopractico2.service.ContactoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/contacto")
public class ContactoController {
  private final ContactoService service;
  public ContactoController(ContactoService service){ this.service = service; }

  @GetMapping
  public String form(Model model){
    if(!model.containsAttribute("form")) model.addAttribute("form", new ContactoForm());
    return "contacto";
  }

  @PostMapping
  public String enviar(@Valid @ModelAttribute("form") ContactoForm form,
                       BindingResult br,
                       RedirectAttributes ra){
    if(br.hasErrors()){
      ra.addFlashAttribute("org.springframework.validation.BindingResult.form", br);
      ra.addFlashAttribute("form", form);
      return "redirect:/contacto";
    }
    service.procesar(form);
    ra.addFlashAttribute("ok", "¡Gracias! Te contactaremos pronto.");
    return "redirect:/contacto";
  }
}
