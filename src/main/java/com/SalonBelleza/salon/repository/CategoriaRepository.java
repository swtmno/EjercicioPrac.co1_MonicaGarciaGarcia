/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.repository;

import com.SalonBelleza.salon.domain.CategoriaDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 *
 * @author sxyn2
 */
@Repository
public interface CategoriaRepository extends JpaRepository<CategoriaDomain, Long> {
}
