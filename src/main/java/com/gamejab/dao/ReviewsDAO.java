package com.gamejab.dao;

import com.gamejab.model.ReviewView;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ReviewsDAO {
  private final DataSource dataSource;

  public ReviewsDAO(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  public List<ReviewView> listReviewsForGame(int gameId) throws Exception {
    String sql = ""
        + "SELECT r.id, r.rating, r.review_text, u.username, DATE_FORMAT(r.created_at, '%Y-%m-%d %H:%i') AS created_at "
        + "FROM reviews r JOIN users u ON u.id=r.user_id "
        + "WHERE r.game_id=? "
        + "ORDER BY r.created_at DESC";
    List<ReviewView> out = new ArrayList<>();
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, gameId);
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          ReviewView rv = new ReviewView();
          rv.setId(rs.getInt("id"));
          rv.setRating(rs.getInt("rating"));
          rv.setReviewText(rs.getString("review_text"));
          rv.setUsername(rs.getString("username"));
          rv.setCreatedAt(rs.getString("created_at"));
          out.add(rv);
        }
      }
    }
    return out;
  }

  public ReviewView getMyReviewForGame(int userId, int gameId) throws Exception {
    String sql = "SELECT id, rating, review_text FROM reviews WHERE user_id=? AND game_id=?";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, userId);
      ps.setInt(2, gameId);
      try (ResultSet rs = ps.executeQuery()) {
        if (!rs.next()) return null;
        ReviewView rv = new ReviewView();
        rv.setId(rs.getInt("id"));
        rv.setRating(rs.getInt("rating"));
        rv.setReviewText(rs.getString("review_text"));
        rv.setGameId(gameId);
        return rv;
      }
    }
  }

  public void upsertReview(int userId, int gameId, int rating, String reviewText) throws Exception {
    String update = "UPDATE reviews SET rating=?, review_text=? WHERE user_id=? AND game_id=?";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(update)) {
      ps.setInt(1, rating);
      ps.setString(2, reviewText);
      ps.setInt(3, userId);
      ps.setInt(4, gameId);
      int n = ps.executeUpdate();
      if (n > 0) return;
    }

    String insert = "INSERT INTO reviews (user_id, game_id, rating, review_text) VALUES (?,?,?,?)";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(insert)) {
      ps.setInt(1, userId);
      ps.setInt(2, gameId);
      ps.setInt(3, rating);
      ps.setString(4, reviewText);
      ps.executeUpdate();
    }
  }

  public List<ReviewView> listReviewsByUser(int userId) throws Exception {
    String sql = ""
        + "SELECT r.id, r.game_id, g.name AS game_name, r.rating, r.review_text "
        + "FROM reviews r JOIN games g ON g.id=r.game_id "
        + "WHERE r.user_id=? "
        + "ORDER BY r.updated_at DESC";
    List<ReviewView> out = new ArrayList<>();
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, userId);
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          ReviewView rv = new ReviewView();
          rv.setId(rs.getInt("id"));
          rv.setGameId(rs.getInt("game_id"));
          rv.setGameName(rs.getString("game_name"));
          rv.setRating(rs.getInt("rating"));
          rv.setReviewText(rs.getString("review_text"));
          out.add(rv);
        }
      }
    }
    return out;
  }

  public int countReviewsByUser(int userId) throws Exception {
    String sql = "SELECT COUNT(*) AS c FROM reviews WHERE user_id=?";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, userId);
      try (ResultSet rs = ps.executeQuery()) {
        rs.next();
        return rs.getInt("c");
      }
    }
  }
}

