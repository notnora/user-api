package no.hobby.nora.userapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import no.hobby.nora.userapi.dto.domain.User;
import no.hobby.nora.userapi.dto.enums.UserType;
import no.hobby.nora.userapi.exception.user.UserNotFoundException;
import no.hobby.nora.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;

    public User createUser(String email, UserType type) {
        val userEntity = User.builder()
                .email(email)
                .type(type)
                .build();
        userRepository.save(userEntity);
        return userEntity;
    }

    public User getUserById(Integer id) {
        val user = userRepository.findById(Long.valueOf(id))
                .orElse(null);
        if(user == null) {
            throw new UserNotFoundException("User not found with id: " + id);
        }
        return user;
    }

    public List<User> getUsers(UserType type) {
        if (type == null) {
            return userRepository.findAll();
        }
        return userRepository.findAll().stream()
                .filter(user -> Objects.equals(user.getType(), type))
                .toList();
    }
}
