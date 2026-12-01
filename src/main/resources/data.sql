-- Usuarios demo (mismos correos y claves que la app)
INSERT IGNORE INTO usuarios
    (id, nombre, email, telefono, password_hash, direccion, foto_uri, rol, estado)
VALUES
    (1, 'Administrador Induztek', 'admin@induztek.cl', '+56900000000',
     'Induztek2026!', 'Casa matriz - Plaza Norte', '', 'ADMIN', 'APROBADO'),
    (2, 'Técnico Demo', 'tecnico@induztek.cl', '+56911111111',
     'Induztek123!', 'Base Plaza Norte', '', 'TECNICO', 'APROBADO');

INSERT IGNORE INTO empresas (id, nombre, rut) VALUES
    (1, 'Jumbo', '76.123.456-7'),
    (2, 'Líder', '77.765.432-1');

INSERT IGNORE INTO sucursales
    (id, empresa_id, nombre, direccion, comuna, telefono)
VALUES
    (1, 1, 'Jumbo La Florida', 'Av. José Pedro Alt 800', 'La Florida', '+56920000001'),
    (2, 1, 'Jumbo Las Condes', 'Av. Apoquindo 4500', 'Las Condes', '+56920000002'),
    (3, 2, 'Líder Quilpué', 'Av. Los Presidentes 1201', 'Quilpué', '+56920000003');

INSERT IGNORE INTO maquinas
    (id, sucursal_id, categoria, codigo, descripcion, estado, creado_por)
VALUES
    (1, 1, 'Transformadores', 'TRA-001', 'Transformador de distribución 500 kVA', 'APROBADO', 2),
    (2, 1, 'Relés', 'REL-001', 'Relé de protección marca ABB', 'APROBADO', 2),
    (3, 2, 'Celdas', 'CEL-001', 'Celda de media tensión', 'APROBADO', 2),
    (4, 3, 'Baterías', 'BAT-001', 'Batería de respaldo 48V', 'APROBADO', 2);

INSERT IGNORE INTO asignaciones (usuario_id, sucursal_id) VALUES
    (2, 1), (2, 2), (2, 3);
