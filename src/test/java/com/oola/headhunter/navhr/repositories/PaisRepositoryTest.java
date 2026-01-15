package com.oola.headhunter.navhr.repositories;

import com.oola.headhunter.navhr.entities.Pais;
import com.oola.headhunter.navhr.entities.Region;
import com.oola.headhunter.navhr.services.ServicioBuscadoresImpl;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class PaisRepositoryTest {
    private static Logger log= LoggerFactory.getLogger(PaisRepositoryTest.class);

    @Autowired
    PaisRepository repository;

    @BeforeAll // Se utiliza para tema de conexion o configuracion de la app (ej: config hibernate)
    static void antesDeTodos(){
        log.info("[antesDeTodos]");
    }

    @BeforeEach
    void antesDeCadaTest(){
        log.info("[antesDeCadaTest]");
        Pais pais=new Pais("ES", "Espania", new Region(1,""));
        repository.save(pais);
    }


    @Test
    void findByNombre_ok() {
        log.info("[findByNombre_ok]");
        assertEquals ("ES",repository.findByNombre("Espania").get(0).getId());
        assertEquals (1,repository.findByNombre("Espania").size());
    }

    @Test
    @DisplayName("encontrar por nombre - fallido") // para ver la etiqueta en los informes de los test(estructura test)
    void findByNombre_ko() {
        log.info("[findByNombre_ko]");
        assertEquals (0,repository.findByNombre("XX").size());

    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3})
    void countByRegion_ok(int region_id){
        log.info("[countByRegion_ok]");
        Region region=new Region(region_id, "");
        List<Pais> paises=repository.findAll();
        long num_pais=paises.stream().filter(p -> p.getRegion().getId()==region_id).count(); //PASAR INTERFAZ STREAM - LAMDAS
        assertEquals(num_pais,repository.countByRegion(region));
    }

    @Test
    void countByRegion_ko(){
        log.info("[countByRegion_ko]");
        Region region=new Region(0, "");
        assertEquals(0,repository.countByRegion(region));
    }

    @AfterEach
    void despuesDeCadaTest(){
        log.info("[despuesDeCadaTest]");
    }

    @AfterAll // Se utiliza para dejar la configuracion como estaba
    static void despuesDeTodos(){
        log.info("[despuesDeTodos]");
    }
}