package com.projeto.gerenciadormusical.controller;

import com.projeto.gerenciadormusical.model.dao.IDAOMusica;
import com.projeto.gerenciadormusical.model.entities.Musica;
import com.projeto.gerenciadormusical.model.repository.MusicaRepositorio;
import com.projeto.gerenciadormusical.model.valid.ValidadorMusica;
import java.util.List;

public class MusicaController {

    private final MusicaRepositorio repositorio;
    private final ValidadorMusica validador;

    public MusicaController(IDAOMusica dao) {
        this.repositorio = new MusicaRepositorio(dao);
        this.validador = new ValidadorMusica();
    }

    public void salvar(String titulo, String duracaoTexto, int idAlbum) throws Exception {
        Musica musica = this.validador.validar(titulo, duracaoTexto);
        musica.setIdAlbum(idAlbum);
        this.repositorio.salvar(musica);
    }

    public void atualizar(int id, String titulo, String duracaoTexto, int idAlbum) throws Exception {
        Musica musica = this.validador.validar(titulo, duracaoTexto);
        musica.setIdAlbum(idAlbum);
        this.repositorio.atualizar(id, musica);
    }

    public void excluir(int id) throws Exception {
        this.repositorio.excluir(id);
    }

    public void excluirPorAlbum(int idAlbum) throws Exception {
        this.repositorio.excluirPorAlbum(idAlbum);
    }

    public Musica buscar(int id) throws Exception {
        return this.repositorio.buscar(id);
    }

    public List<Musica> buscarTodas() throws Exception {
        return this.repositorio.buscarTodas();
    }

    public List<Musica> buscarPorAlbum(int idAlbum) throws Exception {
        return this.repositorio.buscarPorAlbum(idAlbum);
    }
}
