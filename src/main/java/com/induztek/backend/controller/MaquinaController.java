package com.induztek.backend.controller;

import com.induztek.backend.model.Maquina;
import com.induztek.backend.service.MaquinaService;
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
@RequestMapping("/api/maquinas")
public class MaquinaController {

    private final MaquinaService service;

    public MaquinaController(MaquinaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Maquina> getAll(
        @RequestParam(required = false) Long sucursalId,
        @RequestParam(required = false) String estado
    ) {
        return service.findAll(sucursalId, estado);
    }

    @GetMapping("/{id}")
    public Maquina getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Maquina> create(@Valid @RequestBody Maquina maquina) {
        Maquina created = service.create(maquina);
        return ResponseEntity.created(URI.create("/api/maquinas/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Maquina update(@PathVariable Long id, @Valid @RequestBody Maquina maquina) {
        return service.update(id, maquina);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
