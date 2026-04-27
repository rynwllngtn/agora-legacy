package dev.rynwllngtn.agoramarket.infrastructure.configurations;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "REST APIs do microsserviço AgoraMarket",
                description = "Documentação detalhada de todos os endpoints do sistema Market do ecossistema Agora"
        )
)
public class OpenAPIConfiguration {
}