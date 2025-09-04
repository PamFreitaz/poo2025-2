package exercicios;

public class Exercicio1 {

	//1)Faça um programa que percorra números entre 0 e 30 e
	//exiba a quantidade de números pares e impares.
	
	public static void main(String[] args) {

		int par = 0;
		int impar = 0;
		
		for (int i = 0; i <= 30 ; i++) {
			if (i % 2 == 0 ) {
				par++;
			} else {
				impar++;
			}
		}
		System.out.println("Pares entre 0 e 30 é:" + par);
		System.out.println("Impares entre 0 e 30 é: " + impar);
	}
}
			
		
				

			
		

