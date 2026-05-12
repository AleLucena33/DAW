package es.uma.informatica.daw.paupevauarmondiga.convocatoria.DTOs;

import java.time.OffsetDateTime;

public class ConvocatoriaResponseDTO {
    private Long idConvocatoria;
    private String nombre;
    private OffsetDateTime fechaInicio;
    private OffsetDateTime fechaFin;

    public Long getIdConvocatoria() { return idConvocatoria; }
    public void setIdConvocatoria(Long idConvocatoria) { this.idConvocatoria = idConvocatoria; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public OffsetDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(OffsetDateTime fechaInicio) { this.fechaInicio = fechaInicio; }

    public OffsetDateTime getFechaFin() { return fechaFin; }
    public void setFechaFin(OffsetDateTime fechaFin) { this.fechaFin = fechaFin; }

}
