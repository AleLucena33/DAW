package es.uma.informatica.daw.paupevauarmondiga.convocatoria;

import es.uma.informatica.daw.paupevauarmondiga.convocatoria.DTOs.ConvocatoriaDTO;
import es.uma.informatica.daw.paupevauarmondiga.convocatoria.DTOs.ConvocatoriaResponseDTO;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ConvocatoriaService {
    private final ConvocatoriaRepository repo;

    public ConvocatoriaService(ConvocatoriaRepository repo) {
        this.repo = repo;
    }

    // MAPPERS

    private ConvocatoriaResponseDTO toDTO(ConvocatoriaEntity entity) {
        ConvocatoriaResponseDTO dto = new ConvocatoriaResponseDTO();
        dto.setIdConvocatoria(entity.getIdConvocatoria());
        dto.setNombre(entity.getNombre());
        dto.setFechaInicio(entity.getFechaInicio());
        dto.setFechaFin(entity.getFechaFin());
        return dto;
    }

    private ConvocatoriaEntity toEntity(ConvocatoriaDTO dto) {
        ConvocatoriaEntity entity = new ConvocatoriaEntity();
        entity.setNombre(dto.getNombre());
        entity.setFechaInicio(dto.getFechaInicio());
        entity.setFechaFin(dto.getFechaFin());
        return entity;
    }

    //GET /convocatorias
    public List<ConvocatoriaResponseDTO> findAll(){
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    //GET /convocatorias/actual
    public Optional<ConvocatoriaResponseDTO> findActual() {
        return repo.findAll()
                .stream()
                .max(Comparator.comparing(ConvocatoriaEntity::getFechaInicio))
                .map(this::toDTO);
    }

    //POST /convocatorias
    public ConvocatoriaResponseDTO create(ConvocatoriaDTO convocatoria){
        ConvocatoriaEntity entity = toEntity(convocatoria);
        ConvocatoriaEntity saved = repo.save(entity);
        return toDTO(saved);
    }
}
