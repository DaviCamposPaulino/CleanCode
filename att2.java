package atividades;

import java.util.Scanner;

public class att2 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		System.out.print("Cadastre uma senha (apenas números): ");
		long senhaMestre = ler.nextLong();

		System.out.print("Digite o primeiro número: ");
		long num1 = ler.nextLong();

		System.out.print("Digite o segundo número: ");
		long num2 = ler.nextLong();

		double soma = num1 + num2;

		System.out.print("Digite sua senha para visualizar a soma: ");
		long senhaTentativa = ler.nextLong();

		do {
			System.out.println("Erro! Senha errada");
			senhaTentativa = ler.nextLong();

		} while (senhaTentativa != senhaMestre);
		System.out.println("A soma é " + soma);
		
		ler.close();

	}

}
