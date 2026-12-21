package com.phishguard;

import com.phishguard.dao.impl.UserDaoImpl;
import com.phishguard.models.User;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class UserDaoTest {

    @Test
    public void testUserCRUD() throws Exception {

        UserDaoImpl userDao = new UserDaoImpl();

        String uniqueId = UUID.randomUUID().toString().substring(0, 8);

        User user = new User(
                "test_" + uniqueId,
                "test_" + uniqueId + "@example.com",
                "test-hash",
                "USER"
        );

        try {
            // CREATE
            assertTrue(userDao.save(user));
            assertTrue(user.getId() > 0);

            // READ BY ID
            Optional<User> foundUser = userDao.findById(user.getId());
            assertTrue(foundUser.isPresent());
            assertEquals(user.getUsername(), foundUser.get().getUsername());

            // READ BY EMAIL
            assertTrue(userDao.findByEmail(user.getEmail()).isPresent());

            // READ BY USERNAME
            assertTrue(userDao.findByUsername(user.getUsername()).isPresent());

            // UPDATE
            user.setUsername("updated_" + uniqueId);
            assertTrue(userDao.update(user));

            assertEquals(
                    user.getUsername(),
                    userDao.findById(user.getId()).get().getUsername()
            );

            // DELETE
            assertTrue(userDao.delete(user.getId()));
            assertFalse(userDao.findById(user.getId()).isPresent());

        } finally {
            // Cleanup in case a test fails
            if (user.getId() > 0) {
                userDao.delete(user.getId());
            }
        }
    }
}