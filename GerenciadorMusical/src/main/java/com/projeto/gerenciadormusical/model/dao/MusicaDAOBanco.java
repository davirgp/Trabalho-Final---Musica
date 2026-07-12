package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Musica;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MusicaDAOBanco implements IDAOMusica {

    private final Connection conexao;

    public MusicaDAOBanco(Connection conexao) {
        this.conexao = conexao;
    }

    @Override
    public void salvar(Musica musica) throws Exception {
        String sql = "INSERT INTO MUSICA (TITULO, DURACAO, ID_ALBUM) VALUES (?, ?, ?);";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, musica.getTitulo());
            stmt.setDouble(2, musica.getDuracao());
            stmt.setInt(3, musica.getIdAlbum());
            stmt.executeUpdate();
            try (ResultSet chaves = stmt.getGeneratedKeys()) {
                if (chaves.next()) {
                    musica.setId(chaves.getInt(1));
                }
            }
        }
    }

    @Override
    public void atualizar(int id, Musica musica) throws Exception {
        String sql = "UPDATE MUSICA SET TITULO = ?, DURACAO = ? WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setString(1, musica.getTitulo());
            stmt.setDouble(2, musica.getDuracao());
            stmt.setInt(3, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM MUSICA WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public Musica buscar(int id) throws Exception {
        String sql = "SELECT * FROM MUSICA WHERE ID = ?;";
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
    public List<Musica> buscarTodas() throws Exception {
        String sql = "SELECT * FROM MUSICA;";
        List<Musica> musicas = new ArrayList<>();
        try (Statement stmt = this.conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                musicas.add(this.mapear(rs));
            }
        }
        return musicas;
    }

    public List<Musica> buscarPorAlbum(int idAlbum) throws Exception {
        String sql = "SELECT * FROM MUSICA WHERE ID_ALBUM = ?;";
        List<Musica> musicas = new ArrayList<>();
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setInt(1, idAlbum);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    musicas.add(this.mapear(rs));
                }
            }
        }
        return musicas;
    }

    private Musica mapear(ResultSet rs) throws Exception {
        return new Musica(
                rs.getInt("ID"),
                rs.getString("TITULO"),
                rs.getDouble("DURACAO"),
                rs.getInt("ID_ALBUM"));
    }
}
