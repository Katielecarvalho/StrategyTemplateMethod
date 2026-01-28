package com.manoelcampos.retornoboleto;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * @author Manoel Campos da Silva Filho
 */
public class ProcessadorBoletos {

    private LeituraRetorno leitura;

    public ProcessadorBoletos(LeituraRetorno leitura) {
        this.leitura = leitura;
    }

    public void setLeituraRetorno(LeituraRetorno leitura) {
        this.leitura = leitura;
    }

    public void processar(URI arquivo) {
        System.out.println("Boletos");
        System.out.println("-------------------------------------------------------");
        List<Boleto> boletos = leitura.lerArquivo(arquivo);
        for (Boleto b : boletos) {
            System.out.println(b);
        }
    }
}