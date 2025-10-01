package sem2.heranca;

public class PessoaJuridica extends Pessoa {

	private String cpnj;

	public PessoaJuridica(String nome, String telefone, String cnpj) {
		super(nome, telefone);
		this.cpnj = cnpj;
	}

	public String getCpnj() {
		return cpnj;
	}

	public void setCpnj(String cnpj) {
		this.cpnj = cnpj;
	}

}
