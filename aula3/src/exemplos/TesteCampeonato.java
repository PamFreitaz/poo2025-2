package exemplos;

public class TesteCampeonato {

	public static void main(String[] args) {
		//Construtor - é chamado sempre que tiver uma instância do objeto
		//é uma forma de passar dados
		Campeonato c1 = new Campeonato(1,"Santa Cruz",10);
		Campeonato c2 = new Campeonato(2, "Remo",12);
		Campeonato c3 = new Campeonato(3, "Sport", 15);
		
		//só aparece o time no console porque só passou o getTime
		System.out.println(c1.getTime());
		System.out.println(c2.getTime());
		System.out.println(c3.getTime());
		
		//aqui soma quantos times tem no total usando o contador++
		System.out.println("Total de times:" + Campeonato.getContadorTimes());
	}

}
