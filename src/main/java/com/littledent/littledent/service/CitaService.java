package com.littledent.littledent.service;

import com.littledent.littledent.model.Cita;
import com.littledent.littledent.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CitaService {

    private final CitaRepository repo;

    public CitaService(CitaRepository repo) {
        this.repo = repo;
    }

    public List<Cita> listar() {
        return repo.findAll();
    }

    public Cita buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Cita guardar(Cita cita) {
        return repo.save(cita);
    }

    public Cita actualizar(Integer id, Cita cita) {

        Cita existente = buscarPorId(id);

        if (existente == null) {
            return null;
        }

        existente.setFecha(cita.getFecha());
        existente.setHora(cita.getHora());
        existente.setMotivo(cita.getMotivo());
        existente.setEstado(cita.getEstado());
        existente.setObservaciones(cita.getObservaciones());
        existente.setPaciente(cita.getPaciente());

        return repo.save(existente);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

    public List<Cita> listarPorPaciente(Integer pacienteId) {
        return repo.findByPacienteId(pacienteId);
    }

    public List<Cita> listarPorFecha(LocalDate fecha) {
        return repo.findByFecha(fecha);
    }

}