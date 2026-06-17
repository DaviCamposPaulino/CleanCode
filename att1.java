package atividades;

import java.util.Scanner;

public class att1 {
	 public static void main(String[] args) {

	        double num;
	        String resultado;

	        Scanner ler = new Scanner(System.in);

	        System.out.print("Informe um valor: ");
	        num = ler.nextDouble();

	        resultado = (num % 5 == 0)? "O número " + num + " é múltiplo de 5": "O número " + num + " não é múltiplo de 5";

	        System.out.println(resultado);

	        ler.close();
	    }

}
