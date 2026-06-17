package com.example.project.model;

import com.example.project.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.Period;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private User user;

    @InjectMocks
    private User underTest;

    @BeforeEach
    void setup() {
        underTest = new User();
    }

    @Test
    void testGetAge_NullDOB_ReturnsNull() {
        underTest.setDob(null);
        assertEquals(null, underTest.getAge());
    }

    @Test
    void testGetAge_RecentDOB_ReturnsCorrectAge() {
        LocalDate dob = LocalDate.now().minusYears(20);
        underTest.setDob(dob);
        assertEquals(20, underTest.getAge());
    }

    @Test
    void testGetAge_FutureDOB_ThrowsException() {
        LocalDate dob = LocalDate.now().plusYears(20);
        underTest.setDob(dob);
        assertThrows(UnsupportedOperationException.class, underTest::getAge);
    }

    @Test
    void testGetAge_NullUser_ReturnsNull() {
        User nullUser = null;
        assertEquals(null, nullUser.getAge());
    }

    @Test
    void testGetAge_EmptyUser_ReturnsNull() {
        User emptyUser = new User();
        assertEquals(null, emptyUser.getAge());
    }

    @Test
    void testGetAge_UserWithDob_ReturnsCorrectAge() {
        LocalDate dob = LocalDate.now().minusYears(20);
        User userWithDob = new User();
        userWithDob.setDob(dob);
        assertEquals(20, userWithDob.getAge());
    }
}