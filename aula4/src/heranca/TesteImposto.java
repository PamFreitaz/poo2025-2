package heranca;

public class TesteImposto {

	public static void main(String[] args) {
		PessoaFisica pf = new PessoaFisica("João", "J@gmail.com", 12000., "23", "2023");
		PessoaJuridica pj = new PessoaJuridica("Xpto LTDA", "x@gmail", 35000., "qualquer coisa", "234");
		
		
		System.out.println(pf.calcularIR());
		System.out.println(pj.calcularIR());
		
	}

}
