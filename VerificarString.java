package aulasString;

import java.util.Scanner;

public class VerificarString {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		String frase;
		
		
		System.out.println("Coloque sua frase");
		frase = ler.nextLine();
		
		
		
		System.out.println("Qual caracter você quer?");
		 int posicao = ler.nextInt();
		
			int letras = frase.length();
			char letra = frase.charAt(posicao);
		
		System.out.println("Seu caracter é " + letra );
		System.out.println("Sua frase tem: " + letras + " letras.");
		System.out.println(frase);
		
		if (frase.equals("Olá mundo")) {
			System.out.println("A sua palavra é Olá mundo");}



	}

}
