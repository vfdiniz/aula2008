package Aula2008;

import java.util.Scanner;

public class ObjetoCadeira {
public static void main(String[] args) {
	
	
	Cadeira cadeira1 = new Cadeira();
	Cadeira cadeira2 = new Cadeira();

	cadeira1.setCor("Vermelho");
	cadeira1.setMarca("Flexform");
	cadeira1.setModelo("Cadeira de Diretor");
	cadeira1.setTamanho("Pequena");
	
	cadeira2.setCor("Verde");
	cadeira2.setMarca("ThunderX3");
	cadeira2.setModelo("Cadeira Gamer");
	cadeira2.setTamanho("Grande");
	
	System.out.println("Cor: " + cadeira1.getCor());
	System.out.println("Marca: " + cadeira1.getMarca());
	System.out.println("Modelo: " + cadeira1.getModelo());
	System.out.println("Tamanho: " + cadeira1.getTamanho());
	
	System.out.println();
	
	System.out.println("Cor: " + cadeira2.getCor());
	System.out.println("Marca: " + cadeira2.getMarca());
	System.out.println("Modelo: " + cadeira2.getModelo());
	System.out.println("Tamanho: " + cadeira2.getTamanho());
	
	
	
}
}
