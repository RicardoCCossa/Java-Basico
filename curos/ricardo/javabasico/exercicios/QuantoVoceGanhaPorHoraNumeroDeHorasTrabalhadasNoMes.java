package curos.ricardo.javabasico.exercicios;

import java.util.Scanner;

public class QuantoVoceGanhaPorHoraNumeroDeHorasTrabalhadasNoMes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Quantos voce ganha por horas e o número de horas trabalhadas no mês?");
        int horas = input.nextInt();
        int horasTrabalhadas = input.nextInt();
        double salarioBruto = horas * horasTrabalhadas;
        System.out.println("Total do seu salário no referido ao mês: " + salarioBruto);
        double ImpostoDeRenda = salarioBruto * 0.11;
        double INSS = salarioBruto * 0.08;
        double sindicato = salarioBruto * 0.05;

        double totalDeDesconto = ImpostoDeRenda + INSS + sindicato;

        System.out.println("Paguei Imposto de Renda: " + ImpostoDeRenda);
        System.out.println("Paguei ao INSS: " + INSS);
        System.out.println("Paguei ao sindicato: " + sindicato);
        System.out.println("Total de descontos: " + totalDeDesconto);
        double salarioLiquido = salarioBruto - totalDeDesconto;
        System.out.println("Salário líquido: " + salarioLiquido);
    }
}
