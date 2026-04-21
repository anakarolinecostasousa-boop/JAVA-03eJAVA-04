package java03eJava04;

import java.util.Scanner;

public class Atividade02 {

	public static void main(String[] args) {
		float nota1;
		float nota2;
		float nota3;
		float nota4;
		float media;
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite sua nota 1: ");
		nota1 = scanner.nextFloat();

		System.out.println("Digite sua nota 2: ");
		nota2 = scanner.nextFloat();
		
		System.out.println("Digite sua nota 3: ");
		nota3 = scanner.nextFloat();
		
		System.out.println("Digite sua nota 4: ");
		nota4 = scanner.nextFloat();
		scanner.close();
		
		media = (nota1 + nota2 + nota3 + nota4) / 4;
		System.out.printf("Sua media é: %.1f", media);
	}

}
