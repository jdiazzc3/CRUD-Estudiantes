package org.test.co.crudestudiantes.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.test.co.crudestudiantes.dtos.ApiResponse;
import org.test.co.crudestudiantes.dtos.EstudianteDTO;
import org.test.co.crudestudiantes.service.EstudianteService;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EstudianteDTO>>> obtenerTodos() {
        List<EstudianteDTO> estudiantes = estudianteService.obtenerTodos();
        ApiResponse<List<EstudianteDTO>> response = new ApiResponse<>(estudiantes, 200, "Estudiantes obtenidos exitosamente");
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EstudianteDTO>> crear(@RequestBody EstudianteDTO estudianteDTO) {
        EstudianteDTO nuevoEstudiante = estudianteService.crear(estudianteDTO);
        ApiResponse<EstudianteDTO> response = new ApiResponse<>(nuevoEstudiante, 201, "Estudiante creado exitosamente");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EstudianteDTO>> actualizar(@PathVariable Long id, @RequestBody EstudianteDTO estudianteDTO) {
        try {
            EstudianteDTO estudianteActualizado = estudianteService.actualizar(id, estudianteDTO);
            ApiResponse<EstudianteDTO> response = new ApiResponse<>(estudianteActualizado, 200, "Estudiante actualizado exitosamente");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<EstudianteDTO> response = new ApiResponse<>(null, 404, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        try {
            estudianteService.eliminar(id);
            ApiResponse<Void> response = new ApiResponse<>(null, 204, "Estudiante eliminado exitosamente");
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
        } catch (RuntimeException e) {
            ApiResponse<Void> response = new ApiResponse<>(null, 404, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}
