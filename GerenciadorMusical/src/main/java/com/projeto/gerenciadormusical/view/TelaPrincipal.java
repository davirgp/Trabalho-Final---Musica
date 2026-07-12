package com.projeto.gerenciadormusical.view;

import com.projeto.gerenciadormusical.conexao.ConexaoSQLite;
import com.projeto.gerenciadormusical.controller.AlbumController;
import com.projeto.gerenciadormusical.controller.ArtistaController;
import com.projeto.gerenciadormusical.controller.MusicaController;
import com.projeto.gerenciadormusical.model.dao.AlbumDAOArquivo;
import com.projeto.gerenciadormusical.model.dao.AlbumDAOBanco;
import com.projeto.gerenciadormusical.model.dao.ArtistaDAOArquivo;
import com.projeto.gerenciadormusical.model.dao.ArtistaDAOBanco;
import com.projeto.gerenciadormusical.model.dao.IDAOAlbum;
import com.projeto.gerenciadormusical.model.dao.IDAOArtista;
import com.projeto.gerenciadormusical.model.dao.IDAOMusica;
import com.projeto.gerenciadormusical.model.dao.MusicaDAOArquivo;
import com.projeto.gerenciadormusical.model.dao.MusicaDAOBanco;
import com.projeto.gerenciadormusical.model.file.SerializadorJsonAlbum;
import com.projeto.gerenciadormusical.model.file.SerializadorJsonArtista;
import com.projeto.gerenciadormusical.model.file.SerializadorJsonMusica;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Tela inicial do sistema. Escolhe o tipo de persistencia (arquivo JSON ou
 * banco SQLite) e monta a cadeia de dependencias (DAO -> Repositorio ->
 * Controller) antes de abrir as telas de cadastro. Essa e a demonstracao
 * pratica da Inversao de Dependencia: os Controllers so conhecem as
 * interfaces IDAOArtista/IDAOAlbum/IDAOMusica.
 */
public class TelaPrincipal extends JFrame {

    private ArtistaController artistaController;
    private AlbumController albumController;
    private MusicaController musicaController;

    public TelaPrincipal() {
        super("Gerenciador Musical");
        this.montarDependencias();
        this.montarTela();
    }

    private void montarDependencias() {
        Object[] opcoes = {"Arquivo (JSON)", "Banco (SQLite)"};
        int escolha = JOptionPane.showOptionDialog(null,
                "Escolha o tipo de persistencia:", "Gerenciador Musical",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, opcoes, opcoes[0]);

        IDAOMusica daoMusica;
        IDAOAlbum daoAlbum;
        IDAOArtista daoArtista;

        try {
            if (escolha == 1) {
                ConexaoSQLite conexao = new ConexaoSQLite("gerenciador_musical.db");
                daoMusica = new MusicaDAOBanco(conexao.getConexao());
                daoAlbum = new AlbumDAOBanco(conexao.getConexao());
                daoArtista = new ArtistaDAOBanco(conexao.getConexao());
            } else {
                daoMusica = new MusicaDAOArquivo(new SerializadorJsonMusica(), "musicas.json");
                daoAlbum = new AlbumDAOArquivo(new SerializadorJsonAlbum(), "albuns.json");
                daoArtista = new ArtistaDAOArquivo(new SerializadorJsonArtista(), "artistas.json");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao iniciar a persistencia: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
            return;
        }

        this.musicaController = new MusicaController(daoMusica);
        this.albumController = new AlbumController(daoAlbum, this.musicaController);
        this.artistaController = new ArtistaController(daoArtista, this.albumController);
    }

    private void montarTela() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(360, 220);
        this.setLocationRelativeTo(null);
        this.setLayout(new GridLayout(2, 1, 8, 8));

        JLabel titulo = new JLabel("Gerenciador Musical", JLabel.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton btnArtistas = new JButton("Artistas");
        JButton btnAlbuns = new JButton("Albuns");
        JButton btnMusicas = new JButton("Musicas");

        btnArtistas.addActionListener(e -> {
            CadastroArtistaDialog dialogo = new CadastroArtistaDialog(
                    this, this.artistaController, this.albumController, this.musicaController);
            dialogo.setVisible(true);
        });

        btnAlbuns.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Escolha um artista na tela de Artistas e clique em 'Ver Albuns'.");
        });

        btnMusicas.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Escolha um album na tela de Albuns e clique em 'Ver Musicas'.");
        });

        painelBotoes.add(btnArtistas);
        painelBotoes.add(btnAlbuns);
        painelBotoes.add(btnMusicas);

        this.add(titulo);
        this.add(painelBotoes);
    }
}
