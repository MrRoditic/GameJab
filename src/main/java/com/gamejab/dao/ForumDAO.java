package com.gamejab.dao;

import com.gamejab.model.ForumPostView;
import com.gamejab.model.ForumReply;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ForumDAO {
  private final DataSource dataSource;

  public ForumDAO(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  public void createPost(int userId, Integer gameId, String title, String content) throws Exception {
    String sql = "INSERT INTO forum_posts (user_id, game_id, title, content) VALUES (?,?,?,?)";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, userId);
      if (gameId == null) ps.setNull(2, java.sql.Types.INTEGER);
      else ps.setInt(2, gameId.intValue());
      ps.setString(3, title);
      ps.setString(4, content);
      ps.executeUpdate();
    }
  }

  public void createReply(int userId, int postId, String content) throws Exception {
    String sql = "INSERT INTO forum_replies (post_id, user_id, content) VALUES (?,?,?)";
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, postId);
      ps.setInt(2, userId);
      ps.setString(3, content);
      ps.executeUpdate();
    }
  }

  public List<ForumPostView> listPosts(Integer gameId, int limit, int repliesPerPost) throws Exception {
    String sql = ""
        + "SELECT p.id, p.game_id, p.title, p.content, u.username, "
        + "DATE_FORMAT(p.created_at, '%Y-%m-%d %H:%i') AS created_at, "
        + "(SELECT COUNT(*) FROM forum_replies r WHERE r.post_id=p.id) AS reply_count "
        + "FROM forum_posts p JOIN users u ON u.id=p.user_id "
        + (gameId == null ? "WHERE p.game_id IS NULL " : "WHERE p.game_id=? ")
        + "ORDER BY p.created_at DESC "
        + (limit > 0 ? "LIMIT " + limit : "");

    List<ForumPostView> posts = new ArrayList<>();
    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      if (gameId != null) ps.setInt(1, gameId.intValue());
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          ForumPostView p = new ForumPostView();
          p.setId(rs.getInt("id"));
          int gid = rs.getInt("game_id");
          p.setGameId(rs.wasNull() ? null : Integer.valueOf(gid));
          p.setTitle(rs.getString("title"));
          p.setContent(rs.getString("content"));
          p.setUsername(rs.getString("username"));
          p.setCreatedAt(rs.getString("created_at"));
          p.setReplyCount(rs.getInt("reply_count"));
          posts.add(p);
        }
      }
    }

    if (posts.isEmpty() || repliesPerPost <= 0) return posts;

    Map<Integer, ForumPostView> byId = new HashMap<>();
    for (ForumPostView p : posts) byId.put(p.getId(), p);

    StringBuilder ids = new StringBuilder();
    for (int i = 0; i < posts.size(); i++) {
      if (i > 0) ids.append(",");
      ids.append("?");
    }

    String replySql = ""
        + "SELECT r.id, r.post_id, r.content, u.username, DATE_FORMAT(r.created_at, '%Y-%m-%d %H:%i') AS created_at "
        + "FROM forum_replies r JOIN users u ON u.id=r.user_id "
        + "WHERE r.post_id IN (" + ids + ") "
        + "ORDER BY r.created_at ASC";

    try (Connection c = dataSource.getConnection();
         PreparedStatement ps = c.prepareStatement(replySql)) {
      for (int i = 0; i < posts.size(); i++) ps.setInt(i + 1, posts.get(i).getId());
      try (ResultSet rs = ps.executeQuery()) {
        Map<Integer, Integer> perPost = new HashMap<>();
        while (rs.next()) {
          int postId = rs.getInt("post_id");
          int count = perPost.getOrDefault(postId, 0);
          if (count >= repliesPerPost) continue;
          perPost.put(postId, count + 1);

          ForumReply r = new ForumReply();
          r.setId(rs.getInt("id"));
          r.setPostId(postId);
          r.setContent(rs.getString("content"));
          r.setUsername(rs.getString("username"));
          r.setCreatedAt(rs.getString("created_at"));

          ForumPostView post = byId.get(postId);
          if (post != null) {
            if (post.getReplies() == null) post.setReplies(new ArrayList<>());
            post.getReplies().add(r);
          }
        }
      }
    }
    return posts;
  }
}

