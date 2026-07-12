package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Musica;
import java.util.List;

public interface IDAOMusica {
    void salvar(Musica musica) throws Exception;

    void atualizar(int id, Musica musica) throws Exception;

    void excluir(int id) throws Exception;

    Musica buscar(int id) throws Exception;

    List<Musica> buscarTodas() throws Exception;
}
