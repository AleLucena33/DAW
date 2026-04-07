package es.uma.informatica.daw.paupevauarmondiga.slot;

import es.uma.informatica.daw.paupevauarmondiga.convocatoria.ConvocatoriaEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.OffsetDateTime;
import java.util.Objects;

@Entity
public class SlotEntity {
    @Id
    private Long id;
    private OffsetDateTime inicio;
    private OffsetDateTime fin;
    private Boolean eliminado;

    @ManyToOne
    @JoinColumn(name = "convocatoria_id")
    private ConvocatoriaEntity convocatoria;

    public SlotEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OffsetDateTime getInicio() {
        return inicio;
    }

    public void setInicio(OffsetDateTime inicio) {
        this.inicio = inicio;
    }

    public OffsetDateTime getFin() {
        return fin;
    }

    public void setFin(OffsetDateTime fin) {
        this.fin = fin;
    }

    public Boolean getEliminado() {
        return eliminado;
    }

    public void setEliminado(Boolean eliminado) {
        this.eliminado = eliminado;
    }

    public ConvocatoriaEntity getConvocatoria() {
        return convocatoria;
    }

    public void setConvocatoria(ConvocatoriaEntity convocatoria) {
        this.convocatoria = convocatoria;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SlotEntity that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "SlotEntity{" +
                "id=" + id +
                ", inicio=" + inicio +
                ", fin=" + fin +
                ", eliminado=" + eliminado +
                '}';
    }
}
