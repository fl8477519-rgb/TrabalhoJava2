package app;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import excecao.NaoEncontradoException;
import excecao.ValidacaoException;
import modelo.Cliente;
import modelo.Loja;
import modelo.Produto;
import modelo.Venda;
import persistencia.Arquivos;
import persistencia.ClienteDao;
import persistencia.LojaDao;
import persistencia.ProdutoDao;
import persistencia.VendaDao;

public class Main {

	private static final Scanner SC = new Scanner(System.in);

	public static void main(String[] args) {
		try {
			Arquivos.inicializarDados();
			ClienteDao.carregar();
			ProdutoDao.carregar();
			LojaDao.carregar();
			VendaDao.carregar();
		} catch (IOException e) {
			System.out.println("Erro ao inicializar/carregar os dados: " + e.getMessage());
		}

		int opcao;
		do {
			mostrarMenuPrincipal();
			opcao = lerOpcao(0, 4, "Escolha uma opção: ");

			switch (opcao) {
			case 1:
				menuClientes();
				break;
			case 2:
				menuProdutos();
				break;
			case 3:
				menuLojas();
				break;
			case 4:
				menuVendas();
				break;
			case 0:
				System.out.println("Saindo do sistema...");
				break;
			default:
				System.out.println("Opção inválida!");
			}
		} while (opcao != 0);

		SC.close();
	}

	private static void mostrarMenuPrincipal() {
		System.out.println("------------\n"
				+ "1 - Clientes\n"
				+ "2 - Produtos\n"
				+ "3 - Lojas\n"
				+ "4 - Vendas\n"
				+ "0 - Sair");
	}

	private static void mostrarSubmenu(String titulo) {
		System.out.println(titulo);
		System.out.println("-------------\n"
				+ "1 - Cadastrar\n"
				+ "2 - Listar\n"
				+ "3 - Buscar\n"
				+ "4 - Atualizar\n"
				+ "5 - Remover\n"
				+ "0 - Voltar");
	}

	// ================= CLIENTES =================

