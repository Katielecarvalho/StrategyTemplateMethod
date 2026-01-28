package com.manoelcampos.retornoboleto;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe base que implementa o Template Method
 * para leitura de arquivos de retorno.
 */
public abstract class LeituraRetornoTemplate implements LeituraRetorno {

    @Override
    public final List<Boleto> lerArquivo(URI caminhoArquivo) {
        try {
            List<String> linhas = Files.readAllLines(Paths.get(caminhoArquivo));
            List<Boleto> boletos = new ArrayList<>();

            for (String linha : linhas) {
                // CORREÇÃO PARA JAVA 8
                if (linha != null && !linha.trim().isEmpty()) {
                    boletos.add(montarBoleto(linha));
                }
            }

            return boletos;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Método que será implementado pelas subclasses
     * (Banco do Brasil, Bradesco, etc).
     */
    protected abstract Boleto montarBoleto(String linha);
}

