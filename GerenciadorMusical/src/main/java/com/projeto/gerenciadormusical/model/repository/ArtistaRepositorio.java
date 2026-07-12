package com.projeto.gerenciadormusical.model.repository;

import com.projeto.gerenciadormusical.model.dao.IDAOArtista;
import com.projeto.gerenciadormusical.model.entities.Artista;
import java.util.List;

public class ArtistaRepositorio {

    private final IDAOArtista dao;

    public ArtistaRepositorio(IDAOArtista dao) {
        this.dao = dao;
    }

    public void salvar(Artista artista) throws Exception {
        this.dao.salvar(artista);
    }

    public void atualizar(int id, Artista artista) throws Exception {
        this.dao.atualizar(id, artista);
    }

    public void excluir(int id) throws Exception {
        this.dao.excluir(id);
    }

    public Artista buscar(int id) throws Exception {
        return this.dao.buscar(id);
    }

    public List<Artista> buscarTodos() throws Exception {
        return this.dao.buscarTodos();
    }
}
