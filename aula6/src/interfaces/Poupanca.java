package interfaces;

public class Poupanca implements Conta {
	
	private String titular;
	private double saldo;

	@Override
	public double saque(double valor) {
		return 0;
	}

	@Override
	public double depositar(double valor) {
		return 0;
	}

	@Override
	public double transferir(double valor) {
		return 0;
	}

}
