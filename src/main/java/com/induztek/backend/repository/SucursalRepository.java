package com.induztek.backend.repository;

import com.induztek.backend.model.Sucursal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {

    List<Sucursal> findAllByOrderByNombreAsc();

    List<Sucursal> findByEmpresaIdOrderByNombreAsc(Long empresaId);

    boolean existsByEmpresaIdAndNombreIgnoreCase(Long empresaId, String nombre);
}
