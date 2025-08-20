package Aula2008;

public class ObjetoComputador {
    public static void main(String[] args) {
        
        Computador computador1 = new Computador();
        Computador computador2 = new Computador();
        
        computador1.setMarca("Dell");
        computador1.setDesempenho("bom");
        computador1.setPreco(3500);
        computador1.setMemoriaram(16);
        
        computador2.setMarca("Lenovo");
        computador2.setDesempenho("Mediano");
        computador2.setPreco(2000);
        computador2.setMemoriaram(8);
        
        // Chamando o método para exibir as informações do computador1
        System.out.println("--- Informações do Computador 1 ---");
        computador1.exibirComputador();
        
        // Chamando o método para exibir as informações do computador2
        System.out.println("\n--- Informações do Computador 2 ---");
        computador2.exibirComputador();
    }
}