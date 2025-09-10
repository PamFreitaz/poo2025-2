package Praticar;

import java.util.Scanner;

public class TesteCalculadora {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Calculadora cal = new Calculadora();
		int opcao = 0;
		
		do {
			
			System.out.println("\n-------Menu Calculadora------");
			System.out.println("1 - Soma");
			System.out.println("2 - Subtração");
			System.out.println("3 - Multiplicação");
			System.out.println("4 - Divisão");
			System.out.println("5 - Sair");
			System.out.println("-------------------------------");
			System.out.println("Digite a opção desejada: ");
			opcao = sc.nextInt();
			
			if (opcao >= 1 && opcao <=4) {
				System.out.println("Digite o primeiro número: ");
				double valor1 = sc.nextDouble();
				
				System.out.println("Digite o segundo número: ");
				double valor2 = sc.nextDouble();
				
				double resultado = cal.calcular(valor1, valor2, opcao);
				System.out.println("\nResultado " + resultado);
				
			} else if (opcao != 5){
				System.out.println("Opção inválida! Tente novamente:");

			}
			
		} while (opcao != 5);
		System.out.println("Programa encerrado");
		sc.close();
	}

}
