package com.induztek.backend.controller;

import com.induztek.backend.model.Informe;
import com.induztek.backend.service.InformeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/informes")
public class InformeController {

    private final InformeService service;

    public InformeController(InformeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Informe> getAll(
        @RequestParam(required = false) String campo,
        @RequestParam(required = false) Long valor
    ) {
        if (campo != null && valor != null) {
            return service.findByFiltro(campo, valor);
        }
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Informe getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/medicion/{medicionId}")
    public Informe getByMedicion(@PathVariable Long medicionId) {
        return service.findByMedicion(medicionId);
    }

    @PostMapping
    public ResponseEntity<Informe> create(@Valid @RequestBody Informe informe) {
        Informe created = service.create(informe);
        return ResponseEntity.created(URI.create("/api/informes/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Informe update(@PathVariable Long id, @Valid @RequestBody Informe informe) {
        return service.update(id, informe);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
