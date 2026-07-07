package com.littledent.littledent.controller;

import com.littledent.littledent.model.Cita;
import com.littledent.littledent.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
@CrossOrigin(origins = "*")
public class CitaController {

    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cita>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cita> buscarPorId(@PathVariable Integer id) {

        Cita cita = service.buscarPorId(id);

        if (cita == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cita);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Cita>> listarPorPaciente(@PathVariable Integer pacienteId) {
        return ResponseEntity.ok(service.listarPorPaciente(pacienteId));
    }

    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<Cita>> listarPorFecha(@PathVariable LocalDate fecha) {
        return ResponseEntity.ok(service.listarPorFecha(fecha));
    }

    @PostMapping
    public ResponseEntity<Cita> guardar(@Valid @RequestBody Cita cita) {
        return new ResponseEntity<>(service.guardar(cita), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cita> actualizar(@PathVariable Integer id,
                                           @Valid @RequestBody Cita cita) {

        Cita actualizada = service.actualizar(id, cita);

        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {

        Cita cita = service.buscarPorId(id);

        if (cita == null) {
            return ResponseEntity.notFound().build();
        }

        service.eliminar(id);

        return ResponseEntity.ok("Cita eliminada correctamente.");
    }

}