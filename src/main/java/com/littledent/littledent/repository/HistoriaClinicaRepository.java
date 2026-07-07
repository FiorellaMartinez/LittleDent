package com.littledent.littledent.repository;

import com.littledent.littledent.model.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica,Integer>{

    List<HistoriaClinica> findByPacienteId(Integer pacienteId);

}