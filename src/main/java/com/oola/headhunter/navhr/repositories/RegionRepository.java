package com.oola.headhunter.navhr.repositories;

import com.oola.headhunter.navhr.entities.Region;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegionRepository extends JpaRepository<Region,Integer> {
 //aqui no habría que hacer test porque no hay metodos crados por nosotros o q dependan de nosotros
}
