package com.successLadder.successLadder.repository.service.userService;

import com.successLadder.successLadder.repository.userRepository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<String> getUsers() {
        return  userRepository.findAll();
    }

    public List<String> searchUsers(String prefix) {
        if (prefix == null || prefix.isBlank()) {
            throw  new IllegalArgumentException("Prefix must not be blank");
        }

        return  userRepository.findAll().stream()
                .filter(name -> name.toLowerCase()
                        .startsWith(prefix.toLowerCase()))
                .toList();
    }
}
