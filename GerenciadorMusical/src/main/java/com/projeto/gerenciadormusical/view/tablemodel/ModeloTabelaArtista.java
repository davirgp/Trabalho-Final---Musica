package com.projeto.gerenciadormusical.view.tablemodel;

import com.projeto.gerenciadormusical.model.entities.Artista;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModeloTabelaArtista extends AbstractTableModel {

    private static final String[] COLUNAS = {"Id", "Nome", "Qtd. Albuns"};

    private List<Artista> artistas;

    public ModeloTabelaArtista(List<Artista> artistas) {
        this.artistas = artistas;
    }

    public void atualizar(List<Artista> novaLista) {
        this.artistas = novaLista;
        this.fireTableDataChanged();
    }

    public Artista getLinha(int indice) {
        return this.artistas.get(indice);
    }

    @Override
    public int getRowCount() {
        return this.artistas.size();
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
        Artista artista = this.artistas.get(linha);
        return switch (coluna) {
            case 0 -> artista.getId();
            case 1 -> artista.getNome();
            case 2 -> artista.getAlbuns().size();
            default -> null;
        };
    }
}
