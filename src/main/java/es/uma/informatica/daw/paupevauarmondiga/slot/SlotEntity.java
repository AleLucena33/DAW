package es.uma.informatica.daw.paupevauarmondiga.slot;

import es.uma.informatica.daw.paupevauarmondiga.convocatoria.ConvocatoriaEntity;
import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.Objects;

@Entity
@Table(name = "slot")
public class SlotEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "inicio", nullable = false)
    private OffsetDateTime inicio;

    @Column(name = "fin", nullable = false)
    private OffsetDateTime fin;

    @Column(name = "eliminado", nullable = false)
    private Boolean eliminado;

    @ManyToOne(optional = false)
    @JoinColumn(name = "convocatoria_id", referencedColumnName = "id", nullable = false)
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
        return (getId() != null) && Objects.equals(getId(), that.getId());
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
                ", convocatoriaId=" + (convocatoria == null ? "null" : convocatoria.getIdConvocatoria()) +
                '}';
    }
}
