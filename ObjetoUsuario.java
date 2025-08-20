package Aula04Teste;

public class ObjetoUsuario {
	public static void main(String[] args) {
		Usuario usuario = new Usuario();

		usuario.setId(4455);
		usuario.setNome("Leonardo Francisco Soares Pereira");
		usuario.setPassword(1234);
		usuario.setPermissao("Administrador");
		usuario.setUsuario("Leonardo Pereira");

		System.out.println(usuario.getId());
		System.out.println(usuario.getNome());
		System.out.println(usuario.getPassword());
		System.out.println(usuario.getPermissao());
		System.out.println(usuario.getUsuario());
		System.out.println("");
		usuario.entra();
		usuario.sai();
		usuario.colocaSenha();

	}
}
