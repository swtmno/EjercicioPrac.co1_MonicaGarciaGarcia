package com.SalonBelleza.salon.controllers;

import com.SalonBelleza.salon.domain.ServicioDomain;
import com.SalonBelleza.salon.domain.CategoriaDomain;
import com.SalonBelleza.salon.service.ServicioService;
import com.SalonBelleza.salon.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listarServicios(Model model) {
        model.addAttribute("servicios", servicioService.getServicios());
        return "servicios/listado";
    }

    @GetMapping("/nuevo")
    public String nuevoServicio(Model model) {
        model.addAttribute("servicio", new ServicioDomain());
        model.addAttribute("categorias", categoriaService.getCategorias());
        return "servicios/formulario";
    }

    @PostMapping("/guardar")
    public String guardarServicio(@ModelAttribute ServicioDomain servicio) {
        servicioService.save(servicio);
        return "redirect:/servicios";
    }

    @GetMapping("/editar/{id}")
    public String editarServicio(@PathVariable("id") Long id, Model model) {
        model.addAttribute("servicio", servicioService.getServicio(id));
        model.addAttribute("categorias", categoriaService.getCategorias());
        return "servicios/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarServicio(@PathVariable("id") Long id) {
        ServicioDomain servicio = new ServicioDomain();
        servicio.setIdServicio(id);
        servicioService.delete(servicio);
        return "redirect:/servicios";
    }
}