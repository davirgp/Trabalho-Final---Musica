package com.projeto.gerenciadormusical.view.tablemodel;

import com.projeto.gerenciadormusical.model.entities.Musica;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModeloTabelaMusica extends AbstractTableModel {

    private static final String[] COLUNAS = {"Id", "Titulo", "Duracao (min)"};

    private List<Musica> musicas;

    public ModeloTabelaMusica(List<Musica> musicas) {
        this.musicas = musicas;
    }

    public void atualizar(List<Musica> novaLista) {
        this.musicas = novaLista;
        this.fireTableDataChanged();
    }

    public Musica getLinha(int indice) {
        return this.musicas.get(indice);
    }

    @Override
    public int getRowCount() {
        return this.musicas.size();
    }

    @Override
    public int getColumnCount() {
        return COLUNAS.length;
    }

    @Override
    public String getColumnName(int coluna) {
        return COLUNAS[coluna];
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Musica musica = this.musicas.get(linha);
        return switch (coluna) {
            case 0 -> musica.getId();
            case 1 -> musica.getTitulo();
            case 2 -> musica.getDuracao();
            default -> null;
        };
    }
}
