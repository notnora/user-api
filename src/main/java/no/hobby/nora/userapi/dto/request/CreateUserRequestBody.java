package no.hobby.nora.userapi.dto.request;

import jakarta.validation.constraints.Email;
import no.hobby.nora.userapi.dto.enums.UserType;

public record CreateUserRequestBody(
        @Email
        String email,
        UserType type
){
}
