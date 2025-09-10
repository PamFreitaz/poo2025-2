package revisao;

public class Pediatra extends Medico{
	private boolean aplicaVacina;

	public Pediatra(String empresa, double valorPago, double valorIss, String nome, int crm, boolean aplicaVacina) {
		super(empresa, valorPago, valorIss, nome, crm);
		this.aplicaVacina = aplicaVacina;
	}

	@Override
	public String toString() {                          // para aparecer o texto ao inves de true ou false
		return super.toString() + " Aplica Vacina: " + (aplicaVacina ? "Aplica vacina" : "Não aplica");
	}
	// quando pe boolean não entra a palavra "get", fica "is"
	public boolean isAplicaVacina() {
		return aplicaVacina;
	}

	public void setAplicaVacina(boolean aplicaVacina) {
		this.aplicaVacina = aplicaVacina;
	}
	
	

}
