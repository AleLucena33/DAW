package es.uma.informatica.daw.paupevauarmondiga.prueba;

import es.uma.informatica.daw.paupevauarmondiga.materia.MateriaEntity;
import es.uma.informatica.daw.paupevauarmondiga.slot.SlotEntity;
import jakarta.persistence.*;


import java.util.Objects;

@Entity
@Table(name = "prueba")

public class PruebaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "slot_id", referencedColumnName = "id", nullable = false)
    private SlotEntity slot;

    @ManyToOne(optional = false)
    @JoinColumn(name = "materia_id", referencedColumnName = "id", nullable = false)
    private MateriaEntity materia;

    @Column(name = "eliminada", nullable = false)
    private Boolean eliminada;

    public PruebaEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SlotEntity getSlot() {
        return slot;
    }

    public void setSlot(SlotEntity slot) {
        this.slot = slot;
    }

    public MateriaEntity getMateria() {
        return materia;
    }

    public void setMateria(MateriaEntity materia) {
        this.materia = materia;
    }

    public Boolean getEliminada() {
        return eliminada;
    }

    public void setEliminada(Boolean eliminada) {
        this.eliminada = eliminada;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PruebaEntity that)) return false;
        return (getId() != null) && Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "PruebaEntity{" +
                "id=" + id +
                ", slotId=" + (slot == null ? "null" : slot.getId()) +
                ", materiaId=" + (materia == null ? "null" : materia.getId()) +
                ", eliminada=" + eliminada +
                '}';
    }
}
