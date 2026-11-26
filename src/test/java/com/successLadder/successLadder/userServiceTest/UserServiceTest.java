package com.successLadder.successLadder.userServiceTest;

import com.successLadder.successLadder.repository.service.userService.UserService;
import com.successLadder.successLadder.repository.userRepository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void  searchUsers_returnsOnlyNamesStartingWithPrefix() {

        // Arrange
        when(userRepository.findAll()).thenReturn(List.of("Peter", "James", "John"));

        // Act
        List<String> result = userService.searchUsers("j");

        // Assert
        assertEquals(List.of("James", "John"), result);
    }

    @Test
    void  searchUsers_blankPrefix_throwsAndNeverTouchesRepository() {
        assertThrows(IllegalArgumentException.class,
                () -> userService.searchUsers(" "));
        verifyNoInteractions(userRepository);
    }

    @ParameterizedTest
    @NullAndEmptySource                          // runs with null and ""
    @ValueSource(strings = {" ", "   ", "\t"})   // plus these
    void searchUsers_blankOrNullPrefix_throws(String prefix) {
        assertThrows(IllegalArgumentException.class,
                () -> userService.searchUsers(prefix));
        verifyNoInteractions(userRepository);
    }

    @ParameterizedTest
    @CsvSource({
            "j,  2",
            "J,  2",
            "pa, 1",
            "z,  0"
    })
    void searchUsers_returnsExpectedNumberOfMatches(String prefix, int expectedCount) {
        when(userRepository.findAll()).thenReturn(List.of("Peter", "James", "John", "Paul"));

        List<String> result = userService.searchUsers(prefix);

        assertEquals(expectedCount, result.size());
    }

    @Test
    void getUsers_whenRepositoryFails_propagatesException() {
        when(userRepository.findAll()).thenThrow(new IllegalStateException("db down"));

        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> userService.getUsers());

        assertEquals("db down", ex.getMessage());
    }
}
