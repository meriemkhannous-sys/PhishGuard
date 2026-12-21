
package com.phishguard.dao;

import com.phishguard.models.User;

import java.sql.SQLException;
import java.util.Optional;

public interface UserDao extends IDao<User> {

    Optional<User> findByEmail(String email) throws SQLException;

    Optional<User> findByUsername(String username) throws SQLException;

}
