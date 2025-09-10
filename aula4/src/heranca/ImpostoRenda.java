package heranca;

//Abstract não permite instanciar (new)
public abstract class ImpostoRenda {
	protected String nome;             //protected no lugar no private para os filhos terem acesso
	protected String email;
	protected double rendimentos;
	
	public ImpostoRenda(String nome, String email, double rendimentos) {
		super();
		this.nome = nome;
		this.email = email;
		this.rendimentos = rendimentos;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public double getRendimentos() {
		return rendimentos;
	}
	public void setRendimentos(double rendimentos) {
		this.rendimentos = rendimentos;
	}
	
	//método abstrato no método, é um método sem corpo que obriga
	//os filhos a implementar o corpo
	public abstract double calcularIR();
		
	
}
