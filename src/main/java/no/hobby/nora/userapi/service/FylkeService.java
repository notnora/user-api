package no.hobby.nora.userapi.service;

import lombok.RequiredArgsConstructor;
import no.hobby.nora.userapi.consumer.KarverketApiClient;
import no.hobby.nora.userapi.dto.response.kartverket.FylkeResponse;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FylkeService {
    private final KarverketApiClient karverketApiClient;

    public String getFylkesnavn(String fylkesnummer) {
        return Optional.ofNullable(
                karverketApiClient.getCountyName(fylkesnummer).getBody())
                .map(FylkeResponse::fylkesnavn)
                .orElse(null);
    }

}
