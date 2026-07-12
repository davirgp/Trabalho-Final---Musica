package com.projeto.gerenciadormusical.model.file;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.projeto.gerenciadormusical.model.entities.Artista;
import java.util.ArrayList;
import java.util.List;

public class SerializadorJsonArtista implements ISerializadorArtista {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String paraTexto(List<Artista> artistas) throws Exception {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(artistas);
    }

    @Override
    public List<Artista> paraLista(String conteudo) throws Exception {
        if (conteudo == null || conteudo.isBlank()) {
            return new ArrayList<>();
        }
        return mapper.readValue(conteudo, new TypeReference<List<Artista>>() {});
    }
}
