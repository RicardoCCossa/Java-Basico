package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class InfomeAlturaSexoDapessoa {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite sua altura: ");
        double altura = scan.nextDouble();
        System.out.print("Digite seu sexo: ");
        String sexo = scan.next();
        System.out.print("Digite o seu peso:");
        double peso = scan.nextDouble();

        if (sexo.equals("masculino")) {
            double homens = (72.7 * altura) - 58;
            System.out.println("Homens: " + homens);
            if (peso > 60) {
                System.out.println("Voce esta acima do pesos");
            }else {
                System.out.println("Voce esta abaixo do pesos");
            }
        }else if (sexo.equals("feminino")) {
            double feminino = (62.1 * altura) - 44.7;
            System.out.println("Mulher: " + feminino);
            if (peso > 50) {
                System.out.println("Voce esta acima do pesos");
            }else {
                System.out.println("Voce esta abaixo do pesos");
            }
        }
    }
}
