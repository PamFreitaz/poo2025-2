package interfaces;

//está herdando de taxas e de impostoRenda
public interface Tributos extends Taxas, ImpostoRenda {
	public double calcularIcms();
	public double calcularIpi();
}

