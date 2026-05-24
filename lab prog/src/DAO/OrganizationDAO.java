package DAO;

import Config.DBConnection;
import Models.Organization;

import java.sql.*;
import java.util.ArrayList;

public class OrganizationDAO {

    private Connection connection;

    public OrganizationDAO() {
        connection = DBConnection.getInstance().getConnection();
    }

    public boolean insertOrganization(Organization org) {

        String sql = """
                INSERT INTO organization(name, type, contact_info)
                VALUES (?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, org.getName());
            ps.setString(2, org.getType());
            ps.setString(3, org.getContactInfo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateOrganization(Organization org) {

        String sql = """
                UPDATE organization
                SET name = ?, type = ?, contact_info = ?
                WHERE org_id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, org.getName());
            ps.setString(2, org.getType());
            ps.setString(3, org.getContactInfo());
            ps.setInt(4, org.getOrgId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteOrganization(int orgId) {

        String sql = "DELETE FROM organization WHERE org_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orgId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public ArrayList<Organization> getAllOrganizations() {

        ArrayList<Organization> list = new ArrayList<>();

        String sql = "SELECT * FROM organization";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Organization org = new Organization(
                        rs.getInt("org_id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("contact_info")
                );

                list.add(org);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public Organization getOrganizationById(int orgId) {

        String sql = "SELECT * FROM organization WHERE org_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orgId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Organization(
                        rs.getInt("org_id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("contact_info")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}