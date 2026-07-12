package com.projeto.gerenciadormusical.model.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa um artista, que contem uma lista de albuns (composicao).
 * Atributos exigidos pelo enunciado: nome e a lista de albuns.
 * O campo "id" e um detalhe interno de persistencia.
 */
public class Artista {

    private int id;
    private String nome;
    private List<Album> albuns;

    public Artista() {
        this.id = 0;
        this.nome = "";
        this.albuns = new ArrayList<>();
    }

    public Artista(String nome) {
        this.id = 0;
        this.nome = nome;
        this.albuns = new ArrayList<>();
    }

    public Artista(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.albuns = new ArrayList<>();
    }

    public Artista(Artista outro) {
        this.id = outro.getId();
        this.nome = outro.getNome();
        this.albuns = new ArrayList<>(outro.getAlbuns());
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

    public List<Album> getAlbuns() {
        return this.albuns;
    }

    public void setAlbuns(List<Album> albuns) {
        this.albuns = albuns;
    }

    /** Adiciona um album a lista do artista. */
    public void adicionarAlbum(Album album) {
        this.albuns.add(album);
    }

    /** Remove um album da lista do artista. */
    public void removerAlbum(Album album) {
        this.albuns.remove(album);
    }

    /** Procura um album do artista pelo nome (ignora maiusculas/minusculas). */
    public Album buscarAlbumPorNome(String nome) {
        for (Album album : this.albuns) {
            if (album.getNome().equalsIgnoreCase(nome)) {
                return album;
            }
        }
        return null;
    }

    /** Procura, em todos os albuns do artista, uma musica pelo titulo. */
    public Musica buscarMusicaPorTitulo(String titulo) {
        for (Album album : this.albuns) {
            Musica encontrada = album.buscarMusicaPorTitulo(titulo);
            if (encontrada != null) {
                return encontrada;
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
        if (!(obj instanceof Artista)) {
            return false;
        }
        Artista outro = (Artista) obj;
        return this.id == outro.id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Artista ---\n");
        sb.append("Id: ").append(this.id).append("\n");
        sb.append("Nome: ").append(this.nome).append("\n");
        sb.append("Qtd. Albuns: ").append(this.albuns.size()).append("\n");
        return sb.toString();
    }
}
