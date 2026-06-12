package br.com.atividades;

import java.util.Scanner;

public class conversorEstatistico {
    public static void main(String[] args) {
    Scanner escreveTemperatura = new Scanner(System.in);

        System.out.println("Qual a temperatura que você deseja converter: ");
    double recebeTemperatura = escreveTemperatura.nextDouble();
        System.out.println("Diga outra temperatura: ");
    double recebeTemperatura1 = escreveTemperatura.nextDouble();
        System.out.println("Diga a última temperatura: ");
    double recebeTemperatura2 = escreveTemperatura.nextDouble();

    int media = (int) ((recebeTemperatura1 + recebeTemperatura2 + recebeTemperatura)/3);
        System.out.println("Essa é a média sem números decimais: " + media);
    double mediaSemDecimal = ((recebeTemperatura1 + recebeTemperatura2 + recebeTemperatura)/3);
        System.out.println("Essa é a média com números decimais: " + mediaSemDecimal);

    }
}
