package exemplos;

import javax.swing.JOptionPane;

public class TesteProduto {

	public static void main(String[] args) {
		Produto produto = new Produto();
		
						//usa essa opacao antes do joption para converter para String
		produto.setCodigo(Integer.parseInt(JOptionPane.showInputDialog("Cód.:")));
							//aqui não precisa porque já é String
		produto.setDescricao(JOptionPane.showInputDialog("Descrição:"));
						//aqui precisa porque não é String
		produto.setPreco(Double.parseDouble(JOptionPane.showInputDialog("Preço:")));
		
		JOptionPane.showMessageDialog(null,"Cód.:" + produto.getCodigo() 
		+ "\nDesc.:"+ produto.getDescricao() + "\nPreço:"
				+ produto.getPreco());
		
	}

}
