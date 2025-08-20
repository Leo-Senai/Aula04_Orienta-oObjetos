package Aula04Teste;

public class Computador {
	String marca;
	String entrada;
	String conexao;
	int ano;

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getEntrada() {
		return entrada;
	}

	public void setEntrada(String entrada) {
		this.entrada = entrada;
	}

	public String getConexao() {
		return conexao;
	}

	public void setConexao(String conexao) {
		this.conexao = conexao;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public void liga() {
		System.out.println("O computador liga ");
	}

	public void desligas() {
		System.out.println("O computador desliga ao comando ");
	}

	public void exibirComputador() {
		System.out.println("");
		System.out.println("A marca é " + marca);
		System.out.println("A entrada é " + entrada);
		System.out.println("A conexao é " + conexao);
		System.out.println("O ano  é " + ano);

	}
}