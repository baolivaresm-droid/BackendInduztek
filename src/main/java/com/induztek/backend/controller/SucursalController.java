package com.induztek.backend.controller;

import com.induztek.backend.model.Sucursal;
import com.induztek.backend.service.SucursalService;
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
@RequestMapping("/api/sucursales")
public class SucursalController {

    private final SucursalService service;

    public SucursalController(SucursalService service) {
        this.service = service;
    }

    @GetMapping
    public List<Sucursal> getAll(@RequestParam(required = false) Long empresaId) {
        return service.findAll(empresaId);
    }

    @GetMapping("/{id}")
    public Sucursal getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Sucursal> create(@Valid @RequestBody Sucursal sucursal) {
        Sucursal created = service.create(sucursal);
        return ResponseEntity.created(URI.create("/api/sucursales/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Sucursal update(@PathVariable Long id, @Valid @RequestBody Sucursal sucursal) {
        return service.update(id, sucursal);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
