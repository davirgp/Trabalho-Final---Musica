package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Album;
import com.projeto.gerenciadormusical.model.exceptions.RegistroNaoEncontradoException;
import com.projeto.gerenciadormusical.model.file.ISerializadorAlbum;
import com.projeto.gerenciadormusical.model.file.PersistenciaArquivo;
import java.util.List;

public class AlbumDAOArquivo implements IDAOAlbum {

    private final ISerializadorAlbum serializador;
    private final PersistenciaArquivo persistencia;
    private final String caminhoArquivo;

    public AlbumDAOArquivo(ISerializadorAlbum serializador, String caminhoArquivo) {
        this.serializador = serializador;
        this.persistencia = new PersistenciaArquivo();
        this.caminhoArquivo = caminhoArquivo;
    }

    private void gravar(List<Album> albuns) throws Exception {
        String conteudo = serializador.paraTexto(albuns);
        persistencia.salvar(conteudo, caminhoArquivo);
    }

    private int proximoId(List<Album> albuns) {
        int maior = 0;
        for (Album a : albuns) {
            if (a.getId() > maior) {
                maior = a.getId();
            }
        }
        return maior + 1;
    }

    @Override
    public void salvar(Album album) throws Exception {
        List<Album> albuns = this.buscarTodos();
        album.setId(this.proximoId(albuns));
        albuns.add(album);
        this.gravar(albuns);
    }

    @Override
    public void atualizar(int id, Album album) throws Exception {
        List<Album> albuns = this.buscarTodos();
        for (int i = 0; i < albuns.size(); i++) {
            if (albuns.get(i).getId() == id) {
                album.setId(id);
                albuns.set(i, album);
                this.gravar(albuns);
                return;
            }
        }
        throw new RegistroNaoEncontradoException("Album nao encontrado para atualizar.");
    }

    @Override
    public void excluir(int id) throws Exception {
        List<Album> albuns = this.buscarTodos();
        boolean removeu = albuns.removeIf(a -> a.getId() == id);
        if (!removeu) {
            throw new RegistroNaoEncontradoException("Album nao encontrado para excluir.");
        }
        this.gravar(albuns);
    }

    @Override
    public Album buscar(int id) throws Exception {
        for (Album album : this.buscarTodos()) {
            if (album.getId() == id) {
                return album;
            }
        }
        return null;
    }

    @Override
    public List<Album> buscarTodos() throws Exception {
        String conteudo = persistencia.carregar(caminhoArquivo);
        return serializador.paraLista(conteudo);
    }
}
