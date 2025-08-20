package Aula04Teste;

public class ObjetoConta {
	public static void main(String[] args) {

		Conta conta = new Conta();

		conta.setId(2222);
		conta.setTipo(" Conta Corrente");
		conta.setSaldo(200);

		
		conta.depositar();
		System.out.println();
		conta.exibirConta();

		System.out.println("");
		
		conta.sacar();
		System.out.println();
		conta.exibirConta();
		
	}
}
