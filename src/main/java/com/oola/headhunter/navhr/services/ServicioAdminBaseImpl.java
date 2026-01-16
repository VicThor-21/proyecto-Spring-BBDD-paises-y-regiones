package com.oola.headhunter.navhr.services;

import com.oola.headhunter.navhr.controllers.BuscadorPaisesController;
import com.oola.headhunter.navhr.entities.Pais;
import com.oola.headhunter.navhr.repositories.PaisRepository;
import com.oola.headhunter.navhr.services.exceptions.CodigoException;
import com.oola.headhunter.navhr.services.exceptions.ServicioExcepcion;
import com.oola.headhunter.navhr.services.exceptions.TipoException;
import com.oola.headhunter.navhr.services.interfaces.ServicioAdminBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ServicioAdminBaseImpl implements ServicioAdminBase {
    Logger log = LoggerFactory.getLogger(ServicioAdminBaseImpl.class);

    PaisRepository repositorio;

    //Inyeccion por constructor
    public ServicioAdminBaseImpl(PaisRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void crearPais(Pais pais) throws ServicioExcepcion{
        log.info("[crearPais]");
        log.debug("[pais:{}]",pais);

        try {
            validar(pais);
            repositorio.save(pais);
        }catch(Exception e){
            log.error(e.getMessage(),e);
            throw new ServicioExcepcion(e.getMessage(), TipoException.GENERAL, CodigoException.ERROR_GENERAL);
        }
    }

    private void validar(Pais pais) throws ServicioExcepcion{
        //TODO aumentar la validación
        
    }


}
