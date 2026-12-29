package br.com.sfz.avisos.health;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Health", description = "Verificação do estado do servidor")
public class HealthController {

    @GetMapping("/health")
    @Operation(summary = "Verifica se o servidor está disponível")
    public HealthResponse health() {
        return new HealthResponse("UP");
    }
}
