package com.induztek.backend.controller;

import com.induztek.backend.model.Asignacion;
import com.induztek.backend.service.AsignacionService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/asignaciones")
public class AsignacionController {

    private final AsignacionService service;

    public AsignacionController(AsignacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Asignacion> getAll(
        @RequestParam(required = false) Long usuarioId,
        @RequestParam(required = false) Long sucursalId
    ) {
        return service.findAll(usuarioId, sucursalId);
    }

    @PostMapping
    public ResponseEntity<Asignacion> create(@Valid @RequestBody Asignacion asignacion) {
        Asignacion created = service.create(asignacion);
        return ResponseEntity.created(
            URI.create("/api/asignaciones/" + created.getUsuarioId() + "/" + created.getSucursalId())
        ).body(created);
    }

    @DeleteMapping("/{usuarioId}/{sucursalId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long usuarioId, @PathVariable Long sucursalId) {
        service.delete(usuarioId, sucursalId);
    }
}
