package modelo;


import java.io.Serializable;

public class Produto implements Serializable {
	
	private int id;
	
	private String nome;
	
	private String categoria;
	
	private String tamanho;
	
	private double preco;
	
	private int quantidadeEstoque;

	
	public Produto() {
	}

	
	public Produto(int id, String nome, String categoria, String tamanho, double preco, int quantidadeEstoque) {
		this.id = id;
		this.nome = nome;
		this.categoria = categoria;
		this.tamanho = tamanho;
		this.preco = preco;
		this.quantidadeEstoque = quantidadeEstoque;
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

	
	public String getCategoria() {
		return categoria;
	}

	
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	
	public String getTamanho() {
		return tamanho;
	}

	
	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	
	public double getPreco() {
		return preco;
	}

	
	public void setPreco(double preco) {
		this.preco = preco;
	}

	
	public int getQuantidadeEstoque() {
		return quantidadeEstoque;
	}

	
	public void setQuantidadeEstoque(int quantidadeEstoque) {
		this.quantidadeEstoque = quantidadeEstoque;
	}

	
	@Override
	public String toString() {
		return "Produto [id=" + id + ", nome=" + nome + ", categoria=" + categoria + ", tamanho=" + tamanho
				+ ", preco=" + preco + ", quantidadeEstoque=" + quantidadeEstoque + "]";
	}
}
