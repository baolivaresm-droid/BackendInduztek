package com.induztek.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.model.Empresa;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EmpresaServiceTest {

    @Autowired
    private EmpresaService service;

    @Test
    void creaActualizaYeliminaEmpresa() {
        Empresa empresa = new Empresa();
        empresa.setNombre("Cliente Test");
        empresa.setRut("11.111.111-1");

        Empresa creada = service.create(empresa);
        assertThat(creada.getId()).isNotNull();

        creada.setNombre("Cliente Actualizado");
        Empresa actualizada = service.update(creada.getId(), creada);
        assertThat(actualizada.getNombre()).isEqualTo("Cliente Actualizado");

        service.delete(creada.getId());
        assertThat(service.findAll()).noneMatch(e -> e.getId().equals(creada.getId()));
    }

    @Test
    void rechazaRutDuplicado() {
        Empresa primera = new Empresa();
        primera.setNombre("Cliente A");
        primera.setRut("22.222.222-2");
        service.create(primera);

        Empresa segunda = new Empresa();
        segunda.setNombre("Cliente B");
        segunda.setRut("22.222.222-2");

        assertThatThrownBy(() -> service.create(segunda))
            .isInstanceOf(ConflictException.class)
            .hasMessageContaining("RUT");
    }
}
