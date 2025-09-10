package interfaces;

//Interface não permite new (ela é abstrata)
//Todos os métodos são abstratos
//Interface não tem implementação de código por enquanto
public interface Conta {
	
	//Assinatura de métodos abstratos
	public double saque(double valor);
	public double depositar(double valor);
	public double transferir(double valor);
	
}
