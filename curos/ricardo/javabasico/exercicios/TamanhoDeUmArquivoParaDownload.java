package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class TamanhoDeUmArquivoParaDownload {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o tamanho do arquivo para download (em MB) e a velocidade de um link de Internet (em Mbps): ");
        double tamanhoArquivo = scan.nextDouble();
        double velocidade = scan.nextDouble();
        double tempoDeDownload = tamanhoArquivo / velocidade;

        System.out.println("O arquivo sera baixando em aproximadament: " + tempoDeDownload + " (em minutos)");


    }
}
