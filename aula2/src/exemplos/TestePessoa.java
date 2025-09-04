package exemplos;

public class TestePessoa {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa();
		//atribuição direta para o atributo
	/*	pessoa.nome = "Ana";
		pessoa.altura = 1.70;
		pessoa.peso = 62.4;
	*/
		
		pessoa.setNome("Pam");
		pessoa.setAltura(1.70);
		pessoa.setPeso(62.4);
		
		
		System.out.println("Nome:" + pessoa.getNome());
		System.out.println("Resultado IMC:" + pessoa.resultado());
	}

}
