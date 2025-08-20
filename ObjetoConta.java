package Aula2008;

public class ObjetoConta {
	
	public static void main(String[] args) {
		
		Fornecedor fornecedor1 = new Fornecedor();
		
		fornecedor1.setId(745);
		fornecedor1.setNomeFantasia("SESI");
		fornecedor1.setRazaoSocial("Serviço Socil da Indústria");
		fornecedor1.setEndereco("Rua Antonio Brunetti, Nº1360, Itapetininga - SP");
		fornecedor1.setEmail("sesi.itapetininga@portalsesisp.org.br");
		fornecedor1.setFone("3274-1596");
		fornecedor1.setCnpj("12.345.678/0001-95");
		fornecedor1.setInscricaoEstadual("123.456.789.110");
		
		fornecedor1.exibirFornecedor();
		
	}
	
	

}