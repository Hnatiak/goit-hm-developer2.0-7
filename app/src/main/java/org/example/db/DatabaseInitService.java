package org.example.db;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DatabaseInitService {

    private static String loadSql(String resource) {
        try (InputStream is = DatabaseInitService.class
                .getClassLoader()
                .getResourceAsStream(resource)) {

            if (is == null) {
                throw new RuntimeException("SQL file not found: " + resource);
            }
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);

        } catch (Exception e) {
            System.err.println("Error loading SQL file: " + resource);
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        System.out.println("DB cleared");

        try (Connection conn = Database.getInstance().getConnection()) {

            try (PreparedStatement ps1 =
                         conn.prepareStatement("DROP TABLE IF EXISTS project_worker");
                 PreparedStatement ps2 =
                         conn.prepareStatement("DROP TABLE IF EXISTS project");
                 PreparedStatement ps3 =
                         conn.prepareStatement("DROP TABLE IF EXISTS client");
                 PreparedStatement ps4 =
                         conn.prepareStatement("DROP TABLE IF EXISTS worker")) {

                ps1.execute();
                ps2.execute();
                ps3.execute();
                ps4.execute();
            }

            String sql = loadSql("sql/init_db.sql");
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.execute();
            }

            System.out.println("DB initialized");

        } catch (Exception e) {
            System.err.println("Database initialization failed");
            e.printStackTrace();
        }
    }
}
