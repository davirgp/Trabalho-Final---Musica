package com.projeto.gerenciadormusical.model.dao;

import com.projeto.gerenciadormusical.model.entities.Musica;
import com.projeto.gerenciadormusical.model.exceptions.RegistroNaoEncontradoException;
import com.projeto.gerenciadormusical.model.file.ISerializadorMusica;
import com.projeto.gerenciadormusical.model.file.PersistenciaArquivo;
import java.util.List;

/**
 * Implementacao do IDAOMusica que persiste em arquivo (JSON, via Serializador).
 * A troca entre "salvar em arquivo" e "salvar em banco" e transparente para
 * quem usa IDAOMusica, gracas a Inversao de Dependencia.
 */
public class MusicaDAOArquivo implements IDAOMusica {

    private final ISerializadorMusica serializador;
    private final PersistenciaArquivo persistencia;
    private final String caminhoArquivo;

    public MusicaDAOArquivo(ISerializadorMusica serializador, String caminhoArquivo) {
        this.serializador = serializador;
        this.persistencia = new PersistenciaArquivo();
        this.caminhoArquivo = caminhoArquivo;
    }

    private void gravar(List<Musica> musicas) throws Exception {
        String conteudo = serializador.paraTexto(musicas);
        persistencia.salvar(conteudo, caminhoArquivo);
    }

    private int proximoId(List<Musica> musicas) {
        int maior = 0;
        for (Musica m : musicas) {
            if (m.getId() > maior) {
                maior = m.getId();
            }
        }
        return maior + 1;
    }

    @Override
    public void salvar(Musica musica) throws Exception {
        List<Musica> musicas = this.buscarTodas();
        musica.setId(this.proximoId(musicas));
        musicas.add(musica);
        this.gravar(musicas);
    }

    @Override
    public void atualizar(int id, Musica musica) throws Exception {
        List<Musica> musicas = this.buscarTodas();
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getId() == id) {
                musica.setId(id);
                musicas.set(i, musica);
                this.gravar(musicas);
                return;
            }
        }
        throw new RegistroNaoEncontradoException("Musica nao encontrada para atualizar.");
    }

    @Override
    public void excluir(int id) throws Exception {
        List<Musica> musicas = this.buscarTodas();
        boolean removeu = musicas.removeIf(m -> m.getId() == id);
        if (!removeu) {
            throw new RegistroNaoEncontradoException("Musica nao encontrada para excluir.");
        }
        this.gravar(musicas);
    }

    @Override
    public Musica buscar(int id) throws Exception {
        for (Musica musica : this.buscarTodas()) {
            if (musica.getId() == id) {
                return musica;
            }
        }
        return null;
    }

    @Override
    public List<Musica> buscarTodas() throws Exception {
        String conteudo = persistencia.carregar(caminhoArquivo);
        return serializador.paraLista(conteudo);
    }
}
