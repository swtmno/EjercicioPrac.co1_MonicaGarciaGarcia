package com.SalonBelleza.salon.controllers;

import com.SalonBelleza.salon.domain.CategoriaDomain;
import com.SalonBelleza.salon.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.getCategorias());
        return "categorias/listado"; // Vista Thymeleaf
    }

    @GetMapping("/nuevo")
    public String nuevaCategoria(Model model) {
        model.addAttribute("categoria", new CategoriaDomain());
        return "categorias/formulario";
    }

    @PostMapping("/guardar")
    public String guardarCategoria(@ModelAttribute CategoriaDomain categoria) {
        categoriaService.save(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String editarCategoria(@PathVariable("id") Long id, Model model) {
        CategoriaDomain categoria = new CategoriaDomain();
        categoria.setIdCategoria(id);
        model.addAttribute("categoria", categoriaService.getCategoria(categoria));
        return "categorias/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCategoria(@PathVariable("id") Long id) {
        CategoriaDomain categoria = new CategoriaDomain();
        categoria.setIdCategoria(id);
        categoriaService.delete(categoria);
        return "redirect:/categorias";
    }
}