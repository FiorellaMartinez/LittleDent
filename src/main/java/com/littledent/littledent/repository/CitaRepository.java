package com.littledent.littledent.repository;

import com.littledent.littledent.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Integer> {

    List<Cita> findByPacienteId(Integer pacienteId);

    List<Cita> findByFecha(LocalDate fecha);

}