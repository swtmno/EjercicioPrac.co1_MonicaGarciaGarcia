/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.controllers;

import com.SalonBelleza.salon.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
/**
 *
 * @author sxyn2
 */
@Controller
public class IndexController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping("/")
    public String inicio(Model model) {

        var servicios = servicioService.getServicios();
        model.addAttribute("servicios", servicios);
        
        return "index"; 
    }
    @GetMapping("/contacto")
    public String contacto() {
   
        return "contacto";
    }
}