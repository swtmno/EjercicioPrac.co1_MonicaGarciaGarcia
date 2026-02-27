/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
/**
 *
 * @author sxyn2
 */
@Entity
@Table(name = "categoria")
public class CategoriaDomain implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idCategoria;

    @Column(name = "nombre")
    private String nombreCategoria;

    @OneToMany(mappedBy = "categoria")
    private List<ServicioDomain> servicios;
    
    public CategoriaDomain() {}

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public List<ServicioDomain> getServicios() {
        return servicios;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public void setServicios(List<ServicioDomain> servicios) {
        this.servicios = servicios;
    }
    
    
}
    
