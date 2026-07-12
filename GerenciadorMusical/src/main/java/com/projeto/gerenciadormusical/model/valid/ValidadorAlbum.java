package com.projeto.gerenciadormusical.model.valid;

import com.projeto.gerenciadormusical.model.entities.Album;
import com.projeto.gerenciadormusical.model.exceptions.AlbumException;

public class ValidadorAlbum {

    public Album validar(String nome, String anoTexto) {
        if (nome == null || nome.isBlank()) {
            throw new AlbumException("O campo 'nome' nao pode ficar vazio.");
        }
        if (anoTexto == null || anoTexto.isBlank()) {
            throw new AlbumException("O campo 'ano de lancamento' nao pode ficar vazio.");
        }

        int ano;
        try {
            ano = Integer.parseInt(anoTexto.trim());
        } catch (NumberFormatException e) {
            throw new AlbumException("O campo 'ano de lancamento' deve ser um numero inteiro.");
        }
        if (ano < 1900 || ano > 2100) {
            throw new AlbumException("Informe um ano de lancamento valido.");
        }

        return new Album(nome.trim(), ano);
    }
}
