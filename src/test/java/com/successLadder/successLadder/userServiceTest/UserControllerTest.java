package com.successLadder.successLadder.userServiceTest;

import com.successLadder.successLadder.repository.controller.userController.UserController;
import com.successLadder.successLadder.repository.service.userService.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void getUsers_returns200AndJsonArray() throws  Exception {
        when(userService.getUsers()).thenReturn(List.of("Peter", "James"));

        mockMvc.perform(get("/api/v1/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0]").value("Peter"));
    }

    @Test
    void search_withoutPrefixParam_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/users/search"))
                .andExpect(status().isBadRequest());
    }
}
