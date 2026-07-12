package com.projeto.gerenciadormusical.model.valid;

import com.projeto.gerenciadormusical.model.entities.Artista;
import com.projeto.gerenciadormusical.model.exceptions.ArtistaException;

public class ValidadorArtista {

    public Artista validar(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new ArtistaException("O campo 'nome' nao pode ficar vazio.");
        }
        return new Artista(nome.trim());
    }
}
