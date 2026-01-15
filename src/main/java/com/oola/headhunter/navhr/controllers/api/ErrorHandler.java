package com.oola.headhunter.navhr.controllers.api;

import com.oola.headhunter.navhr.services.exceptions.ServicioExcepcion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice   //clase para estar pendiente de la gestion de errores de los controladores
public class ErrorHandler {
    Logger log= LoggerFactory.getLogger(ErrorHandler.class);


    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handlerException(){
        log.info("[handlerException]");
        return "Error General";
    }

    @ExceptionHandler(ServicioExcepcion.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String handlerServicioException(ServicioExcepcion se){
        log.info("[handlerServicioException]");
        return "Error de Servicio";
    }
}
