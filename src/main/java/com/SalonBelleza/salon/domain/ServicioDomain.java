/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.domain;

import jakarta.persistence.*;
import java.io.Serializable;
/**
 *
 * @author sxyn2
 */
@Entity
@Table(name = "servicio") 
public class ServicioDomain implements Serializable {

    private static final long serialVersionUID = 1L;
    
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idServicio;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombreServicio;

    @Column(name = "precio", nullable = false)
    private double precioServicio;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaDomain categoria;
    
    public ServicioDomain() {}

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Long getIdServicio() {
        return idServicio;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public double getPrecioServicio() {
        return precioServicio;
    }

    public CategoriaDomain getCategoria() {
        return categoria;
    }

    public void setIdServicio(Long idServicio) {
        this.idServicio = idServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public void setPrecioServicio(double precioServicio) {
        this.precioServicio = precioServicio;
    }

    public void setCategoria(CategoriaDomain categoria) {
        this.categoria = categoria;
    }
    
    
}