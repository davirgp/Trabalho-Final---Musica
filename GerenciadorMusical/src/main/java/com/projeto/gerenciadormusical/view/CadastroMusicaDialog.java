package com.projeto.gerenciadormusical.view;

import com.projeto.gerenciadormusical.controller.MusicaController;
import com.projeto.gerenciadormusical.model.entities.Musica;
import com.projeto.gerenciadormusical.view.tablemodel.ModeloTabelaMusica;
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

/**
 * Tela de cadastro de Musicas de um Album especifico.
 * Interface simples: campos + tabela (Abstract Table Model) + botoes.
 */
public class CadastroMusicaDialog extends JDialog {

    private final MusicaController musicaController;
    private final int idAlbum;
    private final String nomeAlbum;

    private JTextField campoTitulo;
    private JTextField campoDuracao;
    private JTable tabela;
    private ModeloTabelaMusica modeloTabela;
    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnCancelar;

    private boolean editando = false;
    private Musica musicaSelecionada;

    public CadastroMusicaDialog(Frame pai, MusicaController musicaController, int idAlbum, String nomeAlbum) {
        super(pai, "Musicas - " + nomeAlbum, true);
        this.musicaController = musicaController;
        this.idAlbum = idAlbum;
        this.nomeAlbum = nomeAlbum;
        this.montarTela();
        this.carregarTabela();
        this.habilitarCampos(false);
    }

    private void montarTela() {
        this.setSize(480, 420);
        this.setLocationRelativeTo(this.getParent());
        this.setLayout(new BorderLayout(8, 8));

        JPanel painelFormulario = new JPanel(new GridLayout(2, 2, 6, 6));
        painelFormulario.add(new JLabel("Titulo:"));
        this.campoTitulo = new JTextField();
        painelFormulario.add(this.campoTitulo);
        painelFormulario.add(new JLabel("Duracao (min):"));
        this.campoDuracao = new JTextField();
        painelFormulario.add(this.campoDuracao);

        this.modeloTabela = new ModeloTabelaMusica(new ArrayList<>());
        this.tabela = new JTable(this.modeloTabela);
        this.tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tabela.getSelectionModel().addListSelectionListener(e -> this.aoSelecionarLinha());

        this.btnNovo = new JButton("Novo");
        this.btnSalvar = new JButton("Salvar");
        this.btnEditar = new JButton("Editar");
        this.btnExcluir = new JButton("Excluir");
        this.btnCancelar = new JButton("Cancelar");

        this.btnNovo.addActionListener(e -> this.aoClicarNovo());
        this.btnSalvar.addActionListener(e -> this.aoClicarSalvar());
        this.btnEditar.addActionListener(e -> this.aoClicarEditar());
        this.btnExcluir.addActionListener(e -> this.aoClicarExcluir());
        this.btnCancelar.addActionListener(e -> this.aoClicarCancelar());

        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(this.btnNovo);
        painelBotoes.add(this.btnSalvar);
        painelBotoes.add(this.btnEditar);
        painelBotoes.add(this.btnExcluir);
        painelBotoes.add(this.btnCancelar);

        this.add(painelFormulario, BorderLayout.NORTH);
        this.add(new JScrollPane(this.tabela), BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);
    }

    private void carregarTabela() {
        try {
            this.modeloTabela.atualizar(this.musicaController.buscarPorAlbum(this.idAlbum));
        } catch (Exception e) {
            this.mostrarErro(e);
        }
    }

    private void aoSelecionarLinha() {
        int linha = this.tabela.getSelectedRow();
        if (linha >= 0) {
            this.musicaSelecionada = this.modeloTabela.getLinha(linha);
            this.btnEditar.setEnabled(true);
            this.btnExcluir.setEnabled(true);
        }
    }

    private void aoClicarNovo() {
        this.limparCampos();
        this.editando = false;
        this.musicaSelecionada = null;
        this.habilitarCampos(true);
    }

    private void aoClicarEditar() {
        if (this.musicaSelecionada == null) {
            return;
        }
        this.campoTitulo.setText(this.musicaSelecionada.getTitulo());
        this.campoDuracao.setText(String.valueOf(this.musicaSelecionada.getDuracao()));
        this.editando = true;
        this.habilitarCampos(true);
    }

    private void aoClicarSalvar() {
        try {
            String titulo = this.campoTitulo.getText();
            String duracao = this.campoDuracao.getText();
            if (this.editando && this.musicaSelecionada != null) {
                this.musicaController.atualizar(this.musicaSelecionada.getId(), titulo, duracao, this.idAlbum);
            } else {
                this.musicaController.salvar(titulo, duracao, this.idAlbum);
            }
            this.carregarTabela();
            this.limparCampos();
            this.habilitarCampos(false);
        } catch (Exception e) {
            this.mostrarErro(e);
        }
    }

    private void aoClicarExcluir() {
        if (this.musicaSelecionada == null) {
            return;
        }
        int confirmacao = JOptionPane.showConfirmDialog(this, "Excluir a musica selecionada?",
                "Confirmar exclusao", JOptionPane.YES_NO_OPTION);
        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            this.musicaController.excluir(this.musicaSelecionada.getId());
            this.carregarTabela();
            this.limparCampos();
            this.musicaSelecionada = null;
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

    private void limparCampos() {
        this.campoTitulo.setText("");
        this.campoDuracao.setText("");
    }

    private void habilitarCampos(boolean habilitado) {
        this.campoTitulo.setEnabled(habilitado);
        this.campoDuracao.setEnabled(habilitado);
        this.btnSalvar.setEnabled(habilitado);
        this.btnCancelar.setEnabled(habilitado);
        this.btnNovo.setEnabled(!habilitado);
        this.btnEditar.setEnabled(false);
        this.btnExcluir.setEnabled(false);
    }

    private void mostrarErro(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
