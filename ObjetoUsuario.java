package Aula2008;

import java.util.Scanner;

public class ObjetoUsuario {
public static void main(String[] args) {
	Usuario usuario1 = new Usuario();
	Usuario usuario2  = new Usuario();
	
	Scanner ler = new Scanner(System.in);
	
	usuario1.setId(1);
	System.out.println("Infomrme o nome: ");
	usuario1.setNome(ler.next());
	
	usuario1.setPassword(1234);
	usuario1.setPermissao("Ana");
	
	System.out.println("Informe o usuario: ");
	usuario1.setUsuario(ler.next());
	
	System.out.println("--- Informações do Usuario ---");
    usuario1.exibirUsuario();
	
}
}
