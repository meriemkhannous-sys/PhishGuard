package com.phishguard.services.impl;

import com.phishguard.dao.UserDao;
import com.phishguard.dao.impl.UserDaoImpl;
import com.phishguard.models.User;
import com.phishguard.services.UserService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl() {
        this.userDao = new UserDaoImpl();
    }

    @Override
    public boolean register(User user) throws SQLException {

        if (userDao.findByEmail(user.getEmail()).isPresent()
                || userDao.findByUsername(user.getUsername()).isPresent()) {
            return false;
        }

        user.setPassword(hashPassword(user.getPassword()));

        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }

        return userDao.save(user);
    }

    @Override
    public Optional<User> login(String email, String password) throws SQLException {

        Optional<User> user = userDao.findByEmail(email);

        if (user.isPresent() && verifyPassword(password, user.get().getPassword())) {
            return user;
        }

        return Optional.empty();
    }

    @Override
    public List<User> getAllUsers() throws SQLException {
        return userDao.findAll();
    }

    @Override
    public boolean deleteUser(int id) throws SQLException {
        return userDao.delete(id);
    }

    private String hashPassword(String password) {

        try {
            int iterations = 65536;
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(), salt, iterations, 256
            );

            byte[] hash = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec)
                    .getEncoded();

            spec.clearPassword();

            return iterations + ":" +
                    Base64.getEncoder().encodeToString(salt) + ":" +
                    Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new RuntimeException("Password hashing failed", e);
        }
    }

    private boolean verifyPassword(String password, String storedPassword) {

        try {
            String[] parts = storedPassword.split(":");

            int iterations = Integer.parseInt(parts[0]);
            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] expectedHash = Base64.getDecoder().decode(parts[2]);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(), salt, iterations, 256
            );

            byte[] actualHash = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec)
                    .getEncoded();

            spec.clearPassword();

            return MessageDigest.isEqual(expectedHash, actualHash);

        } catch (Exception e) {
            return false;
        }
    }
}