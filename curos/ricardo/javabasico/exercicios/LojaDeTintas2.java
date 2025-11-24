package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class LojaDeTintas2 {
    public static void main(String[] args) {
        double COBERTURA_POR_LITRO = 6;
        double CAPACIDADE_LATA = 18;
        double PRECO_LATA = 80;
        double CAPACIDADE_GALAO = 3.6;
        double PRECO_GALAO = 25;
        double FOLGA = 1.1;

        Scanner scan = new Scanner(System.in);
        System.out.print("Diite o tamanho em metros quadrados da área a ser pintada (m²): ");
        double areaPintar = scan.nextDouble();
        double litrosNecesarios = (areaPintar / COBERTURA_POR_LITRO) * FOLGA;
        double latas18L = litrosNecesarios / CAPACIDADE_LATA;
        double precoLatas = latas18L * PRECO_LATA;
        double goloes3L6 = litrosNecesarios / CAPACIDADE_GALAO;
        double precoGaloes = goloes3L6 * PRECO_GALAO;

        double latasMisturadas = litrosNecesarios / CAPACIDADE_LATA;
        double sobraLitos = litrosNecesarios - (latasMisturadas * CAPACIDADE_LATA);
        double galoesMisturados = sobraLitos / CAPACIDADE_GALAO;
        double precoMistura = (latasMisturadas * PRECO_LATA) * (galoesMisturados * PRECO_GALAO);

        // 4. Saída de Dados
        System.out.println("--- Resultados da Compra de Tinta ---");
        System.out.println("Área a ser pintada: " + areaPintar + " m²");
        System.out.println("Litros de tinta necessários (com 10% de folga): "+  litrosNecesarios +" L");

        System.out.println("-------------------------------------");
        System.out.println("OPÇÃO 1: APENAS LATAS DE 18L");
        System.out.println("Quantidade: " + latas18L + " lata(s)");
        System.out.println("Preço Total: R$ " + precoLatas);

        System.out.println("-------------------------------------");
        System.out.println("OPÇÃO 2: APENAS GALÕES DE 3,6L");
        System.out.println("Quantidade: " + goloes3L6 + " galão(ões)");
        System.out.println("Preço Total: R$ " + precoGaloes);

        System.out.println("-------------------------------------");
        System.out.println("OPÇÃO 3: MISTURA (MENOR PREÇO)");
        System.out.println("Quantidade: " + latasMisturadas +" lata(s) e "+ galoesMisturados + " galão(ões)");
        System.out.println("Preço Total: R$ " + precoMistura);

    }
}
