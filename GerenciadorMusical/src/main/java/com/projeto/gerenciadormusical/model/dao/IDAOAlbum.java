package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Album;
import java.util.List;

public interface IDAOAlbum {
    void salvar(Album album) throws Exception;

    void atualizar(int id, Album album) throws Exception;

    void excluir(int id) throws Exception;

    Album buscar(int id) throws Exception;

    List<Album> buscarTodos() throws Exception;
}
