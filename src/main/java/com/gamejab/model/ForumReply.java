package com.gamejab.model;

public class ForumReply {
  private int id;
  private int postId;
  private String username;
  private String content;
  private String createdAt;

  public int getId() { return id; }
  public void setId(int id) { this.id = id; }
  public int getPostId() { return postId; }
  public void setPostId(int postId) { this.postId = postId; }
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public String getCreatedAt() { return createdAt; }
  public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}


