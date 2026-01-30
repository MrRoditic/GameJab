package com.gamejab.model;

public class Game {
  private int id;
  private String name;
  private String genre;
  private int releaseYear;
  private String description;
  private String ignLink;
  private String steamLink;

  public int getId() { return id; }
  public void setId(int id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getGenre() { return genre; }
  public void setGenre(String genre) { this.genre = genre; }
  public int getReleaseYear() { return releaseYear; }
  public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public String getIgnLink() { return ignLink; }
  public void setIgnLink(String ignLink) { this.ignLink = ignLink; }
  public String getSteamLink() { return steamLink; }
  public void setSteamLink(String steamLink) { this.steamLink = steamLink; }

  public String getDescriptionShort() {
    if (description == null) return "";
    String d = description.trim();
    if (d.length() <= 120) return d;
    return d.substring(0, 117) + "...";
  }
}


