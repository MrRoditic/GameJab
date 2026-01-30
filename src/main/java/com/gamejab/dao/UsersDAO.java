package com.gamejab.dao;

import com.gamejab.model.User;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Repository
public class UsersDAO {
  private final DataSource dataSource;

  public UsersDAO(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  public User createUser(String username, String email, String password) throws Exception {
    String sql = "INSERT INTO users (username, email, password) VALUES (?,?,?)";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, username);
      ps.setString(2, email);
      ps.setString(3, password); // School MVP: plain-text storage is insecure for production.
      ps.executeUpdate();
      try (ResultSet keys = ps.getGeneratedKeys()) {
        if (!keys.next()) throw new IllegalStateException("No generated key");
        User u = new User();
        u.setId(keys.getInt(1));
        u.setUsername(username);
        u.setEmail(email);
        return u;
      }
    }
  }

  public User loginByUsernameOrEmail(String identifier, String password) throws Exception {
    // Using BINARY for case-sensitive password comparison (MySQL collations are often case-insensitive)
    String sql = "SELECT id, username, email FROM users WHERE (username=? OR email=?) AND BINARY password=?";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setString(1, identifier);
      ps.setString(2, identifier);
      ps.setString(3, password);
      try (ResultSet rs = ps.executeQuery()) {
        if (!rs.next()) return null;
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        return u;
      }
    }
  }

  public User getById(int id) throws Exception {
    String sql = "SELECT id, username, email FROM users WHERE id=?";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (!rs.next()) return null;
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        return u;
      }
    }
  }
}

