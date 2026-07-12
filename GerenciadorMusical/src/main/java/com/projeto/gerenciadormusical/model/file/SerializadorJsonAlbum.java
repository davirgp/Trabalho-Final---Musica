package com.projeto.gerenciadormusical.model.file;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.projeto.gerenciadormusical.model.entities.Album;
import java.util.ArrayList;
import java.util.List;

public class SerializadorJsonAlbum implements ISerializadorAlbum {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String paraTexto(List<Album> albuns) throws Exception {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(albuns);
    }

    @Override
    public List<Album> paraLista(String conteudo) throws Exception {
        if (conteudo == null || conteudo.isBlank()) {
            return new ArrayList<>();
        }
        return mapper.readValue(conteudo, new TypeReference<List<Album>>() {});
    }
}
