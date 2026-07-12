package com.projeto.gerenciadormusical.model.repository;

import com.projeto.gerenciadormusical.model.dao.IDAOMusica;
import com.projeto.gerenciadormusical.model.entities.Musica;
import java.util.ArrayList;
import java.util.List;

/**
 * Intermedia o Controller e o DAO. Depende apenas da interface IDAOMusica
 * (Inversao de Dependencia): nao importa se por baixo e arquivo ou banco.
 */
public class MusicaRepositorio {

    private final IDAOMusica dao;

    public MusicaRepositorio(IDAOMusica dao) {
        this.dao = dao;
    }

    public void salvar(Musica musica) throws Exception {
        this.dao.salvar(musica);
    }

    public void atualizar(int id, Musica musica) throws Exception {
        this.dao.atualizar(id, musica);
    }

    public void excluir(int id) throws Exception {
        this.dao.excluir(id);
    }

    public void excluirPorAlbum(int idAlbum) throws Exception {
        for (Musica musica : this.buscarPorAlbum(idAlbum)) {
            this.excluir(musica.getId());
        }
    }

    public Musica buscar(int id) throws Exception {
        return this.dao.buscar(id);
    }

    public List<Musica> buscarTodas() throws Exception {
        return this.dao.buscarTodas();
    }

    public List<Musica> buscarPorAlbum(int idAlbum) throws Exception {
        List<Musica> resultado = new ArrayList<>();
        for (Musica musica : this.buscarTodas()) {
            if (musica.getIdAlbum() == idAlbum) {
                resultado.add(musica);
            }
        }
        return resultado;
    }
}
