package br.com.atividades;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class filtroDeAmostragemNumerica {
    public static void main(String[] args) {
        int[] idades = new int[5];

        Scanner recebeNumeros = new Scanner(System.in);
        for (int i = 0; i <= 5; i++) {
            System.out.println("Digite um número: ");
            idades[i] = recebeNumeros.nextInt();
        }
        for (int idade : idades){

        }
    }
}
