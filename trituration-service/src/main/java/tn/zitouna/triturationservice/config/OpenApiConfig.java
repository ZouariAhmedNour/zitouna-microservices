package tn.zitouna.triturationservice.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.OAuthFlow;
import io.swagger.v3.oas.models.security.OAuthFlows;
import io.swagger.v3.oas.models.security.Scopes;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    private static final String KEYCLOAK = "keycloak";

    /** Les appels faits depuis Swagger passent par la Gateway. */
    @Bean
    public OpenAPI triturationOpenApi(
            @Value("${zitouna.gateway-url}") String gatewayUrl,
            @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}") String issuerUri) {
        return new OpenAPI()
                .info(new Info().title("Service Trituration").version("1.0"))
                .addServersItem(new Server().url(gatewayUrl + "/trituration-service"))
                .components(new Components().addSecuritySchemes(KEYCLOAK, connexionKeycloak(issuerUri)))
                .addSecurityItem(new SecurityRequirement().addList(KEYCLOAK));
    }

    /** Décrit à Swagger comment obtenir un JWT auprès de Keycloak. */
    private SecurityScheme connexionKeycloak(String issuerUri) {
        OAuthFlow flux = new OAuthFlow()
                .authorizationUrl(issuerUri + "/protocol/openid-connect/auth")
                .tokenUrl(issuerUri + "/protocol/openid-connect/token")
                .scopes(new Scopes().addString("openid", "Se connecter"));
        return new SecurityScheme()
                .type(SecurityScheme.Type.OAUTH2)
                .flows(new OAuthFlows().authorizationCode(flux));
    }
}
