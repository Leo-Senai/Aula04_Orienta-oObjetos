package Aula04Teste;

public class ObjetoComputador {
	public static void main(String[] args) {
		Computador monitor = new Computador();
		Computador mouse = new Computador();
		Computador teclado = new Computador();
		Computador gabinete = new Computador();

		monitor.setMarca("Mancer");
		monitor.setEntrada("HDMI");
		monitor.setConexao("Cabeada");
		monitor.setAno(2017);

		mouse.setMarca("AOC");
		mouse.setEntrada("USB");
		mouse.setConexao("Cabo");
		mouse.setAno(2025);

		teclado.setMarca("Red dragon");
		teclado.setEntrada("USB");
		teclado.setConexao("Cabo");
		teclado.setAno(2024);

		gabinete.setMarca("Mancer");
		gabinete.setEntrada("Cabos");
		gabinete.setConexao("Cabos");
		gabinete.setAno(2020);

		monitor.exibirComputador();
		mouse.exibirComputador();
		teclado.exibirComputador();
		gabinete.exibirComputador();

		System.out.println("");
		monitor.liga();
		monitor.desligas();
	}
}
