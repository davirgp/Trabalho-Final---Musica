package com.projeto.gerenciadormusical.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Abre a conexao com o banco SQLite e garante que as tabelas existam.
 */
public class ConexaoSQLite {

    private final Connection conexao;

    public ConexaoSQLite(String nomeArquivoBanco) throws SQLException {
        String url = "jdbc:sqlite:" + nomeArquivoBanco;
        this.conexao = DriverManager.getConnection(url);
        try (Statement stmt = this.conexao.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        this.criarTabelaArtista();
        this.criarTabelaAlbum();
        this.criarTabelaMusica();
    }

    public Connection getConexao() {
        return this.conexao;
    }

    private void criarTabelaArtista() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS ARTISTA ("
                + " ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " NOME TEXT NOT NULL);";
        try (Statement stmt = this.conexao.createStatement()) {
            stmt.execute(sql);
        }
    }

    private void criarTabelaAlbum() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS ALBUM ("
                + " ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " NOME TEXT NOT NULL,"
                + " ANO_LANCAMENTO INTEGER NOT NULL,"
                + " ID_ARTISTA INTEGER NOT NULL,"
                + " FOREIGN KEY (ID_ARTISTA) REFERENCES ARTISTA(ID));";
        try (Statement stmt = this.conexao.createStatement()) {
            stmt.execute(sql);
        }
    }

    private void criarTabelaMusica() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS MUSICA ("
                + " ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " TITULO TEXT NOT NULL,"
                + " DURACAO REAL NOT NULL,"
                + " ID_ALBUM INTEGER NOT NULL,"
                + " FOREIGN KEY (ID_ALBUM) REFERENCES ALBUM(ID));";
        try (Statement stmt = this.conexao.createStatement()) {
            stmt.execute(sql);
        }
    }
}
