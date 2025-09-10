package exercicio;

public class Atleta {

	protected String nome;
	protected double peso;
	protected String modalidade;
	protected static int totalParticipantes;
	private Pais pais;

	

	public Atleta(String nome, double peso, Pais pais) {
		super();
		totalParticipantes++;
		this.nome = nome;
		this.peso = peso;
		this.pais = pais;
	}

	@Override
	public String toString() {
		return "Nome:" + nome + "\nPeso:" + peso + verificaSituacao() + "\nTotal Participantes: "
				+ totalParticipantes;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public String getModalidade() {
		return modalidade;
	}

	public void setModalidade(String modalidade) {
		this.modalidade = modalidade;
	}

	public static int getTotalParticipantes() {
		return totalParticipantes;
	}

	public void setTotalParticipantes(int totalParticipantes) {
		this.totalParticipantes = totalParticipantes;
	}

	public String verificaSituacao(){
		if (peso >= 90) {
			modalidade = " \nModalidade: Peso Pesado!";
			return modalidade + "\nParticipará!";

		}else if(peso > 60 && peso < 90) {
			modalidade = "\nmodalidade: Peso médio! ";
			return modalidade + "\nParticipará!";
		}
		else {
			return "Não partipará!\n";
		}
			
	}

}
