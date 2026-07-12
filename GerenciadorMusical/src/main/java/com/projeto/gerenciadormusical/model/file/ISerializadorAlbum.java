package com.projeto.gerenciadormusical.model.file;

import com.projeto.gerenciadormusical.model.entities.Album;
import java.util.List;

public interface ISerializadorAlbum {
    String paraTexto(List<Album> albuns) throws Exception;

    List<Album> paraLista(String conteudo) throws Exception;
}
