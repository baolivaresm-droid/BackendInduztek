package com.induztek.backend.model;

import java.io.Serializable;
import java.util.Objects;

public class AsignacionId implements Serializable {

    private Long usuarioId;
    private Long sucursalId;

    public AsignacionId() {
    }

    public AsignacionId(Long usuarioId, Long sucursalId) {
        this.usuarioId = usuarioId;
        this.sucursalId = sucursalId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getSucursalId() {
        return sucursalId;
    }

    public void setSucursalId(Long sucursalId) {
        this.sucursalId = sucursalId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AsignacionId that)) return false;
        return Objects.equals(usuarioId, that.usuarioId)
            && Objects.equals(sucursalId, that.sucursalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usuarioId, sucursalId);
    }
}