	private static void menuClientes() {
		int opcao;
		do {
			mostrarSubmenu("CLIENTES");
			opcao = lerOpcao(0, 5, "Escolha uma opção: ");
			switch (opcao) {
			case 1:
				cadastrarCliente();
				break;
			case 2:
				listarClientes();
				break;
			case 3:
				buscarCliente();
				break;
			case 4:
				atualizarCliente();
				break;
			case 5:
				removerCliente();
				break;
			case 0:
				System.out.println("Voltando ao menu principal...");
				break;
			default:
				System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private static void cadastrarCliente() {
		try {
			System.out.println("\n--- Cadastro de Cliente ---");
			int id = Arquivos.lerId("clientes") + 1;
			System.out.print("Nome: ");
			String nome = SC.nextLine();
			System.out.print("CPF: ");
			String cpf = SC.nextLine();
			System.out.print("Telefone: ");
			String telefone = SC.nextLine();

			Cliente cliente = new Cliente(id, nome, cpf, telefone);
			ClienteDao.create(cliente);
			Arquivos.incrementarId("clientes");
			System.out.println("Cliente cadastrado com sucesso! ID: " + id);
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao cadastrar cliente: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro inesperado ao cadastrar cliente: " + e.getMessage());
		}
	}

	private static void listarClientes() {
		List<Cliente> clientes = ClienteDao.readAll();
		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado.");
		} else {
			System.out.println("\n--- Lista de Clientes ---");
			for (Cliente cliente : clientes) {
				System.out.println(cliente);
			}
		}
	}

	private static void buscarCliente() {
		try {
			int id = lerInteiro("Informe o ID do cliente: ");
			Cliente cliente = ClienteDao.readById(id);
			System.out.println("Cliente encontrado: " + cliente);
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao buscar cliente: " + e.getMessage());
		}
	}

	private static void atualizarCliente() {
		try {
			int id = lerInteiro("Informe o ID do cliente para atualizar: ");
			Cliente cliente = ClienteDao.readById(id);
			System.out.print("Novo nome: ");
			cliente.setNome(SC.nextLine());
			System.out.print("Novo CPF: ");
			cliente.setCpf(SC.nextLine());
			System.out.print("Novo telefone: ");
			cliente.setTelefone(SC.nextLine());

			ClienteDao.update(cliente);
			System.out.println("Cliente atualizado com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao atualizar cliente: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao atualizar cliente: " + e.getMessage());
		}
	}

	private static void removerCliente() {
		try {
			int id = lerInteiro("Informe o ID do cliente para remover: ");
			ClienteDao.delete(id);
			System.out.println("Cliente removido com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao remover cliente: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao remover cliente: " + e.getMessage());
		}
	}

	// ================= PRODUTOS =================

	private static void mostrarSubmenuProdutos() {
		System.out.println("PRODUTOS");
		System.out.println("-------------\n"
				+ "1 - Cadastrar\n"
				+ "2 - Listar todos\n"
				+ "3 - Buscar por ID\n"
				+ "4 - Atualizar\n"
				+ "5 - Remover\n"
				+ "6 - Filtrar por categoria\n"
				+ "0 - Voltar");
	}

	private static void menuProdutos() {
		int opcao;
		do {
			mostrarSubmenuProdutos();
			opcao = lerOpcao(0, 6, "Escolha uma opção: ");
			switch (opcao) {
			case 1:
				cadastrarProduto();
				break;
			case 2:
				listarProdutos();
				break;
			case 3:
				buscarProduto();
				break;
			case 4:
				atualizarProduto();
				break;
			case 5:
				removerProduto();
				break;
			case 6:
				listarProdutosPorCategoria();
				break;
			case 0:
				System.out.println("Voltando ao menu principal...");
				break;
			default:
				System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private static void cadastrarProduto() {
		try {
			System.out.println("\n--- Cadastro de Produto ---");
			int id = Arquivos.lerId("produtos") + 1;
			System.out.print("Nome: ");
			String nome = SC.nextLine();
			System.out.print("Categoria: ");
			String categoria = SC.nextLine();
			System.out.print("Tamanho: ");
			String tamanho = SC.nextLine();
			double preco = lerDouble("Preço: ");
			int quantidade = lerInteiro("Quantidade em estoque: ");

			Produto produto = new Produto(id, nome, categoria, tamanho, preco, quantidade);
			ProdutoDao.create(produto);
			Arquivos.incrementarId("produtos");
			System.out.println("Produto cadastrado com sucesso! ID: " + id);
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao cadastrar produto: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro inesperado ao cadastrar produto: " + e.getMessage());
		}
	}

	private static void listarProdutos() {
		List<Produto> produtos = ProdutoDao.readAll();
		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado.");
		} else {
			System.out.println("\n--- Lista de Produtos ---");
			for (Produto p : produtos) {
				System.out.println(p);
			}
		}
	}

	private static void buscarProduto() {
		try {
			int id = lerInteiro("Informe o ID do produto: ");
			Produto produto = ProdutoDao.readById(id);
			System.out.println("Produto encontrado: " + produto);
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao buscar produto: " + e.getMessage());
		}
	}

	private static void atualizarProduto() {
		try {
			int id = lerInteiro("Informe o ID do produto para atualizar: ");
			Produto produto = ProdutoDao.readById(id);
			System.out.print("Novo nome: ");
			produto.setNome(SC.nextLine());
			System.out.print("Nova categoria: ");
			produto.setCategoria(SC.nextLine());
			System.out.print("Novo tamanho: ");
			produto.setTamanho(SC.nextLine());
			produto.setPreco(lerDouble("Novo preço: "));
			produto.setQuantidadeEstoque(lerInteiro("Nova quantidade em estoque: "));

			ProdutoDao.update(produto);
			System.out.println("Produto atualizado com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao atualizar produto: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao atualizar produto: " + e.getMessage());
		}
	}

	private static void removerProduto() {
		try {
			int id = lerInteiro("Informe o ID do produto para remover: ");
			ProdutoDao.delete(id);
			System.out.println("Produto removido com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao remover produto: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao remover produto: " + e.getMessage());
		}
	}

	private static void listarProdutosPorCategoria() {
		System.out.print("Informe a categoria desejada: ");
		String categoriaBusca = SC.nextLine().trim();

		List<Produto> produtos = ProdutoDao.readAll();
		boolean encontrou = false;

		System.out.println("\n--- Produtos da Categoria: " + categoriaBusca + " ---");
		for (Produto p : produtos) {
			if (p.getCategoria() != null && p.getCategoria().equalsIgnoreCase(categoriaBusca)) {
				System.out.println(p);
				encontrou = true;
			}
		}

		if (!encontrou) {
			System.out.println("Nenhum produto encontrado nesta categoria.");
		}
	}

	// ================= LOJAS =================

	private static void menuLojas() {
		int opcao;
		do {
			mostrarSubmenu("LOJAS");
			opcao = lerOpcao(0, 5, "Escolha uma opção: ");
			switch (opcao) {
			case 1:
				cadastrarLoja();
				break;
			case 2:
				listarLojas();
				break;
			case 3:
				buscarLoja();
				break;
			case 4:
				atualizarLoja();
				break;
			case 5:
				removerLoja();
				break;
			case 0:
				System.out.println("Voltando ao menu principal...");
				break;
			default:
				System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private static void cadastrarLoja() {
		try {
			System.out.println("\n--- Cadastro de Loja ---");
			int id = Arquivos.lerId("lojas") + 1;
			System.out.print("Nome: ");
			String nome = SC.nextLine();
			System.out.print("Endereço: ");
			String endereco = SC.nextLine();

			Loja loja = new Loja(id, nome, endereco);
			LojaDao.create(loja);
			Arquivos.incrementarId("lojas");
			System.out.println("Loja cadastrada com sucesso! ID: " + id);
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao cadastrar loja: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro inesperado ao cadastrar loja: " + e.getMessage());
		}
	}

	private static void listarLojas() {
		List<Loja> lojas = LojaDao.readAll();
		if (lojas.isEmpty()) {
			System.out.println("Nenhuma loja cadastrada.");
		} else {
			System.out.println("\n--- Lista de Lojas ---");
			for (Loja l : lojas) {
				System.out.println(l);
			}
		}
	}

	private static void buscarLoja() {
		try {
			int id = lerInteiro("Informe o ID da loja: ");
			Loja loja = LojaDao.readById(id);
			System.out.println("Loja encontrada: " + loja);
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao buscar loja: " + e.getMessage());
		}
	}

	private static void atualizarLoja() {
		try {
			int id = lerInteiro("Informe o ID da loja para atualizar: ");
			Loja loja = LojaDao.readById(id);
			System.out.print("Novo nome: ");
			loja.setNome(SC.nextLine());
			System.out.print("Novo endereço: ");
			loja.setEndereco(SC.nextLine());

			LojaDao.update(loja);
			System.out.println("Loja atualizada com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao atualizar loja: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao atualizar loja: " + e.getMessage());
		}
	}

	private static void removerLoja() {
		try {
			int id = lerInteiro("Informe o ID da loja para remover: ");
			LojaDao.delete(id);
			System.out.println("Loja removida com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao remover loja: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao remover loja: " + e.getMessage());
		}
	}

	// ================= VENDAS =================

	private static void mostrarSubmenuVendas() {
		System.out.println("VENDAS");
		System.out.println("-------------\n"
				+ "1 - Cadastrar\n"
				+ "2 - Listar todas\n"
				+ "3 - Buscar por ID\n"
				+ "4 - Atualizar\n"
				+ "5 - Remover\n"
				+ "6 - Calcular total das vendas\n"
				+ "7 - Relatório: Vendas por cliente\n"
				+ "8 - Relatório: Vendas por loja\n"
				+ "0 - Voltar");
	}

	private static void menuVendas() {
		int opcao;
		do {
			mostrarSubmenuVendas();
			opcao = lerOpcao(0, 8, "Escolha uma opção: ");
			switch (opcao) {
			case 1:
				cadastrarVenda();
				break;
			case 2:
				listarVendas();
				break;
			case 3:
				buscarVenda();
				break;
			case 4:
				atualizarVenda();
				break;
			case 5:
				removerVenda();
				break;
			case 6:
				calcularTotalVendas();
				break;
			case 7:
				listarVendasPorCliente();
				break;
			case 8:
				listarVendasPorLoja();
				break;
			case 0:
				System.out.println("Voltando ao menu principal...");
				break;
			default:
				System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private static void cadastrarVenda() {
		try {
			System.out.println("\n--- Cadastro de Venda ---");
			if (ClienteDao.readAll().isEmpty() || ProdutoDao.readAll().isEmpty()) {
				System.out.println("É necessário ter pelo menos um cliente e um produto cadastrados.");
				return;
			}

			int id = Arquivos.lerId("vendas") + 1;
			int idCliente = lerInteiro("ID do cliente: ");
			Cliente cliente = ClienteDao.readById(idCliente);

			int idProduto = lerInteiro("ID do produto: ");
			Produto produto = ProdutoDao.readById(idProduto);

			int idLoja = lerInteiro("ID da loja (0 para nenhuma): ");
			Loja loja = null;
			if (idLoja > 0) {
				try {
					loja = LojaDao.readById(idLoja);
				} catch (NaoEncontradoException e) {
					System.out.println("Loja não encontrada. A venda será registrada sem loja.");
				}
			}

			Venda venda = new Venda(id, cliente, produto, loja);
			VendaDao.create(venda);
			Arquivos.incrementarId("vendas");
			System.out.println("Venda cadastrada com sucesso! ID: " + id);
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao cadastrar venda: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro inesperado ao cadastrar venda: " + e.getMessage());
		}
	}

	private static void listarVendas() {
		List<Venda> vendas = VendaDao.readAll();
		if (vendas.isEmpty()) {
			System.out.println("Nenhuma venda cadastrada.");
		} else {
			System.out.println("\n--- Lista de Vendas ---");
			for (Venda venda : vendas) {
				System.out.println(venda);
			}
		}
	}

	private static void buscarVenda() {
		try {
			int id = lerInteiro("Informe o ID da venda: ");
			Venda venda = VendaDao.readById(id);
			System.out.println("Venda encontrada: " + venda);
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao buscar venda: " + e.getMessage());
		}
	}

	private static void atualizarVenda() {
		try {
			int id = lerInteiro("Informe o ID da venda para atualizar: ");
			Venda venda = VendaDao.readById(id);

			int idCliente = lerInteiro("Novo ID do cliente: ");
			Cliente cliente = ClienteDao.readById(idCliente);

			int idProduto = lerInteiro("Novo ID do produto: ");
			Produto produto = ProdutoDao.readById(idProduto);

			int idLoja = lerInteiro("Novo ID da loja (0 para nenhuma): ");
			Loja loja = null;
			if (idLoja > 0) {
				try {
					loja = LojaDao.readById(idLoja);
				} catch (NaoEncontradoException e) {
					System.out.println("Loja não encontrada. A venda será registrada sem loja.");
				}
			}

			venda.setCliente(cliente);
			venda.setProduto(produto);
			venda.setLoja(loja);

			VendaDao.update(venda);
			System.out.println("Venda atualizada com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao atualizar venda: " + e.getMessage());
		} catch (ValidacaoException e) {
			System.out.println("Erro de validação: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao atualizar venda: " + e.getMessage());
		}
	}

	private static void removerVenda() {
		try {
			int id = lerInteiro("Informe o ID da venda para remover: ");
			VendaDao.delete(id);
			System.out.println("Venda removida com sucesso!");
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println("Erro de arquivo ao remover venda: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao remover venda: " + e.getMessage());
		}
	}

	private static void calcularTotalVendas() {
		List<Venda> vendas = VendaDao.readAll();
		double total = 0.0;
		for (Venda venda : vendas) {
			if (venda != null && venda.getProduto() != null) {
				total += venda.getProduto().getPreco();
			}
		}
		System.out.println("Total das vendas: R$ " + String.format("%.2f", total));
	}

	private static void listarVendasPorCliente() {
		try {
			int idCliente = lerInteiro("Informe o ID do cliente: ");
			Cliente cliente = ClienteDao.readById(idCliente);

			List<Venda> vendas = VendaDao.readAll();
			double totalCliente = 0.0;
			boolean encontrou = false;

			System.out.println("\n--- Histórico de Vendas: " + cliente.getNome() + " ---");
			for (Venda venda : vendas) {
				if (venda.getCliente() != null && venda.getCliente().getId() == idCliente) {
					System.out.println(venda);
					if (venda.getProduto() != null) {
						totalCliente += venda.getProduto().getPreco();
					}
					encontrou = true;
				}
			}

			if (!encontrou) {
				System.out.println("Nenhuma venda encontrada para este cliente.");
			} else {
				System.out.println("Total gasto pelo cliente: R$ " + String.format("%.2f", totalCliente));
			}
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao gerar relatório por cliente: " + e.getMessage());
		}
	}

	private static void listarVendasPorLoja() {
		try {
			int idLoja = lerInteiro("Informe o ID da loja: ");
			Loja loja = LojaDao.readById(idLoja);

			List<Venda> vendas = VendaDao.readAll();
			double totalLoja = 0.0;
			boolean encontrou = false;

			System.out.println("\n--- Relatório de Vendas da Loja: " + loja.getNome() + " ---");
			for (Venda venda : vendas) {
				if (venda.getLoja() != null && venda.getLoja().getId() == idLoja) {
					System.out.println(venda);
					if (venda.getProduto() != null) {
						totalLoja += venda.getProduto().getPreco();
					}
					encontrou = true;
				}
			}

			if (!encontrou) {
				System.out.println("Nenhuma venda registrada para esta loja.");
			} else {
				System.out.println("Total faturado pela loja: R$ " + String.format("%.2f", totalLoja));
			}
		} catch (NaoEncontradoException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro ao gerar relatório por loja: " + e.getMessage());
		}
	}

	// ================= UTILITÁRIOS DE ENTRADA =================

	private static int lerOpcao(int minimo, int maximo, String mensagem) {
		while (true) {
			int opcao = lerInteiro(mensagem);
			if (opcao >= minimo && opcao <= maximo) {
				return opcao;
			}
			System.out.println("Opção inválida! Informe um valor entre " + minimo + " e " + maximo + ".");
		}
	}

	private static int lerInteiro(String mensagem) {
		while (true) {
			try {
				System.out.print(mensagem);
				int valor = SC.nextInt();
				SC.nextLine();
				return valor;
			} catch (InputMismatchException e) {
				System.out.println("Entrada inválida! Digite um número inteiro.");
				SC.nextLine();
			}
		}
	}

	private static double lerDouble(String mensagem) {
		while (true) {
			try {
				System.out.print(mensagem);
				double valor = SC.nextDouble();
				SC.nextLine();
				return valor;
			} catch (InputMismatchException e) {
				System.out.println("Entrada inválida! Digite um número válido (ex.: 10,5 ou 10.5 conforme locale).");
				SC.nextLine();
			}
		}
	}
}