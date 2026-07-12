package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Artista;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ArtistaDAOBanco implements IDAOArtista {

    private final Connection conexao;

    public ArtistaDAOBanco(Connection conexao) {
        this.conexao = conexao;
    }

    @Override
    public void salvar(Artista artista) throws Exception {
        String sql = "INSERT INTO ARTISTA (NOME) VALUES (?);";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, artista.getNome());
            stmt.executeUpdate();
            try (ResultSet chaves = stmt.getGeneratedKeys()) {
                if (chaves.next()) {
                    artista.setId(chaves.getInt(1));
                }
            }
        }
    }

    @Override
    public void atualizar(int id, Artista artista) throws Exception {
        String sql = "UPDATE ARTISTA SET NOME = ? WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setString(1, artista.getNome());
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM ARTISTA WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public Artista buscar(int id) throws Exception {
        String sql = "SELECT * FROM ARTISTA WHERE ID = ?;";
        try (PreparedStatement stmt = this.conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Artista(rs.getInt("ID"), rs.getString("NOME"));
                }
            }
        }
        return null;
    }

    @Override
    public List<Artista> buscarTodos() throws Exception {
        String sql = "SELECT * FROM ARTISTA;";
        List<Artista> artistas = new ArrayList<>();
        try (Statement stmt = this.conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                artistas.add(new Artista(rs.getInt("ID"), rs.getString("NOME")));
            }
        }
        return artistas;
    }
}
