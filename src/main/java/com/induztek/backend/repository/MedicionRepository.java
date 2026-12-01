package com.induztek.backend.repository;

import com.induztek.backend.model.Medicion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicionRepository extends JpaRepository<Medicion, Long> {

    List<Medicion> findAllByOrderByFechaHoraDescIdDesc();

    List<Medicion> findByMaquinaIdOrderByFechaHoraDescIdDesc(Long maquinaId);
}
