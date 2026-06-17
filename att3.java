package atividades;

import java.util.Scanner;

public class att3 {
	
	public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        int[] primeiroVetor = new int[2];
        int[] segundoVetor = new int[2];
        int[] vetorResultado = new int[4];

        for (int i = 0; i < primeiroVetor.length; i++) {
            System.out.print("Digite o valor " + (i + 1) + " do primeiro vetor: ");
            primeiroVetor[i] = ler.nextInt();
        }

        for (int i = 0; i < segundoVetor.length; i++) {
            System.out.print("Digite o valor " + (i + 1) + " do segundo vetor: ");
            segundoVetor[i] = ler.nextInt();
        }

        for (int i = 0; i < primeiroVetor.length; i++) {
            vetorResultado[i] = primeiroVetor[i];
            vetorResultado[i + primeiroVetor.length] = segundoVetor[i];
        }

        System.out.println("Vetor resultante:");

        for (int i = 0; i < vetorResultado.length; i++) {
            System.out.println(vetorResultado[i]);
        }

        ler.close();
    }

}
