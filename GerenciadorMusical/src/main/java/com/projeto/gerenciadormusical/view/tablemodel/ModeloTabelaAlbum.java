package com.projeto.gerenciadormusical.view.tablemodel;

import com.projeto.gerenciadormusical.model.entities.Album;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModeloTabelaAlbum extends AbstractTableModel {

    private static final String[] COLUNAS = {"Id", "Nome", "Ano", "Qtd. Musicas"};

    private List<Album> albuns;

    public ModeloTabelaAlbum(List<Album> albuns) {
        this.albuns = albuns;
    }

    public void atualizar(List<Album> novaLista) {
        this.albuns = novaLista;
        this.fireTableDataChanged();
    }

    public Album getLinha(int indice) {
        return this.albuns.get(indice);
    }

    @Override
    public int getRowCount() {
        return this.albuns.size();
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
        Album album = this.albuns.get(linha);
        return switch (coluna) {
            case 0 -> album.getId();
            case 1 -> album.getNome();
            case 2 -> album.getAnoLancamento();
            case 3 -> album.getMusicas().size();
            default -> null;
        };
    }
}
