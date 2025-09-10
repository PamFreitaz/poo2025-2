package Praticar;


import java.util.Scanner;

public class TesteProduto {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		String resposta;

		do {
			System.out.print("Descrição: ");
			String descricao = sc.nextLine();

			System.out.print("Valor: ");
			double valor = sc.nextDouble();

			System.out.print("Quantidade: ");
			int quantidade = sc.nextInt();
			

			Produto p = new Produto(descricao, valor, quantidade);

			System.out.println("\nProduto: ");
			System.out.println("\nDescrição: " + p.getDescricao());
			System.out.println("Valor: " + p.getValor());
			System.out.println("Quantidade: " + p.getQuantidade());
			System.out.println("Total: " + p.total());
			System.out.println("ICMS: " + p.calcularIcms());

			System.out.print("\nDeseja encerrar o programa? (S/N)");
			sc.nextLine();
			resposta = sc.nextLine();
		} while (!resposta.equalsIgnoreCase("S"));

		sc.close();
		System.out.print("\nPrograma encerrado.");

	}

}
