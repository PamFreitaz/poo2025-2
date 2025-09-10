package Praticar;

public class Produto {
	private String descricao;
	private double valor;
	private double quantidade;

	public Produto(String descricao, double valor, double quantidade) {
		this.descricao = descricao;
		this.valor = valor;
		this.quantidade = quantidade;
	}

	// public double calcularIcms() {
	// return valor * quantidade * 0.12;
	// }

	// Achei melhor criar um total para calcular a quantidade vezes o valor e achar
	// 12% do total

	public double total() {
		return valor * quantidade;
	}

	public double calcularIcms() {
		return total() * 0.12;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public double getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(double quantidade) {
		this.quantidade = quantidade;
	}

}
