package com.projeto.gerenciadormusical.model.file;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Responsavel apenas por ler e escrever texto bruto em disco.
 * Nao sabe nada sobre o formato (JSON/XML/CSV) nem sobre as entidades:
 * essa responsabilidade fica com o Serializador correspondente.
 */
public class PersistenciaArquivo {

    public void salvar(String conteudo, String caminhoArquivo) throws IOException {
        try (FileWriter arquivo = new FileWriter(caminhoArquivo, StandardCharsets.UTF_8);
             PrintWriter escritor = new PrintWriter(arquivo)) {
            escritor.print(conteudo);
        }
    }

    public String carregar(String caminhoArquivo) throws IOException {
        File file = new File(caminhoArquivo);
        if (!file.exists()) {
            return "";
        }
        StringBuilder conteudo = new StringBuilder();
        try (Scanner leitor = new Scanner(file, StandardCharsets.UTF_8)) {
            leitor.useDelimiter("\\Z");
            while (leitor.hasNext()) {
                conteudo.append(leitor.next());
            }
        }
        return conteudo.toString();
    }
}
