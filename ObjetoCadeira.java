package Aula04Teste;

public class ObjetoCadeira {
	public static void main(String[] args) {

		Cadeira cadeira = new Cadeira();

		cadeira.setCor("Preta");
		cadeira.setTecido("Couro");
		cadeira.setTamanho("Grande");
		cadeira.setModelo("Escritorio");

		System.out.println(cadeira.getCor());
		System.out.println(cadeira.getTecido());
		System.out.println(cadeira.getTamanho());
		System.out.println(cadeira.getModelo());

		System.out.println("");
		cadeira.gira();
		cadeira.deita();
	}
}
