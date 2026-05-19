package Mecanismo;

import java.io.BufferedReader;
import java.util.ArrayList;

import Dominio.Token;

public class Processamento {
  private ArrayList<Token> tabelaSimbolosPrograma;
  public Processamento() {

  }

  public void prepararTabelaSimbolosPrograma(){
     LeitorDeArquivo leitor = new LeitorDeArquivo();
     String caminho = "C:\\Users\\Emanuelly\\Documents\\MeusProjetos\\analisador-lexico\\ProjetoLexpas\\src\\Temp\\exemplo.pas";
     leitor.carregarArquivoParaLeitor(caminho);
     leitor.importarArquivoParaLeitor();
     
     BufferedReader br = leitor.getLeitor();
     BufferPrimario bfp = new BufferPrimario(br);
     bfp.processarArquivoNoBufferPrimario();
     bfp.imprimirConteudoDoBufferPrimario(true);

     ArrayList<String> bufferPrimario = bfp.getBufferPrimario();
     BufferSecundario bfs = new BufferSecundario(bufferPrimario);
     bfs.ProcessarBufferSecundario();
     bfs.imprimirConteudoBufferSecundario(true);
     this.tabelaSimbolosPrograma = bfs.getBufferSecundario();
  }
  public void imprimirTabelaSimbolosPrograma(){
    System.out.println("### TABELA DE SIMBOLOS DO PROGRAMA ###");
    System.out.printf("%-20s|%-15s\n", "LEXEMA", "TIPO IDENTIFICADOR");
    for (Token token : this.tabelaSimbolosPrograma) {
    System.out.printf("%-20s|%-15s\n", token.getLexema(), token.getTipo());
      
    }
  }
}
