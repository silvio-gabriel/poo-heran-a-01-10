package sem2.heranca;

public class PrFuncionario {

	public static void main(String[] args) {

		Atendente atendente = new Atendente("jose", "12345670", 1518.19, "escravo", "serviços-gerais", 520.50);

		System.out.println("funcionario: ");
		System.out.println("nome: " + atendente.getNome());
		System.out.println("cpf: " + atendente.getCpf());
		System.out.println("salario: " + atendente.getSalario());
		System.out.println("cpf: " + atendente.getCargo());
		System.out.println("cpf: " + atendente.getDepartamento());
		System.out.println("ajuda de custo: " + atendente.getAjudacusto());

		Gerente gerente = new Gerente("jose", "12345670", 9380.20, "lider", "gerencia", "clube sesi", 3120.80);

		System.out.println("\nfuncionario");

		System.out.println("nome: " + gerente.getNome());
		System.out.println("cpf: " + gerente.getCpf());
		System.out.println("salario: " + gerente.getSalario());
		System.out.println("cpf: " + gerente.getCargo());
		System.out.println("cpf: " + gerente.getDepartamento());
		System.out.println("beneficio: " + gerente.getBeneficios());
		System.out.println("premiação do mes: " + gerente.getPremiacao());

	}

}
