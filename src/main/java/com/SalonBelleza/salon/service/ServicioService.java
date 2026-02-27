/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.SalonBelleza.salon.service;

import com.SalonBelleza.salon.domain.ServicioDomain;
import java.util.List;
/**
 *
 * @author sxyn2
 */
public interface ServicioService {

    public List<ServicioDomain> getServicios();
    public ServicioDomain getServicio(ServicioDomain servicio);
    public void save(ServicioDomain servicio);
    public void delete(ServicioDomain servicio);

    public ServicioDomain getServicio(Long idServicio);
}
