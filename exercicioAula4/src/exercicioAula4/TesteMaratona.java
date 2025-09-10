package exercicioAula4;

public class TesteMaratona {

	public static void main(String[] args) {
		AltelaAmador amador = new AltelaAmador("Daniela", "Fem", 32, 1.60, false);
		AtletaProfissional profissional = new AtletaProfissional("Pedro", "masc", 19, 1.80, 96);
		AltelaAmador amador2 = new AltelaAmador(null, null, 0, 0, false);
		
		System.out.println("Poderá participar!" + amador.toString());
		
	}

}
