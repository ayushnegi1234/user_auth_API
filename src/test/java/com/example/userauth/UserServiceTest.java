package com.example.userauth;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.userauth.dto.RegisterRequest;
import com.example.userauth.dto.UserResponse;
import com.example.userauth.exception.DuplicateUserException;
import com.example.userauth.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:user_auth_test;MODE=MySQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"
})
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void registersUser() {
        RegisterRequest request = new RegisterRequest("ayush", "ayush@example.com", "secret123");

        UserResponse response = userService.register(request);

        assertThat(response.id()).isNotNull();
        assertThat(response.username()).isEqualTo("ayush");
        assertThat(response.email()).isEqualTo("ayush@example.com");
    }

    @Test
    void rejectsDuplicateUsername() {
        userService.register(new RegisterRequest("sam", "sam1@example.com", "secret123"));

        assertThatThrownBy(() -> userService.register(new RegisterRequest("sam", "sam2@example.com", "secret123")))
                .isInstanceOf(DuplicateUserException.class)
                .hasMessage("Username is already taken");
    }
}
