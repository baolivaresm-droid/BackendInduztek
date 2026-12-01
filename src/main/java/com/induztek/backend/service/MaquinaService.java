package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.Maquina;
import com.induztek.backend.repository.MaquinaRepository;
import com.induztek.backend.repository.SucursalRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MaquinaService {

    private final MaquinaRepository repository;
    private final SucursalRepository sucursalRepository;

    public MaquinaService(MaquinaRepository repository, SucursalRepository sucursalRepository) {
        this.repository = repository;
        this.sucursalRepository = sucursalRepository;
    }

    @Transactional(readOnly = true)
    public List<Maquina> findAll(Long sucursalId, String estado) {
        if (sucursalId != null) {
            return repository.findBySucursalIdOrderByCategoriaAscCodigoAsc(sucursalId);
        }
        if (estado != null && !estado.isBlank()) {
            return repository.findByEstadoOrderByIdDesc(estado.trim().toUpperCase());
        }
        return repository.findAllByOrderBySucursalIdAscCategoriaAscCodigoAsc();
    }

    @Transactional(readOnly = true)
    public Maquina findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Maquina no encontrada: " + id));
    }

    @Transactional
    public Maquina create(Maquina data) {
        validarSucursal(data.getSucursalId());
        if (repository.existsBySucursalIdAndCodigo(data.getSucursalId(), data.getCodigo())) {
            throw new ConflictException("Ya existe la maquina " + data.getCodigo() + " en esa sucursal");
        }
        data.setId(null);
        return repository.save(data);
    }

    @Transactional
    public Maquina update(Long id, Maquina data) {
        Maquina actual = findById(id);
        validarSucursal(data.getSucursalId());
        if (repository.existsBySucursalIdAndCodigoAndIdNot(
            data.getSucursalId(), data.getCodigo(), id
        )) {
            throw new ConflictException("Ya existe la maquina " + data.getCodigo() + " en esa sucursal");
        }
        actual.setSucursalId(data.getSucursalId());
        actual.setCategoria(data.getCategoria());
        actual.setCodigo(data.getCodigo());
        actual.setDescripcion(data.getDescripcion());
        actual.setEstado(data.getEstado());
        actual.setCreadoPor(data.getCreadoPor());
        return repository.save(actual);
    }

    @Transactional
    public void delete(Long id) {
        Maquina maquina = findById(id);
        // Mediciones e informes se eliminan por cascada.
        repository.delete(maquina);
    }

    private void validarSucursal(Long sucursalId) {
        if (sucursalId == null || !sucursalRepository.existsById(sucursalId)) {
            throw new ResourceNotFoundException("Sucursal no encontrada: " + sucursalId);
        }
    }
}
