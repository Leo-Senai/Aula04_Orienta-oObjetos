package Aula04Teste;

public class ObjetoFornecedor {
	public static void main(String[] args) {
		Fornecedor fornecedor = new Fornecedor();

		fornecedor.setId(2222);
		fornecedor.setRazaoSocial("LOJA Java");
		fornecedor.setNomeFantasia("Javinha programas");
		fornecedor.setCnpj("12.234.678//88899-90\"");
		fornecedor.setEndereco("Rua Valdemir Brunet Junior");
		fornecedor.setFone("15 99833333");
		fornecedor.setEmail("LojaJavinha123@email.com");
		fornecedor.setInscricaoEstadual("1234.4445.5555");

		System.out.println(fornecedor.getId());
		System.out.println(fornecedor.getRazaoSocial());
		System.out.println(fornecedor.getNomeFantasia());
		System.out.println(fornecedor.getCnpj());
		System.out.println(fornecedor.getEndereco());
		System.out.println(fornecedor.getFone());
		System.out.println(fornecedor.getEmail());
		System.out.println(fornecedor.getInscricaoEstadual());

		System.out.println("");
		fornecedor.entra();
		fornecedor.sai();
		fornecedor.altera();

	}

}
