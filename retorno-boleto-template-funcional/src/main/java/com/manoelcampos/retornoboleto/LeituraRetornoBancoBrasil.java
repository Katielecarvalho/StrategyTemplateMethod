package com.manoelcampos.retornoboleto;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Leitura de retorno de boletos no formato do Banco do Brasil
 * usando Strategy.
 */

public class LeituraRetornoBancoBrasil extends LeituraRetornoTemplate {

    @Override
    protected Boleto montarBoleto(String linha) {
        String[] v = linha.split(";");

        Boleto b = new Boleto();
        b.setId(Integer.parseInt(v[0]));
        b.setCodBanco(v[1]);
        b.setDataVencimento(LocalDate.parse(v[2], FORMATO_DATA));
        b.setDataPagamento(LocalDate.parse(v[3], FORMATO_DATA).atTime(0, 0));
        b.setCpfCliente(v[4]);
        b.setValor(Double.parseDouble(v[5]));
        b.setMulta(Double.parseDouble(v[6]));
        b.setJuros(Double.parseDouble(v[7]));

        return b;
    }
}