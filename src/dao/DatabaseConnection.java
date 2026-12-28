package com.groupe14.depenses.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConnection {
    private DatabaseConnection() {}

    public static Connection get() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = DatabaseConnection.class
                .getResourceAsStream("/com/groupe14/depenses/util/config.properties")) {
            if (in == null) throw new SQLException("config.properties introuvable");
            p.load(in);
        } catch (IOException e) {
            throw new SQLException("Lecture de config.properties impossible", e);
        }
        String password = System.getenv().getOrDefault("DB_PASSWORD", "");
        return DriverManager.getConnection(p.getProperty("db.url"), p.getProperty("db.user"), password);
    }
}
