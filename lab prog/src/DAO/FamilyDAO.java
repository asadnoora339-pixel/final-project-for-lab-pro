package DAO;

import Config.DBConnection;
import Models.Family;

import java.sql.*;
import java.util.ArrayList;

public class FamilyDAO {

    private Connection connection;

    public FamilyDAO() {
        connection = DBConnection.getInstance().getConnection();
    }

    public boolean insertFamily(Family family) {

        String sql = """
                INSERT INTO family
                (head_full_name, national_id, phone, location, family_size,
                 vulnerability_level, registration_date)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, family.getHeadFullName());
            ps.setString(2, family.getNationalId());
            ps.setString(3, family.getPhone());
            ps.setString(4, family.getLocation());
            ps.setInt(5, family.getFamilySize());
            ps.setString(6, family.getVulnerabilityLevel());
            ps.setDate(7, family.getRegistrationDate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateFamily(Family family) {

        String sql = """
                UPDATE family
                SET head_full_name = ?,
                    national_id = ?,
                    phone = ?,
                    location = ?,
                    family_size = ?,
                    vulnerability_level = ?,
                    registration_date = ?
                WHERE family_id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, family.getHeadFullName());
            ps.setString(2, family.getNationalId());
            ps.setString(3, family.getPhone());
            ps.setString(4, family.getLocation());
            ps.setInt(5, family.getFamilySize());
            ps.setString(6, family.getVulnerabilityLevel());
            ps.setDate(7, family.getRegistrationDate());
            ps.setInt(8, family.getFamilyId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteFamily(int familyId) {

        String sql = "DELETE FROM family WHERE family_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, familyId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private Family mapFamily(ResultSet rs) throws SQLException {
        return new Family(
                rs.getInt("family_id"),
                rs.getString("head_full_name"),
                rs.getString("national_id"),
                rs.getString("phone"),
                rs.getString("location"),
                rs.getInt("family_size"),
                rs.getString("vulnerability_level"),
                rs.getDate("registration_date")
        );
    }

    public ArrayList<Family> getAllFamilies() {

        ArrayList<Family> families = new ArrayList<>();
        String sql = "SELECT * FROM family";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                families.add(mapFamily(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return families;
    }

    public ArrayList<Family> getVulnerableFamiliesFirst() {

        ArrayList<Family> families = new ArrayList<>();

        String sql = """
                SELECT *
                FROM family
                ORDER BY
                CASE vulnerability_level
                    WHEN 'HIGH' THEN 1
                    WHEN 'MEDIUM' THEN 2
                    WHEN 'LOW' THEN 3
                    ELSE 4
                END
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                families.add(mapFamily(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return families;
    }

    public ArrayList<Family> getNotServedFamilies() {

        ArrayList<Family> families = new ArrayList<>();

        String sql = """
                SELECT *
                FROM family
                WHERE family_id NOT IN
                (SELECT DISTINCT family_id FROM aid_distribution)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                families.add(mapFamily(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return families;
    }

    public Family getFamilyById(int familyId) {

        String sql = "SELECT * FROM family WHERE family_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, familyId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapFamily(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean nationalIdExists(String nationalId) {

        String sql = "SELECT family_id FROM family WHERE national_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nationalId);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}