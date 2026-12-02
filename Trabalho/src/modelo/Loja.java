package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class Loja  implements Serializable {
	
	private int id;
	
	private String nome;
	
	private String endereco;
	
	private List<Produto> produtos;

	
	public Loja() {
		this.produtos = new ArrayList<Produto>();
	}

	
	public Loja(int id, String nome, String endereco) {
		this.id = id;
		this.nome = nome;
		this.endereco = endereco;
		this.produtos = new ArrayList<Produto>();
	}

	
	public void adicionarProduto(Produto produto) {
		if (produto != null && !produtos.contains(produto)) {
			produtos.add(produto);
		}
	}

	
	public Produto buscarProduto(int indice) {
		return produtos.get(indice);
	}

	
	public int getId() {
		return id;
	}

	
	public void setId(int id) {
		this.id = id;
	}

	
	public String getNome() {
		return nome;
	}

	
	public void setNome(String nome) {
		this.nome = nome;
	}

	
	public String getEndereco() {
		return endereco;
	}

	
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	
	public List<Produto> getProdutos() {
		return produtos;
	}

	
	public void setProdutos(List<Produto> produtos) {
		this.produtos = produtos;
	}

	
	@Override
	public String toString() {
		return "Loja [id=" + id + ", nome=" + nome + ", endereco=" + endereco + "]";
	}
}
