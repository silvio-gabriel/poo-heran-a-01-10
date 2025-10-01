package sem2.heranca;

public class Atendente extends Funcionario {

	private Double ajudacusto;

	public Atendente(String nome, String cpf, Double salario, String cargo, String departamento, Double ajudacusto) {
		super(nome, cpf, salario, cargo, departamento);
		this.ajudacusto = ajudacusto;
	}

	public Double getAjudacusto() {
		return ajudacusto;
	}

	public void setAjudacusto(Double ajudacusto) {
		this.ajudacusto = ajudacusto;
	}
}
