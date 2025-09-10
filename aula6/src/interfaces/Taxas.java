package interfaces;

//definiu os valores fixos
public interface Taxas {
	//todos são public dentro de interface, implicitos e não precisa colocar o public
	public double icms = 0.05;           //exemplo com public
	double irPessoaFisica = 0.15;        //exemplo sem public
	double irPessoaJuridica = 0.20;
	
}
