package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class LojaDeTintas {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Diite o tamanho em metros quadrados da área a ser pintada (m²): ");
        double areaPintar = scan.nextDouble();
        double litrosNecessarios = areaPintar * 3;
        double latasCompradas = litrosNecessarios / 18;
        double precoTotal = latasCompradas * 80;
        System.out.println("Área a ser pintada: " + areaPintar +  "m²");
        System.out.println("Litros de tinta necessários: " + litrosNecessarios + " L");
        System.out.println("Você precisará comprar " + latasCompradas + " latas de tinta.");
        System.out.println("O preço total será de R$ " + precoTotal + ".");

    }
}
