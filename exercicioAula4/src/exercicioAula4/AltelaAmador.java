package exercicioAula4;

public class AltelaAmador extends Maratona {
	private boolean atestado;

	public AltelaAmador(String nome, String sexo, int idade, double altura, boolean atestado) {
		super(nome, sexo, idade, altura);
		this.atestado = atestado;
	}

	public String toString() {
		return super.toString() + "\nAtestado: " + atestado;
	}

	public boolean isAtestado() {
		return atestado;
	}

	public void setAtestado(boolean atestado) {
		this.atestado = atestado;
	}

}
