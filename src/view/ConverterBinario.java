package view;

import controller.ConverterBinarioController;
import java.util.Scanner;

public class ConverterBinario {

	public static void main(String[] args) {
		ConverterBinarioController cb = new ConverterBinarioController();
		Scanner ler = new Scanner(System.in);
		
		int n;
		
		do {
			System.out.println("Digite um número inteiro entre 0 e 2000: ");
			n = ler.nextInt();
		} while (n < 0 || n > 2000);
		
		String resultado = cb.converter(n);
		System.out.println("Número " + n + " convertido em binário: " + resultado);
		
		ler.close();
	}
}
