package com.projeto.gerenciadormusical.view;

import com.projeto.gerenciadormusical.controller.AlbumController;
import com.projeto.gerenciadormusical.controller.ArtistaController;
import com.projeto.gerenciadormusical.controller.MusicaController;
import com.projeto.gerenciadormusical.model.entities.Artista;
import com.projeto.gerenciadormusical.view.tablemodel.ModeloTabelaArtista;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

public class CadastroArtistaDialog extends JDialog {

    private final ArtistaController artistaController;
    private final AlbumController albumController;
    private final MusicaController musicaController;

    private JTextField campoNome;
    private JTable tabela;
    private ModeloTabelaArtista modeloTabela;
    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnCancelar;
    private JButton btnVerAlbuns;

    private boolean editando = false;
    private Artista artistaSelecionado;

    public CadastroArtistaDialog(Frame pai, ArtistaController artistaController,
                                  AlbumController albumController, MusicaController musicaController) {
        super(pai, "Cadastro de Artistas", true);
        this.artistaController = artistaController;
        this.albumController = albumController;
        this.musicaController = musicaController;
        this.montarTela();
        this.carregarTabela();
        this.habilitarCampos(false);
    }

    private void montarTela() {
        this.setSize(520, 440);
        this.setLocationRelativeTo(this.getParent());
        this.setLayout(new BorderLayout(8, 8));

        JPanel painelFormulario = new JPanel(new GridLayout(1, 2, 6, 6));
        painelFormulario.add(new JLabel("Nome:"));
        this.campoNome = new JTextField();
        painelFormulario.add(this.campoNome);

        this.modeloTabela = new ModeloTabelaArtista(new ArrayList<>());
        this.tabela = new JTable(this.modeloTabela);
        this.tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tabela.getSelectionModel().addListSelectionListener(e -> this.aoSelecionarLinha());

        this.btnNovo = new JButton("Novo");
        this.btnSalvar = new JButton("Salvar");
        this.btnEditar = new JButton("Editar");
        this.btnExcluir = new JButton("Excluir");
        this.btnCancelar = new JButton("Cancelar");
        this.btnVerAlbuns = new JButton("Ver Albuns");

        this.btnNovo.addActionListener(e -> this.aoClicarNovo());
        this.btnSalvar.addActionListener(e -> this.aoClicarSalvar());
        this.btnEditar.addActionListener(e -> this.aoClicarEditar());
        this.btnExcluir.addActionListener(e -> this.aoClicarExcluir());
        this.btnCancelar.addActionListener(e -> this.aoClicarCancelar());
        this.btnVerAlbuns.addActionListener(e -> this.aoClicarVerAlbuns());
        this.btnVerAlbuns.setEnabled(false);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(this.btnNovo);
        painelBotoes.add(this.btnSalvar);
        painelBotoes.add(this.btnEditar);
        painelBotoes.add(this.btnExcluir);
        painelBotoes.add(this.btnCancelar);
        painelBotoes.add(this.btnVerAlbuns);

        this.add(painelFormulario, BorderLayout.NORTH);
        this.add(new JScrollPane(this.tabela), BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);
    }

    private void carregarTabela() {
        try {
            this.modeloTabela.atualizar(this.artistaController.buscarTodos());
        } catch (Exception e) {
            this.mostrarErro(e);
        }
    }

    private void aoSelecionarLinha() {
        int linha = this.tabela.getSelectedRow();
        if (linha >= 0) {
            this.artistaSelecionado = this.modeloTabela.getLinha(linha);
            this.btnEditar.setEnabled(true);
            this.btnExcluir.setEnabled(true);
            this.btnVerAlbuns.setEnabled(true);
        }
    }

    private void aoClicarNovo() {
        this.limparCampos();
        this.editando = false;
        this.artistaSelecionado = null;
        this.habilitarCampos(true);
    }

    private void aoClicarEditar() {
        if (this.artistaSelecionado == null) {
            return;
        }
        this.campoNome.setText(this.artistaSelecionado.getNome());
        this.editando = true;
        this.habilitarCampos(true);
    }

    private void aoClicarSalvar() {
        try {
            String nome = this.campoNome.getText();
            if (this.editando && this.artistaSelecionado != null) {
                this.artistaController.atualizar(this.artistaSelecionado.getId(), nome);
            } else {
                this.artistaController.salvar(nome);
            }
            this.carregarTabela();
            this.limparCampos();
            this.habilitarCampos(false);
        } catch (Exception e) {
            this.mostrarErro(e);
        }
    }

    private void aoClicarExcluir() {
        if (this.artistaSelecionado == null) {
            return;
        }
        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Excluir o artista selecionado, seus albuns e musicas?",
                "Confirmar exclusao", JOptionPane.YES_NO_OPTION);
        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            this.artistaController.excluir(this.artistaSelecionado.getId());
            this.carregarTabela();
            this.limparCampos();
            this.artistaSelecionado = null;
            this.habilitarCampos(false);
        } catch (Exception e) {
            this.mostrarErro(e);
        }
    }

    private void aoClicarCancelar() {
        this.limparCampos();
        this.editando = false;
        this.habilitarCampos(false);
    }

    private void aoClicarVerAlbuns() {
        if (this.artistaSelecionado == null) {
            return;
        }
        CadastroAlbumDialog dialogo = new CadastroAlbumDialog(
                (Frame) this.getParent(), this.albumController, this.musicaController,
                this.artistaSelecionado.getId(), this.artistaSelecionado.getNome());
        dialogo.setVisible(true);
        this.carregarTabela();
    }

    private void limparCampos() {
        this.campoNome.setText("");
    }

    private void habilitarCampos(boolean habilitado) {
        this.campoNome.setEnabled(habilitado);
        this.btnSalvar.setEnabled(habilitado);
        this.btnCancelar.setEnabled(habilitado);
        this.btnNovo.setEnabled(!habilitado);
        this.btnEditar.setEnabled(false);
        this.btnExcluir.setEnabled(false);
        this.btnVerAlbuns.setEnabled(false);
    }

    private void mostrarErro(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
