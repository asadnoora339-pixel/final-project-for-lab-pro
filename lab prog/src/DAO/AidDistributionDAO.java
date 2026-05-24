package DAO;

import Config.DBConnection;
import Models.AidDistribution;
import Models.Family;
import Models.Organization;
import Models.User;

import java.sql.*;
import java.util.ArrayList;

public class AidDistributionDAO {

    private Connection connection;

    public AidDistributionDAO() {
        connection = DBConnection.getInstance().getConnection();
    }

    public boolean insertDistribution(AidDistribution aid) {

        String sql = """
                INSERT INTO aid_distribution
                (family_id, user_id, org_id, aid_type, distribution_date)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, aid.getFamily().getFamilyId());
            ps.setInt(2, aid.getUser().getUserId());
            ps.setInt(3, aid.getOrganization().getOrgId());
            ps.setString(4, aid.getAidType());
            ps.setDate(5, aid.getDistributionDate());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean hasDuplicateAid(Family family, String aidType) {

        if (family.getVulnerabilityLevel().equalsIgnoreCase("HIGH")) {
            return false;
        }

        String sql = """
                SELECT distribution_id
                FROM aid_distribution
                WHERE family_id = ?
                AND distribution_date >= DATE_SUB(CURDATE(), INTERVAL 30 DAY)
                LIMIT 1
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, family.getFamilyId());

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean hasSameAidTypeWithin30Days(Family family, String aidType) {

        if (family.getVulnerabilityLevel().equalsIgnoreCase("HIGH")) {
            return false;
        }

        String sql = """
                SELECT distribution_id
                FROM aid_distribution
                WHERE family_id = ?
                AND aid_type = ?
                AND distribution_date >= DATE_SUB(CURDATE(), INTERVAL 30 DAY)
                LIMIT 1
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, family.getFamilyId());
            ps.setString(2, aidType);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public String getDuplicateDetails(Family family, String aidType) {

        String sql = """
                SELECT ad.aid_type,
                       ad.distribution_date,
                       o.name AS organization_name
                FROM aid_distribution ad
                JOIN organization o
                ON ad.org_id = o.org_id
                WHERE ad.family_id = ?
                AND ad.distribution_date >= DATE_SUB(CURDATE(), INTERVAL 30 DAY)
                ORDER BY ad.distribution_date DESC
                LIMIT 1
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, family.getFamilyId());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean sameAidType =
                        rs.getString("aid_type").equalsIgnoreCase(aidType);

                return "Duplicate Aid Alert"
                        + "\nReason: Family already received aid within the last 30 days"
                        + "\nFamily Name: " + family.getHeadFullName()
                        + "\nVulnerability: " + family.getVulnerabilityLevel()
                        + "\nPrevious Aid Type: " + rs.getString("aid_type")
                        + "\nNew Aid Type: " + aidType
                        + "\nSame Aid Type: " + (sameAidType ? "Yes" : "No")
                        + "\nOrganization: " + rs.getString("organization_name")
                        + "\nDate: " + rs.getDate("distribution_date");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "";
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

    public ArrayList<AidDistribution> getAllDistributions() {

        ArrayList<AidDistribution> list = new ArrayList<>();

        String sql = """
                SELECT ad.*,
                       f.head_full_name,
                       f.national_id,
                       f.phone,
                       f.location,
                       f.family_size,
                       f.vulnerability_level,
                       f.registration_date,

                       u.full_name,
                       u.username,
                       u.password,
                       u.email,
                       u.role,
                       u.photo,

                       o.name,
                       o.type,
                       o.contact_info

                FROM aid_distribution ad

                JOIN family f
                ON ad.family_id = f.family_id

                JOIN users u
                ON ad.user_id = u.user_id

                JOIN organization o
                ON ad.org_id = o.org_id
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Family family = mapFamily(rs);

                Organization org = new Organization(
                        rs.getInt("org_id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("contact_info")
                );

                User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("photo"),
                        org
                );

                AidDistribution aid = new AidDistribution(
                        rs.getInt("distribution_id"),
                        family,
                        user,
                        org,
                        rs.getString("aid_type"),
                        rs.getDate("distribution_date")
                );

                list.add(aid);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<AidDistribution> searchByOrganization(int orgId) {

        ArrayList<AidDistribution> list = new ArrayList<>();

        String sql = """
                SELECT ad.*,
                       f.head_full_name,
                       f.national_id,
                       f.phone,
                       f.location,
                       f.family_size,
                       f.vulnerability_level,
                       f.registration_date,

                       u.full_name,
                       u.username,
                       u.password,
                       u.email,
                       u.role,
                       u.photo,

                       o.name,
                       o.type,
                       o.contact_info

                FROM aid_distribution ad

                JOIN family f
                ON ad.family_id = f.family_id

                JOIN users u
                ON ad.user_id = u.user_id

                JOIN organization o
                ON ad.org_id = o.org_id

                WHERE ad.org_id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orgId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Family family = mapFamily(rs);

                Organization org = new Organization(
                        rs.getInt("org_id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("contact_info")
                );

                User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("photo"),
                        org
                );

                AidDistribution aid = new AidDistribution(
                        rs.getInt("distribution_id"),
                        family,
                        user,
                        org,
                        rs.getString("aid_type"),
                        rs.getDate("distribution_date")
                );

                list.add(aid);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}