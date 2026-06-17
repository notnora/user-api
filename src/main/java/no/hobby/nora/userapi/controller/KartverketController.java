package no.hobby.nora.userapi.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import no.hobby.nora.userapi.service.FylkeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class KartverketController {
    private final FylkeService fylkeService;

    @GetMapping("/fylke/{fylkesnummer}")
    public String getFylkesnavn(@PathVariable String fylkesnummer) {
        return fylkeService.getFylkesnavn(fylkesnummer);
    }
}
