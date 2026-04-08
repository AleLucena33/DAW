package es.uma.informatica.daw.paupevauarmondiga.convocatoria;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ConvocatoriaRepository extends JpaRepository<ConvocatoriaEntity, Long> {
    // para /convocatorias/actual
    //Optional<ConvocatoriaEntity> encontrarActual();
}

