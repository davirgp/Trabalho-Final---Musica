package com.projeto.gerenciadormusical.model.file;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.projeto.gerenciadormusical.model.entities.Musica;
import java.util.ArrayList;
import java.util.List;

public class SerializadorJsonMusica implements ISerializadorMusica {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String paraTexto(List<Musica> musicas) throws Exception {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(musicas);
    }

    @Override
    public List<Musica> paraLista(String conteudo) throws Exception {
        if (conteudo == null || conteudo.isBlank()) {
            return new ArrayList<>();
        }
        return mapper.readValue(conteudo, new TypeReference<List<Musica>>() {});
    }
}
