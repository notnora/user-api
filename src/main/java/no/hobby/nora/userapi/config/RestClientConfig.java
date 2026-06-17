package no.hobby.nora.userapi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${integrations.kartverket.host}")
    private String kartverketHost;

    @Bean
    RestClient kartverketRestClient() {
        return RestClient.builder()
                .baseUrl(kartverketHost)
                .build();
    }
}
