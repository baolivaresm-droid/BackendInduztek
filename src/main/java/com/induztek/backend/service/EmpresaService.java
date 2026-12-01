package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.Empresa;
import com.induztek.backend.model.Sucursal;
import com.induztek.backend.repository.AsignacionRepository;
import com.induztek.backend.repository.EmpresaRepository;
import com.induztek.backend.repository.SucursalRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpresaService {

    private final EmpresaRepository repository;
    private final SucursalRepository sucursalRepository;
    private final AsignacionRepository asignacionRepository;

    public EmpresaService(
        EmpresaRepository repository,
        SucursalRepository sucursalRepository,
        AsignacionRepository asignacionRepository
    ) {
        this.repository = repository;
        this.sucursalRepository = sucursalRepository;
        this.asignacionRepository = asignacionRepository;
    }

    @Transactional(readOnly = true)
    public List<Empresa> findAll() {
        return repository.findAllByOrderByNombreAsc();
    }

    @Transactional(readOnly = true)
    public Empresa findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada: " + id));
    }

    @Transactional
    public Empresa create(Empresa data) {
        String rut = normalizar(data.getRut());
        if (repository.existsByRut(rut)) {
            throw new ConflictException("Ya existe una empresa con el RUT " + rut);
        }
        data.setId(null);
        data.setRut(rut);
        return repository.save(data);
    }

    @Transactional
    public Empresa update(Long id, Empresa data) {
        Empresa actual = findById(id);
        String rut = normalizar(data.getRut());
        if (repository.existsByRutAndIdNot(rut, id)) {
            throw new ConflictException("Ya existe otra empresa con el RUT " + rut);
        }
        actual.setNombre(data.getNombre());
        actual.setRut(rut);
        return repository.save(actual);
    }

    @Transactional
    public void delete(Long id) {
        Empresa empresa = findById(id);
        List<Sucursal> sucursales = sucursalRepository.findByEmpresaIdOrderByNombreAsc(id);
        for (Sucursal sucursal : sucursales) {
            asignacionRepository.deleteBySucursalId(sucursal.getId());
        }
        // Las sucursales, maquinas, mediciones e informes se eliminan por cascada.
        repository.delete(empresa);
    }

    private String normalizar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
