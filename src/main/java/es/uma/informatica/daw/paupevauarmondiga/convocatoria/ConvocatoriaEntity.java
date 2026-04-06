package es.uma.informatica.daw.paupevauarmondiga.convocatoria;

import java.time.OffsetDateTime;
import java.util.Objects;

public class ConvocatoriaEntity {
    private Long idConvocatoria;
    private String nombre;
    private OffsetDateTime fechaInicio;
    private OffsetDateTime fechaFin;

    public ConvocatoriaEntity() {
    }

    public Long getIdConvocatoria() {
        return idConvocatoria;
    }

    public void setIdConvocatoria(Long idConvocatoria) {
        this.idConvocatoria = idConvocatoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public OffsetDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(OffsetDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public OffsetDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(OffsetDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ConvocatoriaEntity that)) return false;
        return Objects.equals(getIdConvocatoria(), that.getIdConvocatoria());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "ConvocatoriaEntity{" +
                "idConvocatoria=" + idConvocatoria +
                ", nombre='" + nombre + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                '}';
    }
}
