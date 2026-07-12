package com.projeto.gerenciadormusical.model.file;

import com.projeto.gerenciadormusical.model.entities.Musica;
import java.util.List;

public interface ISerializadorMusica {
    String paraTexto(List<Musica> musicas) throws Exception;

    List<Musica> paraLista(String conteudo) throws Exception;
}
