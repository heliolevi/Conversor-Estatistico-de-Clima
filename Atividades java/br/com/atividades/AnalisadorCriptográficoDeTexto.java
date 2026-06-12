package br.com.atividades;

import java.util.Scanner;

public class AnalisadorCriptográficoDeTexto {
    public static void main(String[] args) {
    Scanner analisadorDeTexto = new Scanner(System.in);
        System.out.println("Digite o texto a ser analisado: ");
    String textoRecebido = analisadorDeTexto.nextLine();

    if(!textoRecebido.isEmpty() && textoRecebido.toLowerCase().startsWith("a")){
        System.out.println("Seu texto começa com A né, to ligado :)");}
    else{
        System.out.println("A frase NÃO começa com a letra 'A'.");
        }
    String fraseModificada = textoRecebido.replaceAll("(?i)[aeiou]", "*");

        System.out.println("Frase modificada: " + fraseModificada);
    }
}
