package com.phishguard;

import com.phishguard.models.User;
import com.phishguard.services.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceImplTest {

    @Test
    public void testRegisterAndLogin() throws Exception {

        UserServiceImpl userService = new UserServiceImpl();

        String uniqueId = UUID.randomUUID().toString().substring(0, 8);

        User user = new User(
                "service_" + uniqueId,
                "service_" + uniqueId + "@example.com",
                "TestPassword123",
                "USER"
        );

        try {
            // REGISTER
            assertTrue(userService.register(user));

            // LOGIN WITH CORRECT PASSWORD
            assertTrue(userService.login(
                    user.getEmail(), "TestPassword123"
            ).isPresent());

            // LOGIN WITH WRONG PASSWORD
            assertTrue(userService.login(
                    user.getEmail(), "WrongPassword"
            ).isEmpty());

        } finally {
            // CLEANUP
            if (user.getId() > 0) {
                userService.deleteUser(user.getId());
            }
        }
    }
}