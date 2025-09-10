package revisao;

public class ControlePgto {
	private double totalPago;

	public double getTotalPago() {
		return totalPago;
	}

	public void setTotalPago(double totalPago) {
		this.totalPago = totalPago;
	}
	
	//Polimorfismo = para calcular o pago de todo mundo
	public void calcularTotalPago(Plano plano) {
		totalPago += plano.getValorPago() + plano.calcularPagamento();
	}

}
