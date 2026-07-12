package com.projeto.gerenciadormusical.view;

import com.projeto.gerenciadormusical.controller.AlbumController;
import com.projeto.gerenciadormusical.controller.MusicaController;
import com.projeto.gerenciadormusical.model.entities.Album;
import com.projeto.gerenciadormusical.view.tablemodel.ModeloTabelaAlbum;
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

public class CadastroAlbumDialog extends JDialog {

    private final AlbumController albumController;
    private final MusicaController musicaController;
    private final int idArtista;
    private final String nomeArtista;

    private JTextField campoNome;
    private JTextField campoAno;
    private JTable tabela;
    private ModeloTabelaAlbum modeloTabela;
    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnCancelar;
    private JButton btnVerMusicas;

    private boolean editando = false;
    private Album albumSelecionado;

    public CadastroAlbumDialog(Frame pai, AlbumController albumController, MusicaController musicaController,
                                int idArtista, String nomeArtista) {
        super(pai, "Albuns - " + nomeArtista, true);
        this.albumController = albumController;
        this.musicaController = musicaController;
        this.idArtista = idArtista;
        this.nomeArtista = nomeArtista;
        this.montarTela();
        this.carregarTabela();
        this.habilitarCampos(false);
    }

    private void montarTela() {
        this.setSize(520, 440);
        this.setLocationRelativeTo(this.getParent());
        this.setLayout(new BorderLayout(8, 8));

        JPanel painelFormulario = new JPanel(new GridLayout(2, 2, 6, 6));
        painelFormulario.add(new JLabel("Nome:"));
        this.campoNome = new JTextField();
        painelFormulario.add(this.campoNome);
        painelFormulario.add(new JLabel("Ano de Lancamento:"));
        this.campoAno = new JTextField();
        painelFormulario.add(this.campoAno);

        this.modeloTabela = new ModeloTabelaAlbum(new ArrayList<>());
        this.tabela = new JTable(this.modeloTabela);
        this.tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tabela.getSelectionModel().addListSelectionListener(e -> this.aoSelecionarLinha());

        this.btnNovo = new JButton("Novo");
        this.btnSalvar = new JButton("Salvar");
        this.btnEditar = new JButton("Editar");
        this.btnExcluir = new JButton("Excluir");
        this.btnCancelar = new JButton("Cancelar");
        this.btnVerMusicas = new JButton("Ver Musicas");

        this.btnNovo.addActionListener(e -> this.aoClicarNovo());
        this.btnSalvar.addActionListener(e -> this.aoClicarSalvar());
        this.btnEditar.addActionListener(e -> this.aoClicarEditar());
        this.btnExcluir.addActionListener(e -> this.aoClicarExcluir());
        this.btnCancelar.addActionListener(e -> this.aoClicarCancelar());
        this.btnVerMusicas.addActionListener(e -> this.aoClicarVerMusicas());
        this.btnVerMusicas.setEnabled(false);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(this.btnNovo);
        painelBotoes.add(this.btnSalvar);
        painelBotoes.add(this.btnEditar);
        painelBotoes.add(this.btnExcluir);
        painelBotoes.add(this.btnCancelar);
        painelBotoes.add(this.btnVerMusicas);

        this.add(painelFormulario, BorderLayout.NORTH);
        this.add(new JScrollPane(this.tabela), BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);
    }

    private void carregarTabela() {
        try {
            this.modeloTabela.atualizar(this.albumController.buscarPorArtista(this.idArtista));
        } catch (Exception e) {
            this.mostrarErro(e);
        }
    }

    private void aoSelecionarLinha() {
        int linha = this.tabela.getSelectedRow();
        if (linha >= 0) {
            this.albumSelecionado = this.modeloTabela.getLinha(linha);
            this.btnEditar.setEnabled(true);
            this.btnExcluir.setEnabled(true);
            this.btnVerMusicas.setEnabled(true);
        }
    }

    private void aoClicarNovo() {
        this.limparCampos();
        this.editando = false;
        this.albumSelecionado = null;
        this.habilitarCampos(true);
    }

    private void aoClicarEditar() {
        if (this.albumSelecionado == null) {
            return;
        }
        this.campoNome.setText(this.albumSelecionado.getNome());
        this.campoAno.setText(String.valueOf(this.albumSelecionado.getAnoLancamento()));
        this.editando = true;
        this.habilitarCampos(true);
    }

    private void aoClicarSalvar() {
        try {
            String nome = this.campoNome.getText();
            String ano = this.campoAno.getText();
            if (this.editando && this.albumSelecionado != null) {
                this.albumController.atualizar(this.albumSelecionado.getId(), nome, ano, this.idArtista);
            } else {
                this.albumController.salvar(nome, ano, this.idArtista);
            }
            this.carregarTabela();
            this.limparCampos();
            this.habilitarCampos(false);
        } catch (Exception e) {
            this.mostrarErro(e);
        }
    }

    private void aoClicarExcluir() {
        if (this.albumSelecionado == null) {
            return;
        }
        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Excluir o album selecionado e todas as suas musicas?",
                "Confirmar exclusao", JOptionPane.YES_NO_OPTION);
        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            this.albumController.excluir(this.albumSelecionado.getId());
            this.carregarTabela();
            this.limparCampos();
            this.albumSelecionado = null;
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

    private void aoClicarVerMusicas() {
        if (this.albumSelecionado == null) {
            return;
        }
        CadastroMusicaDialog dialogo = new CadastroMusicaDialog(
                (Frame) this.getParent(), this.musicaController,
                this.albumSelecionado.getId(), this.albumSelecionado.getNome());
        dialogo.setVisible(true);
        this.carregarTabela();
    }

    private void limparCampos() {
        this.campoNome.setText("");
        this.campoAno.setText("");
    }

    private void habilitarCampos(boolean habilitado) {
        this.campoNome.setEnabled(habilitado);
        this.campoAno.setEnabled(habilitado);
        this.btnSalvar.setEnabled(habilitado);
        this.btnCancelar.setEnabled(habilitado);
        this.btnNovo.setEnabled(!habilitado);
        this.btnEditar.setEnabled(false);
        this.btnExcluir.setEnabled(false);
        this.btnVerMusicas.setEnabled(false);
    }

    private void mostrarErro(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
