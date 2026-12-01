package com.induztek.backend.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.induztek.backend.model.CondicionesAmbientales;
import com.induztek.backend.model.Empresa;
import com.induztek.backend.model.Maquina;
import com.induztek.backend.model.Medicion;
import com.induztek.backend.model.Sucursal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class MedicionServiceTest {

    @Autowired
    private EmpresaService empresaService;

    @Autowired
    private SucursalService sucursalService;

    @Autowired
    private MaquinaService maquinaService;

    @Autowired
    private MedicionService medicionService;

    @Test
    void guardaMedicionConCondicionesAmbientales() {
        Empresa empresa = new Empresa();
        empresa.setNombre("Empresa Medicion");
        empresa.setRut("33.333.333-3");
        empresa = empresaService.create(empresa);

        Sucursal sucursal = new Sucursal();
        sucursal.setEmpresaId(empresa.getId());
        sucursal.setNombre("Sucursal Medicion");
        sucursal.setComuna("La Florida");
        sucursal = sucursalService.create(sucursal);

        Maquina maquina = new Maquina();
        maquina.setSucursalId(sucursal.getId());
        maquina.setCategoria("Transformadores");
        maquina.setCodigo("TRA-TEST");
        maquina.setEstado("APROBADO");
        maquina = maquinaService.create(maquina);

        CondicionesAmbientales condiciones = new CondicionesAmbientales();
        condiciones.setTemperatura(22.6);
        condiciones.setHumedad(57.0);
        condiciones.setPuntoRocio(13.8);
        condiciones.setPresionSuperficial(939.9);
        condiciones.setPresionNivelMar(1012.4);
        condiciones.setViento(8.6);
        condiciones.setAltitud(648.0);
        condiciones.setFuente("Open-Meteo");

        Medicion medicion = new Medicion();
        medicion.setMaquinaId(maquina.getId());
        medicion.setValores("Resistencia: 120 MOhm");
        medicion.setFechaHora("2026-11-30T20:15:00");
        medicion.setCondiciones(condiciones);

        Medicion creada = medicionService.create(medicion);

        assertThat(creada.getId()).isNotNull();
        assertThat(creada.getCondiciones().getHumedad()).isEqualTo(57.0);
        assertThat(medicionService.findAll(maquina.getId())).hasSize(1);
    }
}
