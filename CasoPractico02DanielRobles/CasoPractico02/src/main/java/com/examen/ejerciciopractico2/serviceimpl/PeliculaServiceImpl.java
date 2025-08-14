/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.ejerciciopractico2.serviceimpl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.examen.ejerciciopractico2.dao.PeliculaRepository;
import com.examen.ejerciciopractico2.domain.Pelicula;
import com.examen.ejerciciopractico2.service.PeliculaService;

@Service
@Transactional
public class PeliculaServiceImpl implements PeliculaService {
  private final PeliculaRepository repo;
  public PeliculaServiceImpl(PeliculaRepository repo){ this.repo = repo; }
  public List<Pelicula> listar(){ return repo.findAll(); }
  public Pelicula guardar(Pelicula p){ return repo.save(p); }
  public void eliminar(Long id){ repo.deleteById(id); }
  public Pelicula buscar(Long id){ return repo.findById(id).orElse(null); }
}
