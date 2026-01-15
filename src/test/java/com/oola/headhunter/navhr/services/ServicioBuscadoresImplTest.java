package com.oola.headhunter.navhr.services;

import com.oola.headhunter.navhr.entities.Pais;
import com.oola.headhunter.navhr.entities.Region;
import com.oola.headhunter.navhr.repositories.PaisRepository;
import com.oola.headhunter.navhr.services.exceptions.ServicioExcepcion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
//@SpringBootTest
class ServicioBuscadoresImplTest {
    private static Logger log= LoggerFactory.getLogger(ServicioBuscadoresImplTest.class);

    @Mock
    PaisRepository repositorio;

    @InjectMocks
    ServicioBuscadoresImpl servicio;

    @Test
    void buscarPaises_ok() throws ServicioExcepcion {
        log.info("[buscarPaises_ok]");

        List<Pais> paises=new ArrayList<>();
        paises.add(new Pais("XX","XXX",new Region(1,"")));
        Mockito.when(repositorio.findByNombre("XXX")).thenReturn(paises);
        assertEquals(1,servicio.buscarPaises("XXX").size());
    }
}