package com.induztek.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.induztek.backend.exception.UnauthorizedException;
import com.induztek.backend.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class UsuarioServiceTest {

    @Autowired
    private UsuarioService service;

    @Test
    void creaUsuarioYPermiteLogin() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Tecnico Test");
        usuario.setEmail("TECNICO.TEST@INDUZTEK.CL");
        usuario.setPasswordHash("clave123");
        usuario.setRol(Usuario.ROL_TECNICO);
        usuario.setEstado(Usuario.ESTADO_APROBADO);

        Usuario creado = service.create(usuario);

        assertThat(creado.getId()).isNotNull();
        assertThat(creado.getEmail()).isEqualTo("tecnico.test@induztek.cl");

        Usuario logueado = service.login("TECNICO.TEST@INDUZTEK.CL", "clave123");
        assertThat(logueado.getId()).isEqualTo(creado.getId());

        assertThatThrownBy(() -> service.login("tecnico.test@induztek.cl", "incorrecta"))
            .isInstanceOf(UnauthorizedException.class);
    }

    @Test
    void actualizaEstadoYEliminaUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Tecnico Estado");
        usuario.setEmail("estado@induztek.cl");
        usuario.setPasswordHash("clave123");
        usuario.setRol(Usuario.ROL_TECNICO);
        usuario.setEstado(Usuario.ESTADO_PENDIENTE);

        Usuario creado = service.create(usuario);
        Usuario aprobado = service.cambiarEstado(creado.getId(), "aprobado");

        assertThat(aprobado.getEstado()).isEqualTo(Usuario.ESTADO_APROBADO);

        service.delete(creado.getId());

        assertThatThrownBy(() -> service.findById(creado.getId()))
            .hasMessageContaining("Usuario no encontrado");
    }
}
