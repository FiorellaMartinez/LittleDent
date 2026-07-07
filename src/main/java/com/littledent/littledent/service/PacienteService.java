package com.littledent.littledent.service;

import com.littledent.littledent.model.Paciente;
import com.littledent.littledent.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repo;

    public PacienteService(PacienteRepository repo) {
        this.repo = repo;
    }

    // LISTAR
    public List<Paciente> listar() {
        return repo.findAll();
    }

    // BUSCAR POR ID
    public Paciente buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // BUSCAR POR DNI
    public Paciente buscarPorDni(String dni) {
        return repo.findByDni(dni).orElse(null);
    }

    // GUARDAR
    public Paciente guardar(Paciente paciente) {

        if (repo.findByDni(paciente.getDni()).isPresent()) {
            throw new RuntimeException("Ya existe un paciente con ese DNI.");
        }

        return repo.save(paciente);
    }

    // ACTUALIZAR
    public Paciente actualizar(Integer id, Paciente paciente) {

        Paciente existente = buscarPorId(id);

        if (existente == null) {
            return null;
        }

        existente.setDni(paciente.getDni());
        existente.setNombres(paciente.getNombres());
        existente.setApellidos(paciente.getApellidos());
        existente.setFechaNacimiento(paciente.getFechaNacimiento());
        existente.setSexo(paciente.getSexo());
        existente.setCorreo(paciente.getCorreo());
        existente.setTelefono(paciente.getTelefono());
        existente.setDireccion(paciente.getDireccion());
        existente.setOcupacion(paciente.getOcupacion());
        existente.setContactoEmergencia(paciente.getContactoEmergencia());
        existente.setTelefonoEmergencia(paciente.getTelefonoEmergencia());
        existente.setObservaciones(paciente.getObservaciones());

        return repo.save(existente);
    }

    // ELIMINAR
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

}