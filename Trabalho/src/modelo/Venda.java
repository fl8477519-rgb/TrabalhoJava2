package modelo;


import java.io.Serializable;

public class Venda implements Serializable {
	
	private int id;
	
	private Cliente cliente;
	
	private Produto produto;
	
	private Loja loja;

	
	public Venda() {
	}

	
	public Venda(int id, Cliente cliente, Produto produto, Loja loja) {
		this.id = id;
		this.cliente = cliente;
		this.produto = produto;
		this.loja = loja;
	}

	
	public int getId() {
		return id;
	}

	
	public void setId(int id) {
		this.id = id;
	}

	
	public Cliente getCliente() {
		return cliente;
	}

	
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	
	public Produto getProduto() {
		return produto;
	}

	
	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	
	public Loja getLoja() {
		return loja;
	}

	
	public void setLoja(Loja loja) {
		this.loja = loja;
	}

	
	@Override
	public String toString() {
		String nomeCliente = (cliente != null) ? cliente.getNome() + " (ID " + cliente.getId() + ")" : "N/A";
		String nomeProduto = (produto != null) ? produto.getNome() + " (ID " + produto.getId() + ")" : "N/A";
		String nomeLoja = (loja != null) ? loja.getNome() + " (ID " + loja.getId() + ")" : "Sem loja";
		return "Venda [id=" + id + ", cliente=" + nomeCliente + ", produto=" + nomeProduto + ", loja=" + nomeLoja + "]";
	}
}
