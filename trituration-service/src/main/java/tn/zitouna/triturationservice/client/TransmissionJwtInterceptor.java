package tn.zitouna.triturationservice.client;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

/** Ajoute le JWT de l'utilisateur aux appels OpenFeign vers les autres services. */
@Component
public class TransmissionJwtInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        if (SecurityContextHolder.getContext().getAuthentication() instanceof JwtAuthenticationToken jeton) {
            template.header(HttpHeaders.AUTHORIZATION, "Bearer " + jeton.getToken().getTokenValue());
        }
    }
}
