package revisao;

//Classe abstract, usar sempre quando tiver herança
//só serve para instanciar os filhos

public abstract class Empregado {
	protected String nome;
	protected double salario;
	protected Setor setor;
	
	public Empregado(String nome, double salario, Setor setor) {
		super();
		this.nome = nome;
		this.salario = salario;
		this.setor = setor;
	}

	@Override
	public String toString() {
		return "nome=" + nome + ", salario=" + salario + "setor:" + setor;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	//abstract não contem implementação. será implementado nos filhos
	public abstract double calcularHoraExtra();
	
	
	
}
