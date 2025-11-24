package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class RegulamentoDePescaDoEstado {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite o peso de peixes: ");
        double peso = scan.nextDouble();
        scan.close();
        if (peso > 50) {
            double excesso = peso - 50;
            double multa = excesso * 4;
            System.out.println("Houve excesso do peso do quilo do peixe estabelecido, o valor da multa que deverá pagar " + multa);
        }else {
            System.out.println("Zero");
        }
    }
}
