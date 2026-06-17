package no.hobby.nora.userapi.controller;

import lombok.RequiredArgsConstructor;
import no.hobby.nora.userapi.dto.domain.User;
import no.hobby.nora.userapi.dto.enums.UserType;
import no.hobby.nora.userapi.dto.request.CreateUserRequestBody;
import no.hobby.nora.userapi.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/user")
    public User createUser(@RequestBody CreateUserRequestBody requestBody) {
            return userService.createUser(requestBody.email(), requestBody.type());
    }

    @GetMapping("/user/{id}")
    public User getUserById(@PathVariable Integer id) {
       return userService.getUserById(id);
    }

    @GetMapping("/user/")
    public List<User> getUsers(@RequestParam(required = false) UserType type) {
        return userService.getUsers(type);
    }
}
