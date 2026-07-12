package com.projeto.gerenciadormusical.model.entities;

import java.util.Objects;

/**
 * Representa uma musica dentro de um album.
 * Atributos exigidos pelo enunciado: titulo e duracao.
 * O campo "id" e o campo "idAlbum" sao detalhes internos de persistencia
 * (chave primaria e chave estrangeira), necessarios para localizar,
 * atualizar e remover o registro tanto em arquivo quanto no banco.
 */
public class Musica {

    private int id;
    private String titulo;
    private double duracao;
    private int idAlbum;

    public Musica() {
        this.id = 0;
        this.titulo = "";
        this.duracao = 0.0;
        this.idAlbum = 0;
    }

    public Musica(String titulo, double duracao) {
        this.id = 0;
        this.titulo = titulo;
        this.duracao = duracao;
        this.idAlbum = 0;
    }

    public Musica(int id, String titulo, double duracao, int idAlbum) {
        this.id = id;
        this.titulo = titulo;
        this.duracao = duracao;
        this.idAlbum = idAlbum;
    }

    public Musica(Musica outra) {
        this.id = outra.getId();
        this.titulo = outra.getTitulo();
        this.duracao = outra.getDuracao();
        this.idAlbum = outra.getIdAlbum();
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getDuracao() {
        return this.duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public int getIdAlbum() {
        return this.idAlbum;
    }

    public void setIdAlbum(int idAlbum) {
        this.idAlbum = idAlbum;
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
        if (!(obj instanceof Musica)) {
            return false;
        }
        Musica outra = (Musica) obj;
        return this.id == outra.id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Musica ---\n");
        sb.append("Id: ").append(this.id).append("\n");
        sb.append("Titulo: ").append(this.titulo).append("\n");
        sb.append("Duracao: ").append(this.duracao).append(" min\n");
        return sb.toString();
    }
}
