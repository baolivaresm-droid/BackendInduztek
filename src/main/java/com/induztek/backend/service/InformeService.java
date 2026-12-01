package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.CondicionesAmbientales;
import com.induztek.backend.model.Informe;
import com.induztek.backend.repository.InformeRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InformeService {

    private final InformeRepository repository;

    public InformeService(InformeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Informe> findAll() {
        return repository.findAllByOrderByFechaHoraDescIdDesc();
    }

    @Transactional(readOnly = true)
    public Informe findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Informe no encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public Informe findByMedicion(Long medicionId) {
        return repository.findByMedicionId(medicionId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Informe no encontrado para la medicion: " + medicionId
            ));
    }

    @Transactional(readOnly = true)
    public List<Informe> findByFiltro(String campo, Long valor) {
        return switch (campo) {
            case "maquina" -> repository.findByMaquinaId(valor);
            case "empresa" -> repository.findByEmpresaId(valor);
            case "sucursal" -> repository.findBySucursalId(valor);
            case "usuario" -> repository.findByUsuarioId(valor);
            default -> repository.findAllByOrderByFechaHoraDescIdDesc();
        };
    }

    @Transactional
    public Informe create(Informe data) {
        if (repository.findByMedicionId(data.getMedicionId()).isPresent()) {
            throw new ConflictException(
                "Ya existe un informe para la medicion " + data.getMedicionId()
            );
        }
        data.setId(null);
        if (data.getCondiciones() == null) {
            data.setCondiciones(new CondicionesAmbientales());
        }
        return repository.save(data);
    }

    @Transactional
    public Informe update(Long id, Informe data) {
        Informe actual = findById(id);
        repository.findByMedicionId(data.getMedicionId()).ifPresent(existente -> {
            if (!existente.getId().equals(id)) {
                throw new ConflictException(
                    "Ya existe un informe para la medicion " + data.getMedicionId()
                );
            }
        });
        actual.setMedicionId(data.getMedicionId());
        actual.setEmpresaId(data.getEmpresaId());
        actual.setSucursalId(data.getSucursalId());
        actual.setMaquinaId(data.getMaquinaId());
        actual.setUsuarioId(data.getUsuarioId());
        actual.setCodigo(data.getCodigo());
        actual.setCategoria(data.getCategoria());
        actual.setValores(data.getValores());
        actual.setObservaciones(data.getObservaciones());
        actual.setPrecio(data.getPrecio());
        actual.setFechaHora(data.getFechaHora());
        actual.setPreviaValores(data.getPreviaValores());
        actual.setPreviaFecha(data.getPreviaFecha());
        if (data.getCondiciones() != null) {
            actual.setCondiciones(data.getCondiciones());
        }
        return repository.save(actual);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
