package com.successLadder.successLadder.repository.controller.userController;

import com.successLadder.successLadder.repository.service.userService.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("users")
    public List<String> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("users/search")
    public List<String> search(@RequestParam String prefix) {
        return userService.searchUsers(prefix);
    }

}
