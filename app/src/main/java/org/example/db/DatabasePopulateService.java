package org.example.db;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DatabasePopulateService {

    private static String loadSql(String resource) {
        try (InputStream is = DatabasePopulateService.class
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
        try {
            String sql = loadSql("sql/populate_db.sql");

            try (Connection conn = Database.getInstance().getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.execute();
            }

            System.out.println("DB populated");

        } catch (Exception e) {
            System.err.println("Database population failed");
            e.printStackTrace();
        }
    }
}
