package Aula04Teste;

public class Cadeira {
	String cor;
	String tecido;
	String tamanho;
	String modelo;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getTecido() {
		return tecido;
	}

	public void setTecido(String tecido) {
		this.tecido = tecido;
	}

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public void gira() {
		System.out.println("A cadeira gira para os dois lados");
	}

	public void deita() {
		System.out.println("A deita deita 45 graus ");
	}
}

