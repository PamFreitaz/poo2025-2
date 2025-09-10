package revisao;

public class TestePlano {

	public static void main(String[] args) {
		Clinica clinica = new Clinica("Amil", 80, 5 , "Checkup", "123");
		Anestesista anestesista = new Anestesista("Amil", 80, 5, "José", 123, "Geral");
		Pediatra pediatra = new Pediatra("Amil", 80, 5, "JOaquim", 231, false);
		ControlePgto pgto = new ControlePgto();
		
		System.out.println("Valor Pago clinica: " );
		pgto.calcularTotalPago(clinica);
		System.out.println("Valor pago clínica" + clinica.getValorPago());
		
		System.out.println("Valor Pago Anestesista: " );
		pgto.calcularTotalPago(anestesista);
		System.out.println("Valor pago Anestesista" + anestesista.getValorPago());
		
		System.out.println("Valor Pago Pediatra: " );
		pgto.calcularTotalPago(pediatra);
		System.out.println("Valor pago Pediatra" + pediatra.getValorPago());
		
		System.out.println(clinica.toString());
		System.out.println(anestesista.toString());
		System.out.println(pediatra.toString());           //para passar valor com 2 casas decimais
		System.out.println("Total Geral Pago pela Amil:" + String.format("%.2f", pgto.getTotalPago()) );
	}

}
