package com.induztek.backend.repository;

import com.induztek.backend.model.Informe;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InformeRepository extends JpaRepository<Informe, Long> {

    List<Informe> findAllByOrderByFechaHoraDescIdDesc();

    Optional<Informe> findByMedicionId(Long medicionId);

    List<Informe> findByMaquinaId(Long maquinaId);

    List<Informe> findByEmpresaId(Long empresaId);

    List<Informe> findBySucursalId(Long sucursalId);

    List<Informe> findByUsuarioId(Long usuarioId);

    void deleteByUsuarioId(Long usuarioId);
}
