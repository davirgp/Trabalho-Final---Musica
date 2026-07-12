package com.projeto.gerenciadormusical.controller;

import com.projeto.gerenciadormusical.model.dao.IDAOAlbum;
import com.projeto.gerenciadormusical.model.entities.Album;
import com.projeto.gerenciadormusical.model.repository.AlbumRepositorio;
import com.projeto.gerenciadormusical.model.valid.ValidadorAlbum;
import java.util.List;

public class AlbumController {

    private final AlbumRepositorio repositorio;
    private final ValidadorAlbum validador;
    private final MusicaController musicaController;

    public AlbumController(IDAOAlbum dao, MusicaController musicaController) {
        this.repositorio = new AlbumRepositorio(dao);
        this.validador = new ValidadorAlbum();
        this.musicaController = musicaController;
    }

    public void salvar(String nome, String anoTexto, int idArtista) throws Exception {
        Album album = this.validador.validar(nome, anoTexto);
        album.setIdArtista(idArtista);
        this.repositorio.salvar(album);
    }

    public void atualizar(int id, String nome, String anoTexto, int idArtista) throws Exception {
        Album album = this.validador.validar(nome, anoTexto);
        album.setIdArtista(idArtista);
        this.repositorio.atualizar(id, album);
    }

    public void excluir(int id) throws Exception {
        this.musicaController.excluirPorAlbum(id);
        this.repositorio.excluir(id);
    }

    public void excluirPorArtista(int idArtista) throws Exception {
        for (Album album : this.buscarPorArtista(idArtista)) {
            this.excluir(album.getId());
        }
    }

    public Album buscar(int id) throws Exception {
        Album album = this.repositorio.buscar(id);
        if (album != null) {
            album.setMusicas(this.musicaController.buscarPorAlbum(id));
        }
        return album;
    }

    public List<Album> buscarTodos() throws Exception {
        List<Album> albuns = this.repositorio.buscarTodos();
        for (Album album : albuns) {
            album.setMusicas(this.musicaController.buscarPorAlbum(album.getId()));
        }
        return albuns;
    }

    public List<Album> buscarPorArtista(int idArtista) throws Exception {
        List<Album> albuns = this.repositorio.buscarPorArtista(idArtista);
        for (Album album : albuns) {
            album.setMusicas(this.musicaController.buscarPorAlbum(album.getId()));
        }
        return albuns;
    }
}
