package com.manoelcampos.retornoboleto;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Leitura de retorno no formato do Bradesco
 * usando Template Method.
 */
public class LeituraRetornoBancoBradesco extends LeituraRetornoTemplate {

    @Override
    protected Boleto montarBoleto(String linha) {
        String[] v = linha.split(";");

        Boleto b = new Boleto();
        b.setId(Integer.parseInt(v[0]));
        b.setCodBanco(v[1]);
        b.setAgencia(v[2]);
        b.setContaBancaria(v[3]);
        b.setDataVencimento(LocalDate.parse(v[4], FORMATO_DATA));
        b.setDataPagamento(LocalDateTime.parse(v[5], FORMATO_DATA_HORA));
        b.setCpfCliente(v[6]);
        b.setValor(Double.parseDouble(v[7]));
        b.setMulta(Double.parseDouble(v[8]));
        b.setJuros(Double.parseDouble(v[9]));

        return b;
    }
}
