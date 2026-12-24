package tn.zitouna.recolteservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    /** Les appels faits depuis Swagger passent par la Gateway. */
    @Bean
    public OpenAPI recolteOpenApi(@Value("${zitouna.gateway-url}") String gatewayUrl) {
        return new OpenAPI()
                .info(new Info().title("Service Récolte").version("1.0"))
                .addServersItem(new Server().url(gatewayUrl + "/recolte-service"));
    }
}
