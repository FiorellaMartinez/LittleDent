package com.littledent.littledent.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PacienteDTO {

    private Integer id;

    @NotBlank(message = "El DNI es obligatorio")
    private String dni;

    @NotBlank(message = "Los nombres son obligatorios")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    private String apellidos;

    private LocalDate fechaNacimiento;

    private String sexo;

    @Email(message = "Correo inválido")
    private String correo;

    private String telefono;

    private String direccion;

    private String ocupacion;

    private String contactoEmergencia;

    private String telefonoEmergencia;

    private String observaciones;

}