package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Artista;
import com.projeto.gerenciadormusical.model.exceptions.RegistroNaoEncontradoException;
import com.projeto.gerenciadormusical.model.file.ISerializadorArtista;
import com.projeto.gerenciadormusical.model.file.PersistenciaArquivo;
import java.util.List;

public class ArtistaDAOArquivo implements IDAOArtista {

    private final ISerializadorArtista serializador;
    private final PersistenciaArquivo persistencia;
    private final String caminhoArquivo;

    public ArtistaDAOArquivo(ISerializadorArtista serializador, String caminhoArquivo) {
        this.serializador = serializador;
        this.persistencia = new PersistenciaArquivo();
        this.caminhoArquivo = caminhoArquivo;
    }

    private void gravar(List<Artista> artistas) throws Exception {
        String conteudo = serializador.paraTexto(artistas);
        persistencia.salvar(conteudo, caminhoArquivo);
    }

    private int proximoId(List<Artista> artistas) {
        int maior = 0;
        for (Artista a : artistas) {
            if (a.getId() > maior) {
                maior = a.getId();
            }
        }
        return maior + 1;
    }

    @Override
    public void salvar(Artista artista) throws Exception {
        List<Artista> artistas = this.buscarTodos();
        artista.setId(this.proximoId(artistas));
        artistas.add(artista);
        this.gravar(artistas);
    }

    @Override
    public void atualizar(int id, Artista artista) throws Exception {
        List<Artista> artistas = this.buscarTodos();
        for (int i = 0; i < artistas.size(); i++) {
            if (artistas.get(i).getId() == id) {
                artista.setId(id);
                artistas.set(i, artista);
                this.gravar(artistas);
                return;
            }
        }
        throw new RegistroNaoEncontradoException("Artista nao encontrado para atualizar.");
    }

    @Override
    public void excluir(int id) throws Exception {
        List<Artista> artistas = this.buscarTodos();
        boolean removeu = artistas.removeIf(a -> a.getId() == id);
        if (!removeu) {
            throw new RegistroNaoEncontradoException("Artista nao encontrado para excluir.");
        }
        this.gravar(artistas);
    }

    @Override
    public Artista buscar(int id) throws Exception {
        for (Artista artista : this.buscarTodos()) {
            if (artista.getId() == id) {
                return artista;
            }
        }
        return null;
    }

    @Override
    public List<Artista> buscarTodos() throws Exception {
        String conteudo = persistencia.carregar(caminhoArquivo);
        return serializador.paraLista(conteudo);
    }
}
