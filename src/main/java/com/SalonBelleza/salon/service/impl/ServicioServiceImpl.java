/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.service.impl;

import com.SalonBelleza.salon.domain.ServicioDomain;
import com.SalonBelleza.salon.repository.ServicioRepository;
import com.SalonBelleza.salon.service.ServicioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
/**
 *
 * @author sxyn2
 */
@Service
public class ServicioServiceImpl implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepository; 

    @Override
    @Transactional(readOnly = true)
    public List<ServicioDomain> getServicios() {
        return servicioRepository.findAll();
    }

    // Este método es el que usa el Controller enviando el objeto completo
    @Override
    @Transactional(readOnly = true)
    public ServicioDomain getServicio(ServicioDomain servicio) {
        return servicioRepository.findById(servicio.getIdServicio()).orElse(null);
    }

    // Este es el método que te daba error (Cambiado servicioDao por servicioRepository)
    @Override
    @Transactional(readOnly = true)
    public ServicioDomain getServicio(Long idServicio) {
        return servicioRepository.findById(idServicio).orElse(null);
    }

    @Override
    @Transactional
    public void save(ServicioDomain servicio) {
        servicioRepository.save(servicio);
    }

    @Override
    @Transactional
    public void delete(ServicioDomain servicio) {
        servicioRepository.delete(servicio);
    }
}