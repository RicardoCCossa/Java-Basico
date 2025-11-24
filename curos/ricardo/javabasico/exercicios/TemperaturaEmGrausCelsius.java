package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class TemperaturaEmGrausCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o temperatura em Graus Celsius: ");
        double temperatura = sc.nextDouble();
        sc.close();
        double farenheit = (temperatura * 1.8) + 32;
        System.out.println("A temperatura de " + temperatura +" celsius graus da " + farenheit + " Farenheit");
    }
}
