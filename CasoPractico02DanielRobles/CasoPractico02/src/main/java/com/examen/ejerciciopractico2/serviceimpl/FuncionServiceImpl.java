/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.serviceimpl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.examen.ejerciciopractico2.dao.FuncionRepository;
import com.examen.ejerciciopractico2.domain.Funcion;
import com.examen.ejerciciopractico2.service.FuncionService;

@Service
@Transactional
public class FuncionServiceImpl implements FuncionService {
  private final FuncionRepository repo;
  public FuncionServiceImpl(FuncionRepository repo){ this.repo = repo; }
  public List<Funcion> listar(){ return repo.findAll(); }
  public Funcion guardar(Funcion f){ return repo.save(f); }
  public void eliminar(Long id){ repo.deleteById(id); }
  public Funcion buscar(Long id){ return repo.findById(id).orElse(null); }
}