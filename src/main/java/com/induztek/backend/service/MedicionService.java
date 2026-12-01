package com.induztek.backend.service;

import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.CondicionesAmbientales;
import com.induztek.backend.model.Medicion;
import com.induztek.backend.repository.MaquinaRepository;
import com.induztek.backend.repository.MedicionRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicionService {

    private final MedicionRepository repository;
    private final MaquinaRepository maquinaRepository;

    public MedicionService(MedicionRepository repository, MaquinaRepository maquinaRepository) {
        this.repository = repository;
        this.maquinaRepository = maquinaRepository;
    }

    @Transactional(readOnly = true)
    public List<Medicion> findAll(Long maquinaId) {
        if (maquinaId == null) {
            return repository.findAllByOrderByFechaHoraDescIdDesc();
        }
        return repository.findByMaquinaIdOrderByFechaHoraDescIdDesc(maquinaId);
    }

    @Transactional(readOnly = true)
    public Medicion findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Medicion no encontrada: " + id));
    }

    @Transactional
    public Medicion create(Medicion data) {
        validarMaquina(data.getMaquinaId());
        data.setId(null);
        if (data.getCondiciones() == null) {
            data.setCondiciones(new CondicionesAmbientales());
        }
        return repository.save(data);
    }

    @Transactional
    public Medicion update(Long id, Medicion data) {
        Medicion actual = findById(id);
        validarMaquina(data.getMaquinaId());
        actual.setMaquinaId(data.getMaquinaId());
        actual.setUsuarioId(data.getUsuarioId());
        actual.setValores(data.getValores());
        actual.setObservaciones(data.getObservaciones());
        actual.setFechaHora(data.getFechaHora());
        actual.setPrecio(data.getPrecio());
        if (data.getCondiciones() != null) {
            actual.setCondiciones(data.getCondiciones());
        }
        return repository.save(actual);
    }

    @Transactional
    public void delete(Long id) {
        Medicion medicion = findById(id);
        // El informe asociado se elimina por cascada.
        repository.delete(medicion);
    }

    private void validarMaquina(Long maquinaId) {
        if (maquinaId == null || !maquinaRepository.existsById(maquinaId)) {
            throw new ResourceNotFoundException("Maquina no encontrada: " + maquinaId);
        }
    }
}
