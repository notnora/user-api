package no.hobby.nora.userapi.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import no.hobby.nora.userapi.dto.response.kartverket.FylkeResponse;
import no.hobby.nora.userapi.exception.CountyNotFoundException;
import no.hobby.nora.userapi.exception.InvalidCountyNumberException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class KarverketApiClient {

    private final RestClient kartverketRestClient;

    public ResponseEntity<FylkeResponse> getCountyName(String countyNumber) {
        return kartverketRestClient.get()
                .uri("/fylker/{countyNumber}", countyNumber)
                .retrieve()
                .onStatus(
                        status -> status.value() == 404,
                        (request, response) -> {
                            log.error("Fant ikke fylke med nummer: {}", countyNumber);
                            throw new CountyNotFoundException(countyNumber);
                        }
                )
                .onStatus(
                        status -> status.value() == 400,
                        (request, response) -> {
                            throw new InvalidCountyNumberException("Invalid county number: " + countyNumber);
                        }
                )
                .toEntity(FylkeResponse.class);
    }
}
