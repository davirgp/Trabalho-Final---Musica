package com.projeto.gerenciadormusical.model.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa um album, que contem uma lista de musicas (composicao).
 * Atributos exigidos pelo enunciado: nome, ano de lancamento e a lista de musicas.
 * O campo "id" e "idArtista" sao detalhes internos de persistencia.
 */
public class Album {

    private int id;
    private String nome;
    private int anoLancamento;
    private int idArtista;
    private List<Musica> musicas;

    public Album() {
        this.id = 0;
        this.nome = "";
        this.anoLancamento = 0;
        this.idArtista = 0;
        this.musicas = new ArrayList<>();
    }

    public Album(String nome, int anoLancamento) {
        this.id = 0;
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.idArtista = 0;
        this.musicas = new ArrayList<>();
    }

    public Album(int id, String nome, int anoLancamento, int idArtista) {
        this.id = id;
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.idArtista = idArtista;
        this.musicas = new ArrayList<>();
    }

    public Album(Album outro) {
        this.id = outro.getId();
        this.nome = outro.getNome();
        this.anoLancamento = outro.getAnoLancamento();
        this.idArtista = outro.getIdArtista();
        this.musicas = new ArrayList<>(outro.getMusicas());
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoLancamento() {
        return this.anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public int getIdArtista() {
        return this.idArtista;
    }

    public void setIdArtista(int idArtista) {
        this.idArtista = idArtista;
    }

    public List<Musica> getMusicas() {
        return this.musicas;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = musicas;
    }

    /** Adiciona uma musica a lista do album. */
    public void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    /** Remove uma musica da lista do album. */
    public void removerMusica(Musica musica) {
        this.musicas.remove(musica);
    }

    /** Procura uma musica do album pelo titulo (ignora maiusculas/minusculas). */
    public Musica buscarMusicaPorTitulo(String titulo) {
        for (Musica musica : this.musicas) {
            if (musica.getTitulo().equalsIgnoreCase(titulo)) {
                return musica;
            }
        }
        return null;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Album)) {
            return false;
        }
        Album outro = (Album) obj;
        return this.id == outro.id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Album ---\n");
        sb.append("Id: ").append(this.id).append("\n");
        sb.append("Nome: ").append(this.nome).append("\n");
        sb.append("Ano de Lancamento: ").append(this.anoLancamento).append("\n");
        sb.append("Qtd. Musicas: ").append(this.musicas.size()).append("\n");
        return sb.toString();
    }
}
