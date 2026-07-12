package com.projeto.gerenciadormusical.controller;

import com.projeto.gerenciadormusical.model.dao.IDAOArtista;
import com.projeto.gerenciadormusical.model.entities.Artista;
import com.projeto.gerenciadormusical.model.repository.ArtistaRepositorio;
import com.projeto.gerenciadormusical.model.valid.ValidadorArtista;
import java.util.List;

public class ArtistaController {

    private final ArtistaRepositorio repositorio;
    private final ValidadorArtista validador;
    private final AlbumController albumController;

    public ArtistaController(IDAOArtista dao, AlbumController albumController) {
        this.repositorio = new ArtistaRepositorio(dao);
        this.validador = new ValidadorArtista();
        this.albumController = albumController;
    }

    public void salvar(String nome) throws Exception {
        Artista artista = this.validador.validar(nome);
        this.repositorio.salvar(artista);
    }

    public void atualizar(int id, String nome) throws Exception {
        Artista artista = this.validador.validar(nome);
        this.repositorio.atualizar(id, artista);
    }

    public void excluir(int id) throws Exception {
        this.albumController.excluirPorArtista(id);
        this.repositorio.excluir(id);
    }

    public Artista buscar(int id) throws Exception {
        Artista artista = this.repositorio.buscar(id);
        if (artista != null) {
            artista.setAlbuns(this.albumController.buscarPorArtista(id));
        }
        return artista;
    }

    public List<Artista> buscarTodos() throws Exception {
        List<Artista> artistas = this.repositorio.buscarTodos();
        for (Artista artista : artistas) {
            artista.setAlbuns(this.albumController.buscarPorArtista(artista.getId()));
        }
        return artistas;
    }
}
