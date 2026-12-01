package com.induztek.backend.repository;

import com.induztek.backend.model.Asignacion;
import com.induztek.backend.model.AsignacionId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AsignacionRepository extends JpaRepository<Asignacion, AsignacionId> {

    List<Asignacion> findByUsuarioId(Long usuarioId);

    List<Asignacion> findBySucursalId(Long sucursalId);

    boolean existsByUsuarioIdAndSucursalId(Long usuarioId, Long sucursalId);

    void deleteByUsuarioIdAndSucursalId(Long usuarioId, Long sucursalId);

    void deleteByUsuarioId(Long usuarioId);

    void deleteBySucursalId(Long sucursalId);
}
