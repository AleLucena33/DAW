package es.uma.informatica.daw.paupevauarmondiga.materia;

import java.util.Objects;

public class MateriaEntity {
    private Long id;
    private String nombre;
    private Boolean eliminada;

    public MateriaEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
        if (!(o instanceof MateriaEntity that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "MateriaEntity{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", eliminada=" + eliminada +
                '}';
    }
}
