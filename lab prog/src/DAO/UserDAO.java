package DAO;

import Config.DBConnection;
import Models.Organization;
import Models.User;

import java.sql.*;
import java.util.ArrayList;

public class UserDAO {

    private Connection connection;

    public UserDAO() {
        connection = DBConnection.getInstance().getConnection();
    }

    public User login(String username, String password) {

        String sql = """
                SELECT u.*, o.name, o.type, o.contact_info
                FROM users u
                LEFT JOIN organization o ON u.org_id = o.org_id
                WHERE u.username = ? AND u.password = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Organization org = null;

                if (rs.getInt("org_id") != 0) {
                    org = new Organization(
                            rs.getInt("org_id"),
                            rs.getString("name"),
                            rs.getString("type"),
                            rs.getString("contact_info")
                    );
                }

                return new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("photo"),
                        org
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean insertUser(User user) {

        String sql = """
                INSERT INTO users
                (full_name, username, password, email, role, photo, org_id)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getRole());
            ps.setString(6, user.getPhoto());

            if (user.getOrganization() != null) {
                ps.setInt(7, user.getOrganization().getOrgId());
            } else {
                ps.setNull(7, Types.INTEGER);
            }

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateUser(User user) {

        String sql = """
                UPDATE users
                SET full_name = ?, username = ?, password = ?,
                    email = ?, role = ?, photo = ?, org_id = ?
                WHERE user_id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getRole());
            ps.setString(6, user.getPhoto());

            if (user.getOrganization() != null) {
                ps.setInt(7, user.getOrganization().getOrgId());
            } else {
                ps.setNull(7, Types.INTEGER);
            }

            ps.setInt(8, user.getUserId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteUser(int userId) {

        String sql = "DELETE FROM users WHERE user_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public ArrayList<User> getAllUsers() {

        ArrayList<User> users = new ArrayList<>();

        String sql = """
                SELECT u.*, o.name, o.type, o.contact_info
                FROM users u
                LEFT JOIN organization o ON u.org_id = o.org_id
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Organization org = null;

                if (rs.getInt("org_id") != 0) {
                    org = new Organization(
                            rs.getInt("org_id"),
                            rs.getString("name"),
                            rs.getString("type"),
                            rs.getString("contact_info")
                    );
                }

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

                users.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

    public boolean usernameExists(String username) {

        String sql = "SELECT user_id FROM users WHERE username = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean emailExists(String email) {

        String sql = "SELECT user_id FROM users WHERE email = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean emailExistsForAnotherUser(String email, int userId) {

        String sql = "SELECT user_id FROM users WHERE email = ? AND user_id <> ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean changePassword(int userId, String currentPassword, String newPassword) {

        String checkSql = "SELECT user_id FROM users WHERE user_id = ? AND password = ?";

        try (PreparedStatement checkPs = connection.prepareStatement(checkSql)) {

            checkPs.setInt(1, userId);
            checkPs.setString(2, currentPassword);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                return false;
            }

            String updateSql = "UPDATE users SET password = ? WHERE user_id = ?";

            try (PreparedStatement updatePs = connection.prepareStatement(updateSql)) {

                updatePs.setString(1, newPassword);
                updatePs.setInt(2, userId);

                return updatePs.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}