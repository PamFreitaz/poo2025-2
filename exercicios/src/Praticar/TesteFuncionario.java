package Praticar;

import javax.swing.JOptionPane;

public class TesteFuncionario {

	public static void main(String[] args) {
		Funcionario f1 = new Funcionario("Pam",3000.);
		
		//criei uma String "mensagem" para passar todos os parametros na caixinha de saída
		String mensagem = "Nome: " + f1.getNome()
		+ "\nSalário: " + f1.getSalario()
		+ "\nINSS: " + f1.calcularInss()
		+ "\nVale Transporte: " + f1.calcularVale()
		+"\nSalário Líquido: " + f1.calcularSalarioLiquido();
		
		JOptionPane.showMessageDialog(null, mensagem);
		
	}

}
