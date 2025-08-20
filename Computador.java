package Aula2008;

public class Computador {
String desempenho;
String marca; 
double preco;
int memoriaram;
public String getDesempenho() {
	return desempenho;
}
public void setDesempenho(String desempenho) {
	this.desempenho = desempenho;
}
public String getMarca() {
	return marca;
}
public void setMarca(String marca) {
	this.marca = marca;
}
public double getPreco() {
	return preco;
}
public void setPreco(double preco) {
	this.preco = preco;
}
public int getMemoriaram() {
	return memoriaram;
}
public void setMemoriaram(int memoriaram) {
	this.memoriaram = memoriaram;
}

 public void exibirComputador() {
	 System.out.println("");
	 System.out.println("O Desempenho é de:" + desempenho);
	 System.out.println("A marca é:" + marca);
	 System.out.println("O valor é de: " + preco );
	 System.out.println("A memória ram tem o valor de: " + memoriaram);
 }

}
