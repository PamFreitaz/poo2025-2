package Praticar;

public class Calculadora {

	public double calcular(double valor1, double valor2, int operacao) {
		double resultado = 0.0;

		switch (operacao) {
		case 1: // soma
			resultado = valor1 + valor2;
			break;
		case 2: // subtração
			resultado = valor1 - valor2;
			break;
		case 3: // multiplicação
			resultado = valor1 * valor2;
			break;
		case 4: // divisão
			if (valor2 != 0) {
				resultado = valor1 / valor2;
			} else {
				System.out.println("ERRO: não é permitido dividir por 0");
			}
			break;
		default:
			System.out.println("Opção de operação inválida!");

		}
		return resultado;

	}

}
