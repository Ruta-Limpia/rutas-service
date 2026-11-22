package cl.duoc.rutalimpia.rutas_service.client;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class FlotaClient {

    private final RestClient restClient;
    private final String internalKey;

    public FlotaClient(
            RestClient.Builder restClientBuilder,
            @Value("${app.flota.url}") String flotaUrl,
            @Value("${app.internal.key}") String internalKey
    ) {
        this.restClient = restClientBuilder
                .baseUrl(flotaUrl)
                .build();

        this.internalKey = internalKey;
    }

    public List<CamionFlotaResponse> listarDisponibles(
            String tipoResiduo
    ) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/internal/camiones/disponibles")
                        .queryParam("tipoResiduo", tipoResiduo)
                        .build())
                .header("X-Internal-Key", internalKey)
                .retrieve()
                .body(new ParameterizedTypeReference<
                        List<CamionFlotaResponse>>() {});
    }

    public record CamionFlotaResponse(
            Long id,
            String patente,
            String modelo,
            Integer capacidadParadas,
            List<String> tiposResiduo,
            Long conductorId,
            String estado
    ) {}
}
