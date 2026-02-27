/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.service.impl;

import com.SalonBelleza.salon.domain.CategoriaDomain;
import com.SalonBelleza.salon.repository.CategoriaRepository;
import com.SalonBelleza.salon.service.CategoriaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
/**
 *
 * @author sxyn2
 */
@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaDomain> getCategorias() {
        return categoriaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaDomain getCategoria(CategoriaDomain categoria) {
        return categoriaRepository.findById(categoria.getIdCategoria()).orElse(null);
    }

    @Override
    @Transactional
    public void save(CategoriaDomain categoria) {
        categoriaRepository.save(categoria);
    }

    @Override
    @Transactional
    public void delete(CategoriaDomain categoria) {
        categoriaRepository.delete(categoria);
    }
}