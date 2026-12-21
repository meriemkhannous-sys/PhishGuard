package com.phishguard.services;

import com.phishguard.models.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UserService {

    boolean register(User user) throws SQLException;

    Optional<User> login(String email, String password) throws SQLException;

    List<User> getAllUsers() throws SQLException;

    boolean deleteUser(int id) throws SQLException;
}