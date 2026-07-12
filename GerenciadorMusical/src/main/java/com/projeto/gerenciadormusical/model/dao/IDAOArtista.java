package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Artista;
import java.util.List;

public interface IDAOArtista {
    void salvar(Artista artista) throws Exception;

    void atualizar(int id, Artista artista) throws Exception;

    void excluir(int id) throws Exception;

    Artista buscar(int id) throws Exception;

    List<Artista> buscarTodos() throws Exception;
}
