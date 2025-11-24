package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class ProgramaQuePeca2Numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiros: ");
        int num1 = sc.nextInt();
        System.out.print("Digite um segundo inteiros: ");
        int num2 = sc.nextInt();
        System.out.print("Digite um número real: ");
        double num3 = sc.nextDouble();
        System.out.println("O dobro do primeiro e " + (num1 * 2) + " e a metade do segundo e " + (num2 / 2));
        System.out.println("A soma do triplo do primeiro com o terceiro: " + (num1 * 3) + num3);
        System.out.println("O terceiro elevado ao cubo: " + Math.pow(num3, 3));
    }
}
