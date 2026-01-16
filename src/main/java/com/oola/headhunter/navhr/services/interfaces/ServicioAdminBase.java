package com.oola.headhunter.navhr.services.interfaces;

import com.oola.headhunter.navhr.entities.Pais;
import com.oola.headhunter.navhr.services.exceptions.ServicioExcepcion;

public interface ServicioAdminBase {
    public void crearPais(Pais pais) throws ServicioExcepcion;
}
