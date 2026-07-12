package com.projeto.gerenciadormusical.model.valid;

import com.projeto.gerenciadormusical.model.entities.Musica;
import com.projeto.gerenciadormusical.model.exceptions.MusicaException;

/**
 * Responsavel por validar os dados vindos da tela antes de virarem um objeto Musica.
 */
public class ValidadorMusica {

    public Musica validar(String titulo, String duracaoTexto) {
        if (titulo == null || titulo.isBlank()) {
            throw new MusicaException("O campo 'titulo' nao pode ficar vazio.");
        }
        if (duracaoTexto == null || duracaoTexto.isBlank()) {
            throw new MusicaException("O campo 'duracao' nao pode ficar vazio.");
        }

        double duracao;
        try {
            duracao = Double.parseDouble(duracaoTexto.replace(",", "."));
        } catch (NumberFormatException e) {
            throw new MusicaException("O campo 'duracao' deve ser um numero (em minutos).");
        }
        if (duracao <= 0) {
            throw new MusicaException("A duracao deve ser maior que zero.");
        }

        return new Musica(titulo.trim(), duracao);
    }
}
