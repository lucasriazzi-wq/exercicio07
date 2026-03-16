// Nome: Lucas Riazzi Silva Oliveira
// Matrícula: 1261944618


import java.util.Scanner;


public class exercicio07 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double distancia;
        double consumo;

        System.out.println("\n Programa para calcular o consumo médio de combustível");

        System.out.print("\nDigite a distância percorrida (em km): ");
        distancia = input.nextDouble();
        System.out.println();

        System.out.print("\nDigite o consumo gasto (em litros): ");
        consumo = input.nextDouble();
        System.out.println();

        double consumoMedio = distancia / consumo;

        System.out.print("\nO consumo médio de combustível foi de " + consumoMedio + " " + "km/L");

        input.close();
    }

}
