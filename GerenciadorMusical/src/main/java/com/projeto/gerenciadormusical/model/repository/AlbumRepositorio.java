package com.projeto.gerenciadormusical.model.repository;

import com.projeto.gerenciadormusical.model.dao.IDAOAlbum;
import com.projeto.gerenciadormusical.model.entities.Album;
import java.util.ArrayList;
import java.util.List;

public class AlbumRepositorio {

    private final IDAOAlbum dao;

    public AlbumRepositorio(IDAOAlbum dao) {
        this.dao = dao;
    }

    public void salvar(Album album) throws Exception {
        this.dao.salvar(album);
    }

    public void atualizar(int id, Album album) throws Exception {
        this.dao.atualizar(id, album);
    }

    public void excluir(int id) throws Exception {
        this.dao.excluir(id);
    }

    public void excluirPorArtista(int idArtista) throws Exception {
        for (Album album : this.buscarPorArtista(idArtista)) {
            this.excluir(album.getId());
        }
    }

    public Album buscar(int id) throws Exception {
        return this.dao.buscar(id);
    }

    public List<Album> buscarTodos() throws Exception {
        return this.dao.buscarTodos();
    }

    public List<Album> buscarPorArtista(int idArtista) throws Exception {
        List<Album> resultado = new ArrayList<>();
        for (Album album : this.buscarTodos()) {
            if (album.getIdArtista() == idArtista) {
                resultado.add(album);
            }
        }
        return resultado;
    }
}
