package no.hobby.nora.userapi.dto.response.kartverket;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FylkeResponse(
        String fylkesnavn
){
}
