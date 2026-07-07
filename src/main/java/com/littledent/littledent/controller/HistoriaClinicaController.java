package com.littledent.littledent.controller;

import com.littledent.littledent.model.HistoriaClinica;
import com.littledent.littledent.model.Cita;
import com.littledent.littledent.repository.CitaRepository;
import com.littledent.littledent.service.HistoriaClinicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historia-clinica")
@CrossOrigin("*")
public class HistoriaClinicaController {

    private final HistoriaClinicaService service;
    private final CitaRepository citaRepo;

    public HistoriaClinicaController(HistoriaClinicaService service,
                                      CitaRepository citaRepo) {
        this.service = service;
        this.citaRepo = citaRepo;
    }

    // =========================
    // LISTAR TODAS LAS HISTORIAS
    // =========================
    @GetMapping
    public List<HistoriaClinica> listar() {
        return service.listar();
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinica> buscar(@PathVariable Integer id) {
        HistoriaClinica historia = service.buscarPorId(id);
        if (historia == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(historia);
    }

    // =========================
    // BUSCAR HISTORIAS POR PACIENTE
    // =========================
    @GetMapping("/paciente/{pacienteId}")
    public List<HistoriaClinica> porPaciente(@PathVariable Integer pacienteId) {
        return service.listarPorPaciente(pacienteId);
    }

    // =========================
    // CREAR HISTORIA CLÍNICA
    // =========================
    @PostMapping
    public ResponseEntity<HistoriaClinica> crear(@RequestBody HistoriaClinica historia) {

        HistoriaClinica guardada = service.guardar(historia);

        // =========================
        // 🔥 MEJORA FUTURA: marcar cita como ATENDIDA
        // =========================
        Cita cita = guardada.getCita();

        if (cita != null) {
            cita.setEstado("ATENDIDA"); // o Enum si lo tienes mejor estructurado
            citaRepo.save(cita);
        }

        return ResponseEntity.ok(guardada);
    }

    // =========================
    // ELIMINAR HISTORIA
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}