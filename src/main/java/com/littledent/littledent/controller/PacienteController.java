package com.littledent.littledent.controller;

import com.littledent.littledent.model.Paciente;
import com.littledent.littledent.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    // ===========================
    // LISTAR TODOS LOS PACIENTES
    // ===========================
    @GetMapping
    public ResponseEntity<List<Paciente>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // ===========================
    // BUSCAR PACIENTE POR ID
    // ===========================
    @GetMapping("/{id}")
    public ResponseEntity<Paciente> buscarPorId(@PathVariable Integer id) {

        Paciente paciente = service.buscarPorId(id);

        if (paciente == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(paciente);
    }

    // ===========================
    // BUSCAR PACIENTE POR DNI
    // ===========================
    @GetMapping("/dni/{dni}")
    public ResponseEntity<Paciente> buscarPorDni(@PathVariable String dni) {

        Paciente paciente = service.buscarPorDni(dni);

        if (paciente == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(paciente);
    }

    // ===========================
    // REGISTRAR PACIENTE
    // ===========================
    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Paciente paciente) {

        try {

            Paciente nuevo = service.guardar(paciente);

            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());

        }

    }

    // ===========================
    // ACTUALIZAR PACIENTE
    // ===========================
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id,
                                        @Valid @RequestBody Paciente paciente) {

        try {

            Paciente actualizado = service.actualizar(id, paciente);

            if (actualizado == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(actualizado);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());

        }

    }

    // ===========================
    // ELIMINAR PACIENTE
    // ===========================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {

        Paciente paciente = service.buscarPorId(id);

        if (paciente == null) {
            return ResponseEntity.notFound().build();
        }

        service.eliminar(id);

        return ResponseEntity.ok("Paciente eliminado correctamente.");

    }

}