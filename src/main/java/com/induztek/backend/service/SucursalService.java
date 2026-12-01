package com.induztek.backend.service;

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
public class SucursalService {

    private final SucursalRepository repository;
    private final EmpresaRepository empresaRepository;
    private final AsignacionRepository asignacionRepository;

    public SucursalService(
        SucursalRepository repository,
        EmpresaRepository empresaRepository,
        AsignacionRepository asignacionRepository
    ) {
        this.repository = repository;
        this.empresaRepository = empresaRepository;
        this.asignacionRepository = asignacionRepository;
    }

    @Transactional(readOnly = true)
    public List<Sucursal> findAll(Long empresaId) {
        if (empresaId == null) {
            return repository.findAllByOrderByNombreAsc();
        }
        return repository.findByEmpresaIdOrderByNombreAsc(empresaId);
    }

    @Transactional(readOnly = true)
    public Sucursal findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada: " + id));
    }

    @Transactional
    public Sucursal create(Sucursal data) {
        validarEmpresa(data.getEmpresaId());
        data.setId(null);
        return repository.save(data);
    }

    @Transactional
    public Sucursal update(Long id, Sucursal data) {
        Sucursal actual = findById(id);
        validarEmpresa(data.getEmpresaId());
        actual.setEmpresaId(data.getEmpresaId());
        actual.setNombre(data.getNombre());
        actual.setDireccion(data.getDireccion());
        actual.setComuna(data.getComuna());
        actual.setTelefono(data.getTelefono());
        return repository.save(actual);
    }

    @Transactional
    public void delete(Long id) {
        Sucursal sucursal = findById(id);
        asignacionRepository.deleteBySucursalId(id);
        // Las maquinas, mediciones e informes se eliminan por cascada.
        repository.delete(sucursal);
    }

    private void validarEmpresa(Long empresaId) {
        Empresa empresa = empresaRepository.findById(empresaId)
            .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada: " + empresaId));
        if (empresa.getId() == null) {
            throw new ResourceNotFoundException("Empresa no encontrada: " + empresaId);
        }
    }
}
