package org.test.co.crudestudiantes.mapper;

import org.test.co.crudestudiantes.domain.Estudiante;
import org.test.co.crudestudiantes.dtos.EstudianteDTO;

import java.util.List;

public class EstudianteMapper   {
    public static Estudiante dtoToEntity(EstudianteDTO estudianteDTO){
         return Estudiante.builder()
                .idEstudiante(estudianteDTO.getId())
                .nombre(estudianteDTO.getNombre())
                .apellido(estudianteDTO.getApellido())
                .build();
    }

    public static EstudianteDTO entityToDto(Estudiante estudiante){
        return EstudianteDTO.builder()
                .id(estudiante.getIdEstudiante())
                .nombre(estudiante.getNombre())
                .apellido(estudiante.getApellido())
                .build();
    }

    public static List <EstudianteDTO> entityListToDtoList(List<Estudiante> estudiantes){
        return estudiantes.stream()
                .map(EstudianteMapper::entityToDto)
                .toList();
    }

    public static List <Estudiante> dtoListToEntityList(List<EstudianteDTO> estudianteDTOS){
        return estudianteDTOS.stream()
                .map(EstudianteMapper::dtoToEntity)
                .toList();
    }
}
