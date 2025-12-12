package org.test.co.crudestudiantes.service;

import org.springframework.stereotype.Service;
import org.test.co.crudestudiantes.domain.Estudiante;
import org.test.co.crudestudiantes.dtos.EstudianteDTO;
import org.test.co.crudestudiantes.mapper.EstudianteMapper;
import org.test.co.crudestudiantes.repository.EstudianteRepository;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<EstudianteDTO> obtenerTodos() {
        return estudianteRepository.findAll()
                .stream()
                .map(EstudianteMapper::entityToDto)
                .toList();
    }

    public EstudianteDTO crear(EstudianteDTO dto) {
        Estudiante estudiante = EstudianteMapper.dtoToEntity(dto);
        Estudiante guardado = estudianteRepository.save(estudiante);
        return EstudianteMapper.entityToDto(guardado);
    }

    public void eliminar(Long id) {
        if (!estudianteRepository.existsById(id)) {
            throw new RuntimeException("Estudiante con ID " + id + " no encontrado");
        }
        estudianteRepository.deleteById(id);
    }

    //actualizar estudiante
    public EstudianteDTO actualizar(Long id, EstudianteDTO dto) {
        Estudiante estudianteExistente = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        estudianteExistente.setNombre(dto.getNombre());
        estudianteExistente.setApellido(dto.getApellido());
        Estudiante actualizado = estudianteRepository.save(estudianteExistente);
        return EstudianteMapper.entityToDto(actualizado);
    }
}

