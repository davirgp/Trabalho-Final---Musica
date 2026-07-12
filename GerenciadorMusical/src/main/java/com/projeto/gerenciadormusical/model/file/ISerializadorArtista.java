package com.projeto.gerenciadormusical.model.file;

import com.projeto.gerenciadormusical.model.entities.Artista;
import java.util.List;

public interface ISerializadorArtista {
    String paraTexto(List<Artista> artistas) throws Exception;

    List<Artista> paraLista(String conteudo) throws Exception;
}
