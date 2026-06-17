package com.example.project.service;

import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setup() {
        when(userRepository.findAll()).thenReturn(List.of(new User()));
        when(userRepository.findUserByEmail(any())).thenReturn(Optional.of(new User()));
        when(userRepository.save(any())).thenReturn(new User());
    }

    @Test
    void getUsers_ReturnsAllUsers() {
        List<User> users = userService.getUsers();
        assertThat(users).isNotNull();
        assertThat(users).isNotEmpty();
    }

    @Test
    void getUsers_ReturnsEmptyList_WhenNoUsers() {
        when(userRepository.findAll()).thenReturn(List.of());
        List<User> users = userService.getUsers();
        assertThat(users).isNotNull();
        assertThat(users).isEmpty();
    }

    @Test
    void getUser_ThrowsException_WhenEmailNotFound() {
        assertThatThrownBy(() -> userService.getUser("email", "password"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("email: email is not present");
    }

    @Test
    void getUser_ThrowsException_WhenPasswordIncorrect() {
        when(userRepository.findUserByEmail("email")).thenReturn(Optional.of(new User()));
        assertThatThrownBy(() -> userService.getUser("email", "wrongPassword"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("password is not correct for email: email");
    }

    @Test
    void getUser_ReturnsUser_WhenEmailFound() {
        User user = userService.getUser("email", "password");
        assertThat(user).isNotNull();
    }

    @Test
    void getUserByEmail_ThrowsException_WhenEmailNotFound() {
        assertThatThrownBy(() -> userService.getUserByEmail("email"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: email doesn't exist");
    }

    @Test
    void getUserByEmail_ReturnsUser_WhenEmailFound() {
        User user = userService.getUserByEmail("email");
        assertThat(user).isNotNull();
    }

    @Test
    void addNewUser_ThrowsException_WhenEmailAlreadyTaken() {
        when(userRepository.findUserByEmail("email")).thenReturn(Optional.of(new User()));
        assertThatThrownBy(() -> userService.addNewUser(new User()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("email already taken");
    }

    @Test
    void addNewUser_SavesUser_WhenEmailNotTaken() {
        userService.addNewUser(new User());
        verify(userRepository, times(1)).save(any());
    }

    @Test
    void updateUser_ThrowsException_WhenEmailNotFound() {
        assertThatThrownBy(() -> userService.updateUser("email", new User()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: email doesn't exist");
    }

    @Test
    void updateUser_UpdatesUser_WhenEmailFound() {
        User existing = new User();
        when(userRepository.findUserByEmail("email")).thenReturn(Optional.of(existing));
        userService.updateUser("email", new User());
        verify(userRepository, times(1)).save(existing);
    }

    @Test
    void deleteUserByEmail_ThrowsException_WhenEmailNotFound() {
        assertThatThrownBy(() -> userService.deleteUserByEmail("email"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: email doesn't exist");
    }

    @Test
    void deleteUserByEmail_RemovesUser_WhenEmailFound() {
        User existing = new User();
        when(userRepository.findUserByEmail("email")).thenReturn(Optional.of(existing));
        userService.deleteUserByEmail("email");
        verify(userRepository, times(1)).deleteById(existing.getId());
    }
}