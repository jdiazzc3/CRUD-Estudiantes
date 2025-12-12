package org.test.co.crudestudiantes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.co.crudestudiantes.domain.Estudiante;
import org.test.co.crudestudiantes.projections.EstudianteProjection;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    List<EstudianteProjection> findAllProjectedBy();

}
