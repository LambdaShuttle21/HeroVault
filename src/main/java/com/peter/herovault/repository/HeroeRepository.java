package com.peter.herovault.repository;

import com.peter.herovault.entity.Heroe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HeroeRepository extends JpaRepository<Heroe, Long> {

    List<Heroe> findByEnMisionTrue();
}