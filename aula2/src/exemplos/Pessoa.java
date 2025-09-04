package exemplos;

public class Pessoa {
	//encapsular colocar privado e só ter acesso dentro da classe
	private String nome;
	private double peso, altura;

	// método para entrada de dados
	public void setNome(String nome) {
		this.nome = nome;
	}

	// método para retornar
	public String getNome() {
		return nome;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		if (peso <= 0) {
			System.out.println("Peso invalido");
		} else {
			this.peso = peso;
		}

	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	// Encapsulamento - visivel somente para essa classe
	private double calcularIMC() {
		return peso / (altura * altura);
	}

	public String resultado() {
		if (calcularIMC() < 18.5) {
			return "Abaixo do Peso";
		} else if (calcularIMC() <= 24.9) {
			return "Peso ideal";
		} else {
			return "Acima do Peso";
		}
	}
}
