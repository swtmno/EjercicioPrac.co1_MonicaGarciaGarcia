/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author sxyn2
 */
@Controller
@RequestMapping("/contacto")
public class ContactoController {

    @GetMapping
    public String mostrarFormulario(Model model) {
        return "contacto"; // Renderiza contacto.html
    }

    @PostMapping
    public String procesarFormulario(@RequestParam String nombre,
                                     @RequestParam String email,
                                     @RequestParam String mensaje,
                                     Model model) {
        model.addAttribute("confirmacion", "Gracias por tu mensaje, " + nombre + ". Lo hemos recibido.");
        return "contacto";
    }
}
