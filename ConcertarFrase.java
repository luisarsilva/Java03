package aulasString;

public class ConcertarFrase {

	public static void main(String[] args) {
		String frase = "Tedro Tescava Teixes no Tíer";
		String corrigir = frase.replaceAll("T", "P");
		
		System.out.println("Frase errada: " + frase);
		System.out.println("Frase correta: " + corrigir);
		

	}

}
