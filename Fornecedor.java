package Aula2008;

public class Fornecedor {

	String id;
    String razaoSocial;
    String nomeFantasia;
    String cnpj;
    String endereco;
    String fone;
    String email;
    String inscricaoEstadual;
    
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getRazaoSocial() {
		return razaoSocial;
	}
	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}
	public String getNomeFantasia() {
		return nomeFantasia;
	}
	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}
	public String getCnpj() {
		return cnpj;
	}
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public String getFone() {
		return fone;
	}
	public void setFone(String fone) {
		this.fone = fone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getInscricaoEstadual() {
		return inscricaoEstadual;
	}
	public void setInscricaoEstadual(String inscricaoEstadual) {
		this.inscricaoEstadual = inscricaoEstadual;
	}
	
	public void fornecerProduto(String produto) {
        System.out.println("O fornecedor " + nomeFantasia + " está fornecendo: " + produto);
    }
	public void exibirFornecedor() {
		System.out.println("");
		System.out.println("O ID da empresa é: " + id);
		System.out.println("A Razão Social da empresa é: " + razaoSocial);
		System.out.println("O nome de fantasia da empresa é: " + nomeFantasia);
		System.out.println("O CPNJ da empresa é: " + cnpj);
		System.out.println("O endereço da empresa é: " + endereco);
		System.out.println("O telfone da empresa é: " + fone);
		System.out.println("O email da empresa é: " +  email);
		System.out.println("A inscrição estadual da empresa é: " + inscricaoEstadual);
	}

    public void atualizarEndereco(String novoEndereco) {
        this.endereco = novoEndereco;
        System.out.println("Endereço atualizado para: " + novoEndereco);
    }

    public void enviarEmail(String mensagem) {
        System.out.println("Enviando email para " + email + ": " + mensagem);
    }

    public void mostrarContato() {
        System.out.println("Contato do fornecedor " + nomeFantasia + ": " + fone + " | " + email);
    }
}