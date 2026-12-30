package by.youranimelist.dao.impl;

import lombok.extern.log4j.Log4j2;
import by.youranimelist.bean.User;
import by.youranimelist.bean.UserPrivilegeRole;
import by.youranimelist.dao.UserDAO;
import by.youranimelist.dao.exception.DAOException;
import com.google.common.hash.Hashing;
import org.apache.logging.log4j.Level;

import java.nio.charset.StandardCharsets;
import java.sql.*;

/**
 * The SQLUserDAO class is an implementation of the UserDAO interface that interacts with a SQL database.
 * It provides methods for accessing and manipulating user data in the database.
 */
@Log4j2
public class SQLUserDAO implements UserDAO {
    /**
     * Extracts a User object from the ResultSet.
     *
     * @param rs the ResultSet containing user data
     * @return the extracted User object
     * @throws SQLException if an error occurs while extracting the user data
     */
    private User extractUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id"),
                rs.getString("login"),
                UserPrivilegeRole.valueOf(
                        rs.getString("role_name")
                        .toUpperCase()),
                rs.getFloat("status_value"),
                rs.getBoolean("ban")
        );
    }

    /**
     * Retrieves a user by their ID.
     *
     * @param userId the ID of the user to retrieve
     * @return the user with the specified ID
     * @throws DAOException if an error occurs while retrieving the user
     */
    @Override
    public User getUser(int userId) throws DAOException {
        ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
        String sql = """
                SELECT u.*, r.name AS role_name
                FROM users u JOIN role r ON u.role_id = r.id
                WHERE u.id = ?;
                """;
        User user = null;
        try (Connection connection = connectionPool.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, userId);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    user = extractUser(rs);
                }
            }
        } catch (SQLException | InterruptedException e) {
            logger.log(Level.ERROR, "Error in getting user from db.");
            throw new DAOException(e.getMessage());
        }
        return user;
    }

    /**
     * Authenticates a user by their login and password.
     *
     * @param login    the user's login
     * @param password the user's password
     * @return the authenticated user
     * @throws DAOException if an error occurs while authenticating the user
     */
    @Override
    public User signIn(String login, String password) throws DAOException {
        ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
        String passwordHash = Hashing.sha256()
                .hashString(password, StandardCharsets.UTF_8)
                .toString();

        String sql = """
                SELECT users.*, r.name AS role_name
                FROM users JOIN role r ON users.role_id = r.id
                WHERE users.login = ? AND users.password = ?
                LIMIT 1;
                """;

        User user = null;
        try (Connection connection = connectionPool.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, login);
            preparedStatement.setString(2, passwordHash);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    user = extractUser(rs);
                }
            }
        } catch (SQLException | InterruptedException e) {
            logger.log(Level.ERROR, "Error in user sign in db level.");
            throw new DAOException(e.getMessage());
        }
        return user;
    }

    /**
     * Registers a new user with the specified login and password.
     *
     * @param login    the user's login
     * @param password the user's password
     * @return the registered user
     * @throws DAOException if an error occurs while registering the user
     */
    @Override
    public User register(String login, String password) throws DAOException {
        int roleId = 3;
        float statusValue = 0.0f;
        String imagePath = null;
        boolean isBanned = false;
        String passwordHash = Hashing.sha256()
                .hashString(password, StandardCharsets.UTF_8)
                .toString();

        ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
        String registerUserSql = """
                INSERT INTO users(login, password, role_id, status_value, image_path, ban)
                VALUES(?, ?, ?, ?, ?, ?);
                """;

        try (Connection connection = connectionPool.getConnection();
            PreparedStatement preparedStatement = connection.
                    prepareStatement(registerUserSql, Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, login);
            preparedStatement.setString(2, passwordHash);
            preparedStatement.setInt(3, roleId);
            preparedStatement.setDouble(4, statusValue);
            preparedStatement.setString(5, imagePath);
            preparedStatement.setBoolean(6, isBanned);

            int rowAffected = preparedStatement.executeUpdate();
            if (rowAffected == 1) {
                try (ResultSet rs = preparedStatement.getGeneratedKeys()) {
                    if (rs.next()) {
                        int userId = rs.getInt(1);
                        return new User(userId, login, UserPrivilegeRole.USER, statusValue, isBanned);
                    }
                }
            }
        } catch (SQLException | InterruptedException e) {
            logger.log(Level.ERROR, "Error in user registration db level");
            throw new DAOException(e.getMessage());
        }
        return null;
    }

    /**
     * Bans a user with the specified user ID.
     *
     * @param userId the ID of the user to ban
     * @throws DAOException if an error occurs while banning the user
     */
    @Override
    public void ban(int userId) throws DAOException {
        ConnectionPool connectionPool = ConnectionPool.getConnectionPool();

        String sql = "UPDATE users SET ban = TRUE WHERE id = ?;";
        int nEffectedRows;

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, userId);
            nEffectedRows = preparedStatement.executeUpdate();
        } catch (SQLException | InterruptedException e) {
            logger.log(Level.ERROR, "Error in user sign in db level.");
            throw new DAOException(e.getMessage());
        }
        if (nEffectedRows != 1) {
            throw new DAOException("Number of effected rows after updating ban status != 1");
        }
    }

    /**
     * Unbans a user with the specified user ID.
     *
     * @param userId the ID of the user to unban
     * @throws DAOException if an error occurs while unbanning the user
     */
    @Override
    public void unban(int userId) throws DAOException {
        ConnectionPool connectionPool = ConnectionPool.getConnectionPool();

        String sql = "UPDATE users SET ban = FALSE WHERE id = ?;";
        int nEffectedRows;

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, userId);
            nEffectedRows = preparedStatement.executeUpdate();
        } catch (SQLException | InterruptedException e) {
            logger.log(Level.ERROR, "Error in user unban db level.");
            throw new DAOException(e.getMessage());
        }
        if (nEffectedRows != 1) {
            throw new DAOException("Number of effected rows after updating ban status != 1");
        }
    }
}
