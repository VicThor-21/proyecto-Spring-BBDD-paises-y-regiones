package com.oola.headhunter.navhr.services;

import com.oola.headhunter.navhr.entities.Pais;
import com.oola.headhunter.navhr.repositories.PaisRepository;
import com.oola.headhunter.navhr.services.exceptions.CodigoException;
import com.oola.headhunter.navhr.services.exceptions.ServicioExcepcion;
import com.oola.headhunter.navhr.services.exceptions.TipoException;
import com.oola.headhunter.navhr.services.interfaces.ServicioBuscadores;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioBuscadoresImpl implements ServicioBuscadores {

    Logger log=LoggerFactory.getLogger(ServicioBuscadoresImpl.class);

    //@Autowired
    PaisRepository repositorio;

    //inyeccion de dependencia creando contructor y no hace poner @Autowired
    public ServicioBuscadoresImpl(PaisRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Pais> buscarPaises(String nombre) throws ServicioExcepcion{
        log.info("buscarPaises");
        log.info("[nombre:{}]",nombre);
        try {
            if (nombre == null || nombre.trim().isEmpty())
                return repositorio.findAll();
            return repositorio.findByNombre(nombre);
        }catch (Exception e){
            log.error(e.getMessage(),e);
            throw new ServicioExcepcion(e.getMessage(), TipoException.GENERAL, CodigoException.ERROR_GENERAL);
        }
    }
}
