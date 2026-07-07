package com.vagasTI.Repository;

import com.vagasTI.Model.Recrutador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RecrutadorRepository extends JpaRepository<Recrutador, Integer> {}