/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.service;

import com.SalonBelleza.salon.domain.CategoriaDomain;
import java.util.List;
/**
 *
 * @author sxyn2
 */
public interface CategoriaService {
    public List<CategoriaDomain> getCategorias();
    public CategoriaDomain getCategoria(CategoriaDomain categoria);
    public void save(CategoriaDomain categoria);
    public void delete(CategoriaDomain categoria);
}
