import com.manoelcampos.retornoboleto.LeituraRetorno;
import com.manoelcampos.retornoboleto.LeituraRetornoBancoBradesco;
import com.manoelcampos.retornoboleto.LeituraRetornoBancoBrasil;
import com.manoelcampos.retornoboleto.ProcessadorBoletos;

import java.net.URI;

/**
 * Executa a aplicação para ler um arquivo de
 * retorno de boleto e imprimir no terminal.
 * @author manoelcampos
 */
public class Principal {
    public static void main(String[] args) throws Exception {

        ProcessadorBoletos processador =
                new ProcessadorBoletos(new LeituraRetornoBancoBrasil());

        URI bb = Principal.class.getResource("/banco-brasil-1.csv").toURI();
        processador.processar(bb);

        System.out.println("\n---------------------------------\n");

        processador.setLeituraRetorno(new LeituraRetornoBancoBradesco());
        URI bradesco = Principal.class.getResource("/bradesco-1.csv").toURI();
        processador.processar(bradesco);
    }
}