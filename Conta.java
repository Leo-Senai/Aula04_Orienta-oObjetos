package Aula04Teste;

import java.util.Scanner;

public class Conta {
	Scanner ler=new Scanner(System.in);
	int id;
	String tipo;
	double saldo;
	double sacar;
	double depositar;

	public void setId(int id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}public void depositar() {
		System.out.println("Escolha quanto vc desja depositar");
		double deposita=ler.nextDouble();
		saldo += deposita;
	
	}
	public void sacar() {
		System.out.println("Escolha quanto vc deseja sacar");
		double saque=ler.nextDouble();
		if(saque<saldo) {
			saldo-=saque;
			System.out.println("Seu saldo é de R$ " + saldo);
			
		}else
			System.out.println("Saldo invalido ");
	}

	

	

	public void exibirConta() {
		System.out.println("");
		System.out.println(" O id é " + id);
		System.out.println(" O tipo é " + tipo);
		System.out.println(" O Saldo é " + saldo + " reais ");
	}
	

}
