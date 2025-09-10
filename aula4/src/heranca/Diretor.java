package heranca;


//extends porque ele vai herdar de funcionario
public class Diretor extends Funcionario {
	private String tipo;
	private double adicional;
	
	//o super são as coisas q estão herdando do pai que é o funcionario
	public Diretor(int id, String nome, String telefone, String email, double salario, String tipo, double adicional) {
		super(id, nome, telefone, email, salario);
		this.tipo = tipo;
		this.adicional = adicional;
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nTipo" + tipo + "\nadicional" + adicional;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getAdicional() {
		return adicional;
	}

	public void setAdicional(double adicional) {
		this.adicional = adicional;
	}
	//sobrescrita modificar o corpo está pegando do método do pai funcionario
	@Override
		public double calcularFolha() {
			return super.calcularFolha() + adicional;
		}
	
	
	
	

}
