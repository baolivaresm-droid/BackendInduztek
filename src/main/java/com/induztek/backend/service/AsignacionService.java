package com.induztek.backend.service;

import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.Asignacion;
import com.induztek.backend.repository.AsignacionRepository;
import com.induztek.backend.repository.SucursalRepository;
import com.induztek.backend.repository.UsuarioRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AsignacionService {

    private final AsignacionRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final SucursalRepository sucursalRepository;

    public AsignacionService(
        AsignacionRepository repository,
        UsuarioRepository usuarioRepository,
        SucursalRepository sucursalRepository
    ) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.sucursalRepository = sucursalRepository;
    }

    @Transactional(readOnly = true)
    public List<Asignacion> findAll(Long usuarioId, Long sucursalId) {
        if (usuarioId != null) {
            return repository.findByUsuarioId(usuarioId);
        }
        if (sucursalId != null) {
            return repository.findBySucursalId(sucursalId);
        }
        return repository.findAll();
    }

    @Transactional
    public Asignacion create(Asignacion data) {
        if (!usuarioRepository.existsById(data.getUsuarioId())) {
            throw new ResourceNotFoundException("Usuario no encontrado: " + data.getUsuarioId());
        }
        if (!sucursalRepository.existsById(data.getSucursalId())) {
            throw new ResourceNotFoundException("Sucursal no encontrada: " + data.getSucursalId());
        }
        if (repository.existsByUsuarioIdAndSucursalId(data.getUsuarioId(), data.getSucursalId())) {
            return data;
        }
        return repository.save(data);
    }

    @Transactional
    public void delete(Long usuarioId, Long sucursalId) {
        repository.deleteByUsuarioIdAndSucursalId(usuarioId, sucursalId);
    }
}
