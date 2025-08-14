package com.examen.ejerciciopractico2.serviceimpl;

import com.examen.ejerciciopractico2.domain.ContactoForm;
import com.examen.ejerciciopractico2.service.ContactoService;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @Transactional
public class ContactoServiceImpl implements ContactoService {
  private static final Logger log = LoggerFactory.getLogger(ContactoServiceImpl.class);
  @Override
  public void procesar(ContactoForm form) {
    // Aquí podrías enviar correo o guardar en BD. Para el práctico, solo registramos:
    log.info("Contacto recibido: {} <{}> - {}", form.getNombre(), form.getEmail(), form.getMensaje());
  }
}
