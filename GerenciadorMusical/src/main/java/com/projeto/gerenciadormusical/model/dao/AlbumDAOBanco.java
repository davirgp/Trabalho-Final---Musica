package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Album;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AlbumDAOBanco implements IDAOAlbum {

    private final Connection conexao;

    public AlbumDAOBanco(Connection conexao) {
        this.conexao = conexao;
    }

    @Override
    public void salvar(Album album) throws Exception {
        String sql = "INSERT INTO ALBUM (NOME, ANO_LANCAMENTO, ID_ARTISTA) VALUES (?, ?, ?);";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, album.getNome());
            stmt.setInt(2, album.getAnoLancamento());
            stmt.setInt(3, album.getIdArtista());
            stmt.executeUpdate();
            try (ResultSet chaves = stmt.getGeneratedKeys()) {
                if (chaves.next()) {
                    album.setId(chaves.getInt(1));
                }
            }
        }
    }

    @Override
    public void atualizar(int id, Album album) throws Exception {
        String sql = "UPDATE ALBUM SET NOME = ?, ANO_LANCAMENTO = ? WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setString(1, album.getNome());
            stmt.setInt(2, album.getAnoLancamento());
            stmt.setInt(3, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM ALBUM WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public Album buscar(int id) throws Exception {
        String sql = "SELECT * FROM ALBUM WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return this.mapear(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Album> buscarTodos() throws Exception {
        String sql = "SELECT * FROM ALBUM;";
        List<Album> albuns = new ArrayList<>();
        try (Statement stmt = this.conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                albuns.add(this.mapear(rs));
            }
        }
        return albuns;
    }

    public List<Album> buscarPorArtista(int idArtista) throws Exception {
        String sql = "SELECT * FROM ALBUM WHERE ID_ARTISTA = ?;";
        List<Album> albuns = new ArrayList<>();
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setInt(1, idArtista);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    albuns.add(this.mapear(rs));
                }
            }
        }
        return albuns;
    }

    private Album mapear(ResultSet rs) throws Exception {
        return new Album(
                rs.getInt("ID"),
                rs.getString("NOME"),
                rs.getInt("ANO_LANCAMENTO"),
                rs.getInt("ID_ARTISTA"));
    }
}
