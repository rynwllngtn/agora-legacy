package dev.rynwllngtn.agorabank.infrastructure.configurations;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "REST APIs do microsserviço AgoraBank",
                description = "Documentação detalhada de todos os endpoints do sistema Bank do ecossistema Agora"
        )
)
public class OpenAPIConfiguration {
}