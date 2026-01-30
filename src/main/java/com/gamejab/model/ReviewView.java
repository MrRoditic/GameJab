package com.gamejab.model;

public class ReviewView {
  private int id;
  private int gameId;
  private String gameName;
  private int rating;
  private String reviewText;
  private String username;
  private String createdAt;

  public int getId() { return id; }
  public void setId(int id) { this.id = id; }
  public int getGameId() { return gameId; }
  public void setGameId(int gameId) { this.gameId = gameId; }
  public String getGameName() { return gameName; }
  public void setGameName(String gameName) { this.gameName = gameName; }
  public int getRating() { return rating; }
  public void setRating(int rating) { this.rating = rating; }
  public String getReviewText() { return reviewText; }
  public void setReviewText(String reviewText) { this.reviewText = reviewText; }
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getCreatedAt() { return createdAt; }
  public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}


