package sem2.heranca;

public class Principal {

	public static void main(String[] args) {

//		criando uma pessoa
		Pessoa pessoa = new Pessoa("João da Silva", "(11)9999-999");
		System.out.println("Pessoa: ");
		System.out.println("nome: " + pessoa.getNome());
		System.out.println("telefone: " + pessoa.getTelefone());

//		pessoa fisica
		PessoaFisica fpessoa = new PessoaFisica("João da Silva", "(11)999-999", "48735478909", "18957448");

		System.out.println("\nPessoa fisica: ");
		System.out.println("nome: " + fpessoa.getNome());
		System.out.println("telefone: " + fpessoa.getTelefone());
		System.out.println("CPF: " + fpessoa.getCpf());
		System.out.println("RG: " + fpessoa.getRg());

//		pessoa juridica

		PessoaJuridica jpessoa = new PessoaJuridica("João bolado", "(11)398-090", "19283489858");

		System.out.println("\nPessoa juridica: ");
		System.out.println("nome: " + jpessoa.getNome());
		System.out.println("telefone: " + jpessoa.getTelefone());
		System.out.println("cnpj: " + jpessoa.getCpnj());

	}

}
