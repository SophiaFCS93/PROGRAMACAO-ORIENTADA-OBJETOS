
package Leilaao;

//Uma nova oferta, denominada lance, só será aceita se for maior do que o último lance feito para o produto em leilão.
//Em um leilão podem existir “n” produtos que podem receber vários lances;
//Um produto é caracterizado apenas por uma descrição e pelo maior lance recebido;

public class Produto {
	private String descricao;
	private Lance maiorLance;
	
	public Produto() {
		descricao = "";
		maiorLance = new Lance();
	}

	public Produto(String descricao, Lance maiorLance) {
		this.descricao = descricao;
		this.maiorLance = maiorLance;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Lance getMaiorLance() {
		return maiorLance;
	}

	public void setMaiorLance(Lance lance) {
		if (lance.getValor()!=0 && lance.getValor() >= maiorLance.getValor() && !(lance.getPessoa().getNome().equals("") || lance.getPessoa().getContato().equals("")))
			maiorLance = lance;
	}
}
