
package pe.edu.vallegrande.quality;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot.
 * Refactorizada para usar logging apropiado.
 */
@SpringBootApplication
@Slf4j
public class VgQualityChallengeApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(VgQualityChallengeApplication.class, args);
        log.info("Aplicación VG Quality Challenge iniciada correctamente");
    }
}
