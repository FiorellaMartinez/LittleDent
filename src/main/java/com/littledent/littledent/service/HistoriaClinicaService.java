package com.littledent.littledent.service;

import com.littledent.littledent.model.Cita;
import com.littledent.littledent.model.HistoriaClinica;
import com.littledent.littledent.model.Paciente;
import com.littledent.littledent.repository.CitaRepository;
import com.littledent.littledent.repository.HistoriaClinicaRepository;
import com.littledent.littledent.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoriaClinicaService {

    private final HistoriaClinicaRepository historiaRepo;
    private final PacienteRepository pacienteRepo;
    private final CitaRepository citaRepo;

    public HistoriaClinicaService(HistoriaClinicaRepository historiaRepo,
                                  PacienteRepository pacienteRepo,
                                  CitaRepository citaRepo) {

        this.historiaRepo = historiaRepo;
        this.pacienteRepo = pacienteRepo;
        this.citaRepo = citaRepo;
    }

    public List<HistoriaClinica> listar() {
        return historiaRepo.findAll();
    }

    public HistoriaClinica buscarPorId(Integer id) {
        return historiaRepo.findById(id).orElse(null);
    }

    public List<HistoriaClinica> listarPorPaciente(Integer pacienteId) {
        return historiaRepo.findByPacienteId(pacienteId);
    }

    public HistoriaClinica guardar(HistoriaClinica historia) {

        Paciente paciente = pacienteRepo.findById(
                historia.getPaciente().getId())
                .orElseThrow(() ->
                        new RuntimeException("Paciente no encontrado"));

        Cita cita = citaRepo.findById(
                historia.getCita().getId())
                .orElseThrow(() ->
                        new RuntimeException("Cita no encontrada"));

        // Validación profesional
        if (!cita.getPaciente().getId().equals(paciente.getId())) {
            throw new RuntimeException(
                    "La cita no pertenece al paciente.");
        }

        historia.setPaciente(paciente);
        historia.setCita(cita);

        return historiaRepo.save(historia);
    }

    public void eliminar(Integer id) {
        historiaRepo.deleteById(id);
    }

}