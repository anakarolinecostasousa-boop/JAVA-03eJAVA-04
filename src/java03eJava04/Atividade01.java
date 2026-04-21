package java03eJava04;

import java.util.Scanner;

public class Atividade01 {

	public static void main(String[] args) {
		float salario;
		float abono;
		float novoSalario;
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite seu salario: ");
		salario = scanner.nextFloat();
		
		System.out.println("Digite seu abono: ");
		abono = scanner.nextFloat();
		
		novoSalario = salario + abono;
		
		System.out.printf("Novo salario: %.2f", novoSalario );
		scanner.close();
		

	}

}
