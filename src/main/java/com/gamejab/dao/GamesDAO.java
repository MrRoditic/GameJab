package com.gamejab.dao;

import com.gamejab.model.Game;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class GamesDAO {
    private final DataSource dataSource;

    public GamesDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Game> listGames() throws Exception {
        String sql = "SELECT id, name, genre, release_year, description, ign_link, steam_link FROM games ORDER BY name";
        List<Game> out = new ArrayList<>();
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(mapGame(rs));
        }
        return out;
    }

    public Game getGameById(int id) throws Exception {
        String sql = "SELECT id, name, genre, release_year, description, ign_link, steam_link FROM games WHERE id=?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return mapGame(rs);
            }
        }
    }

    private Game mapGame(ResultSet rs) throws Exception {
        Game g = new Game();
        g.setId(rs.getInt("id"));
        g.setName(rs.getString("name"));
        g.setGenre(rs.getString("genre"));
        g.setReleaseYear(rs.getInt("release_year"));
        g.setDescription(rs.getString("description"));
        g.setIgnLink(rs.getString("ign_link"));
        g.setSteamLink(rs.getString("steam_link"));
        return g;
    }
}

