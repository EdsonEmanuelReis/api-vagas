package com.vagasTI.Repository;

import com.vagasTI.Model.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VagasRepository extends JpaRepository<Vaga, Integer> {
    List<Vaga> findByArea(String area);
    List<Vaga> findByTecnologia(String tecnologia);
}
