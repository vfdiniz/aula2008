package Aula2008;

public class ObjetoFornecedor {

	public static void main(String[] args) {

		Fornecedor fornecedor = new Fornecedor();

		fornecedor.setId("456");
		fornecedor.setRazaoSocial("Indústria Comércio de Móveis S/A");
		fornecedor.setNomeFantasia("Mobília Moderna");
		fornecedor.setCnpj("10.234.567/0001-89");
		fornecedor.setEndereco("Rua das Palmeiras, 123 - Jardim das Flores, Campinas - SP");
		fornecedor.setFone("(19) 3344-5566");
		fornecedor.setEmail("contato@mobiliamoderna.com.br");
		fornecedor.setInscricaoEstadual("987.654.321.123");
		
		fornecedor.exibirFornecedor();
		
		fornecedor.fornecerProduto("Mesas de Reunião");
        fornecedor.atualizarEndereco("Rua das Rosas, 789 - Centro, São Paulo - SP");
        fornecedor.enviarEmail("Agradecemos o seu pedido. A previsão de entrega é na próxima segunda-feira.");
        fornecedor.mostrarContato();
	}

}