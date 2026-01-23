package org.example.db;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.example.model.LongestProject;
import org.example.model.MaxProjectCountClient;
import org.example.model.MaxSalaryWorker;
import org.example.model.ProjectPrice;
import org.example.model.YoungestEldestWorker;

public class DatabaseQueryService {

    private static String loadSql(String resource) {
        try (InputStream is = DatabaseQueryService.class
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

    public List<LongestProject> findLongestProject() {
        List<LongestProject> list = new ArrayList<>();
        String sql = loadSql("sql/find_longest_project.sql");

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new LongestProject(
                        rs.getString("name"),
                        rs.getInt("month_count")
                ));
            }

        } catch (Exception e) {
            System.err.println("Error executing findLongestProject");
            e.printStackTrace();
        }
        return list;
    }

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> list = new ArrayList<>();
        String sql = loadSql("sql/find_max_projects_client.sql");

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new MaxProjectCountClient(
                        rs.getString("name"),
                        rs.getInt("project_count")
                ));
            }

        } catch (Exception e) {
            System.err.println("Error executing findMaxProjectsClient");
            e.printStackTrace();
        }
        return list;
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        List<MaxSalaryWorker> list = new ArrayList<>();
        String sql = loadSql("sql/find_max_salary_worker.sql");

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new MaxSalaryWorker(
                        rs.getString("name"),
                        rs.getInt("salary")
                ));
            }

        } catch (Exception e) {
            System.err.println("Error executing findMaxSalaryWorker");
            e.printStackTrace();
        }
        return list;
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        List<YoungestEldestWorker> list = new ArrayList<>();
        String sql = loadSql("sql/find_youngest_eldest_workers.sql");

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new YoungestEldestWorker(
                        rs.getString("type"),
                        rs.getString("name"),
                        rs.getDate("birthday").toLocalDate()
                ));
            }

        } catch (Exception e) {
            System.err.println("Error executing findYoungestEldestWorkers");
            e.printStackTrace();
        }
        return list;
    }

    public List<ProjectPrice> printProjectPrices() {
        List<ProjectPrice> list = new ArrayList<>();
        String sql = loadSql("sql/print_project_prices.sql");

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new ProjectPrice(
                        rs.getString("name"),
                        rs.getInt("price")
                ));
            }

        } catch (Exception e) {
            System.err.println("Error executing printProjectPrices");
            e.printStackTrace();
        }
        return list;
    }
}
