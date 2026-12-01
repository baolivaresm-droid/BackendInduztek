package com.induztek.backend.repository;

import com.induztek.backend.model.Empresa;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    List<Empresa> findAllByOrderByNombreAsc();

    boolean existsByRut(String rut);

    boolean existsByRutAndIdNot(String rut, Long id);
}
