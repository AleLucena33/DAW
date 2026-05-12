package es.uma.informatica.daw.paupevauarmondiga.convocatoria;

import es.uma.informatica.daw.paupevauarmondiga.convocatoria.DTOs.ConvocatoriaDTO;
import es.uma.informatica.daw.paupevauarmondiga.convocatoria.DTOs.ConvocatoriaResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/convocatorias")
public class ConvocatoriaController {
    private final ConvocatoriaService service;

    public ConvocatoriaController(ConvocatoriaService service){
        this.service = service;
    }

    //GET /convocatorias
    @GetMapping
    public ResponseEntity<List<ConvocatoriaResponseDTO>> getAll(){
        return ResponseEntity.ok(service.findAll());
    }

    //GET /covocatorias/actual
    @GetMapping("/actual")
    public ResponseEntity<ConvocatoriaResponseDTO> getActual(){
        //al valor de service.findActual() le aplica (mapea) el valor de pasarle la funcion ok de ResponseEntity. Y en caso de no haberse encontrado pues lo que retorna será notFound()
        return service.findActual()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //POST /convocatorias
    @PostMapping
    public ResponseEntity<ConvocatoriaResponseDTO> create(
            @Valid @RequestBody ConvocatoriaDTO convocatoria){
        ConvocatoriaResponseDTO created = service.create(convocatoria);
        return ResponseEntity
                .created(URI.create("/convocatorias/" + created.getIdConvocatoria()))
                .body(created);
    }

}
