package com.gamejab.model;

import java.util.ArrayList;
import java.util.List;

public class ForumPostView {
  private int id;
  private Integer gameId;
  private String title;
  private String content;
  private String username;
  private String createdAt;
  private int replyCount;
  private List<ForumReply> replies = new ArrayList<>();

  public int getId() { return id; }
  public void setId(int id) { this.id = id; }
  public Integer getGameId() { return gameId; }
  public void setGameId(Integer gameId) { this.gameId = gameId; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getCreatedAt() { return createdAt; }
  public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
  public int getReplyCount() { return replyCount; }
  public void setReplyCount(int replyCount) { this.replyCount = replyCount; }
  public List<ForumReply> getReplies() { return replies; }
  public void setReplies(List<ForumReply> replies) { this.replies = replies; }

  public String getContentShort() {
    if (content == null) return "";
    String c = content.trim();
    if (c.length() <= 120) return c;
    return c.substring(0, 117) + "...";
  }
}


