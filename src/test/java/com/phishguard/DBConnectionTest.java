package com.phishguard;

import com.phishguard.utils.DBConnection;
import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DBConnectionTest {

    @Test
    public void testDatabaseConnection() throws Exception {

        try (Connection connection = DBConnection.getConnection()) {

            assertTrue(connection.isValid(2));

            System.out.println("Database connected successfully!");
        }
    }
}