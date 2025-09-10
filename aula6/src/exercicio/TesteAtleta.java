package exercicio;

public class TesteAtleta {

	public static void main(String[] args) {
		
		Pais pais = new Pais("Brasil");
		Pais pais2 = new Pais("EUA");
		
		Atleta atleta = new Atleta("Hugo", 90., pais);
		Atleta atleta2 = new Atleta("Pâmela", 70., pais2);
		Atleta atleta3 = new Atleta("João", 50., pais);
		
		System.out.println(atleta.toString());
	}

}
