package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.exception.UnauthorizedException;
import com.induztek.backend.model.Usuario;
import com.induztek.backend.repository.AsignacionRepository;
import com.induztek.backend.repository.InformeRepository;
import com.induztek.backend.repository.UsuarioRepository;
import java.util.List;
import java.util.Set;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private static final Set<String> ESTADOS = Set.of(
        Usuario.ESTADO_PENDIENTE,
        Usuario.ESTADO_APROBADO,
        Usuario.ESTADO_RECHAZADO
    );

    private final UsuarioRepository repository;
    private final AsignacionRepository asignacionRepository;
    private final InformeRepository informeRepository;

    public UsuarioService(
        UsuarioRepository repository,
        AsignacionRepository asignacionRepository,
        InformeRepository informeRepository
    ) {
        this.repository = repository;
        this.asignacionRepository = asignacionRepository;
        this.informeRepository = informeRepository;
    }

    @Transactional(readOnly = true)
    public List<Usuario> findAll(String rol) {
        if (rol == null || rol.isBlank()) {
            return repository.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
        }
        return repository.findByRolOrderByIdDesc(rol.trim().toUpperCase());
    }

    @Transactional(readOnly = true)
    public Usuario findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + id));
    }

    @Transactional
    public Usuario create(Usuario data) {
        String email = normalizarEmail(data.getEmail());
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("Ya existe un usuario con el email " + email);
        }
        data.setId(null);
        data.setEmail(email);
        if (data.getRol() == null || data.getRol().isBlank()) {
            data.setRol(Usuario.ROL_TECNICO);
        }
        if (data.getEstado() == null || data.getEstado().isBlank()) {
            data.setEstado(Usuario.ESTADO_PENDIENTE);
        }
        return repository.save(data);
    }

    @Transactional
    public Usuario update(Long id, Usuario data) {
        Usuario actual = findById(id);
        String email = normalizarEmail(data.getEmail());
        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new ConflictException("Ya existe otro usuario con el email " + email);
        }

        actual.setNombre(data.getNombre());
        actual.setEmail(email);
        actual.setTelefono(data.getTelefono());
        actual.setDireccion(data.getDireccion());
        actual.setFotoUri(data.getFotoUri());
        actual.setRol(data.getRol());
        actual.setEstado(data.getEstado());
        if (data.getPasswordHash() != null && !data.getPasswordHash().isBlank()) {
            actual.setPasswordHash(data.getPasswordHash());
        }
        return repository.save(actual);
    }

    @Transactional
    public void delete(Long id) {
        Usuario usuario = findById(id);
        // El tecnico se elimina, pero sus mediciones se conservan.
        asignacionRepository.deleteByUsuarioId(id);
        informeRepository.deleteByUsuarioId(id);
        repository.delete(usuario);
    }

    @Transactional(readOnly = true)
    public Usuario login(String email, String password) {
        return repository.findByEmailIgnoreCaseAndPasswordHash(normalizarEmail(email), password)
            .orElseThrow(() -> new UnauthorizedException("Credenciales invalidas"));
    }

    @Transactional
    public Usuario cambiarEstado(Long id, String estado) {
        Usuario usuario = findById(id);
        String nuevo = estado == null ? "" : estado.trim().toUpperCase();
        if (!ESTADOS.contains(nuevo)) {
            throw new ConflictException("Estado no valido: " + estado);
        }
        usuario.setEstado(nuevo);
        return repository.save(usuario);
    }

    private String normalizarEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }
}
