package com.oola.headhunter.navhr.services.exceptions;

import com.oola.headhunter.navhr.services.exceptions.TipoException;

public class ServicioExcepcion extends Exception{

    private final TipoException tipo;
    private final String codigo;

    public ServicioExcepcion(String mensaje,TipoException tipo, String codigo){
        super(mensaje);
        this.tipo=tipo;
        this.codigo=codigo;
    }

    public TipoException getTipo() {
        return tipo;
    }

    public String getCodigo() {
        return codigo;
    }

}
