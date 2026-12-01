package com.induztek.backend.repository;

import com.induztek.backend.model.Maquina;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaquinaRepository extends JpaRepository<Maquina, Long> {

    List<Maquina> findAllByOrderBySucursalIdAscCategoriaAscCodigoAsc();

    List<Maquina> findBySucursalIdOrderByCategoriaAscCodigoAsc(Long sucursalId);

    List<Maquina> findByEstadoOrderByIdDesc(String estado);

    Optional<Maquina> findBySucursalIdAndCodigo(Long sucursalId, String codigo);

    boolean existsBySucursalIdAndCodigo(Long sucursalId, String codigo);

    boolean existsBySucursalIdAndCodigoAndIdNot(Long sucursalId, String codigo, Long id);
}
