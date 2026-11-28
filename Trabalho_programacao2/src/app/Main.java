package app;

import java.util.List;
import java.util.Scanner;

import modelo.Cliente;
import modelo.Produto;
import modelo.Venda;
import persistencia.Arquivos;
import persistencia.ClienteDao;
import persistencia.ProdutoDao;
import persistencia.VendaDao;

public class Main {

	public static void main(String[] args) {
		int opcao;
		Scanner sc = new Scanner(System.in);
		do {
			menuPrincipal();
			opcao = sc.nextInt();
			switch (opcao) {
				case 1:// clientes
					controllerCliente();
					break;
				case 2:// produtos
					controllerProduto();
					break;
				case 3:// vendas
					controllerVenda();
					break;
				case 4:// Resetar ou inicializar a loja
					Arquivos.resetarInicializarLoja();
					break;
				case 5:// Saída
					System.out.println("Saindo...");
					break;
				default:
					System.out.println("Opção inválida! ");
			}
		} while (opcao != 5);

	}

	// ------------------------ CLIENTES ------------------------

	private static void controllerCliente() {
		Scanner sc = new Scanner(System.in);
		int opcao;
		do {
			System.out.println("CLIENTES");
			menuSecundario();
			opcao = sc.nextInt();
			switch (opcao) {
				case 1:// cadastrar
					Cliente cliente = preencheCliente();
					if (ClienteDao.salvar(cliente)) {
						Arquivos.incrementaId("clientes");
						System.out.println("Cliente salvo com sucesso!");
					} else
						System.out.println("Falha ao salvar o cliente!");
					break;
				case 2:// listar
					List<Cliente> clientes = ClienteDao.listar();
					imprimeClientes(clientes);
					break;
				case 3:// buscar
					System.out.print("Id do cliente: ");
					int idBusca = sc.nextInt();
					// busca recursiva na lista
					Cliente achado = buscaRecursiva(ClienteDao.listar(), idBusca, 0);
					if (achado == null) {
						System.out.println("Cliente não encontrado!");
					} else {
						System.out.println(achado.toString());
					}
					break;
				case 4:// atualizar
					System.out.print("Id do cliente que quer atualizar: ");
					int idAtualiza = sc.nextInt();
					if (ClienteDao.buscaPorId(idAtualiza) == null) {
						System.out.println("Cliente não encontrado!");
					} else {
						System.out.println("Digite os novos dados:");
						Cliente novo = preencheCliente();
						novo.setId(idAtualiza);// mantém o mesmo id
						if (ClienteDao.atualizar(novo)) {
							System.out.println("Cliente atualizado!");
						} else
							System.out.println("Falha ao atualizar!");
					}
					break;
				case 5:// deletar
					System.out.print("Id do cliente que quer deletar: ");
					int idDeleta = sc.nextInt();
					if (ClienteDao.deletar(idDeleta)) {
						System.out.println("Cliente deletado!");
					} else
						System.out.println("Não foi possível deletar!");
					break;
				case 6:// voltar
					break;
				default:
					System.out.println("Opção inválida!");

			}
		} while (opcao != 6);
	}// fim controllerCliente

	private static void imprimeClientes(List<Cliente> clientes) {
		for (Cliente c : clientes) {
			System.out.println(c.toString());
		}
	}

	private static Cliente preencheCliente() {
		Scanner sc = new Scanner(System.in);
		Cliente c = new Cliente();

		int idCliente = Arquivos.lerId("clientes");// puxa automático
		idCliente++;
		c.setId(idCliente);
		System.out.print("Nome: ");
		c.setNome(sc.nextLine());

		String cpf;
		do {
			System.out.print("CPF (11 dígitos): ");
			cpf = sc.nextLine();
		} while (cpf.length() != 11);
		c.setCpf(cpf);

		String telefone;
		do {
			System.out.print("Telefone (11 dígitos): ");
			telefone = sc.nextLine();
		} while (telefone.length() != 11);
		c.setTelefone(telefone);

		return c;// retorna o cliente c preenchido
	}

	// busca recursiva: olha a posição i, se não for chama de novo na i+1
	private static Cliente buscaRecursiva(List<Cliente> lista, int id, int i) {
		if (i >= lista.size()) {
			return null;
		}
		if (lista.get(i).getId() == id) {
			return lista.get(i);
		}
		return buscaRecursiva(lista, id, i + 1);
	}

	// ------------------------ PRODUTOS ------------------------

	private static void controllerProduto() {
		Scanner sc = new Scanner(System.in);
		int opcao;
		do {
			System.out.println("PRODUTOS");
			menuSecundario();
			opcao = sc.nextInt();
			switch (opcao) {
				case 1:// cadastrar
					Produto produto = preencheProduto();
					if (ProdutoDao.salvar(produto)) {
						Arquivos.incrementaId("produtos");
						System.out.println("Produto salvo com sucesso!");
					} else
						System.out.println("Falha ao salvar o produto!");
					break;
				case 2:// listar
					List<Produto> produtos = ProdutoDao.listar();
					imprimeProdutos(produtos);
					break;
				case 3:// buscar
					System.out.print("Id do produto: ");
					int idBusca = sc.nextInt();
					Produto achado = ProdutoDao.buscaPorId(idBusca);
					if (achado == null) {
						System.out.println("Produto não encontrado!");
					} else {
						System.out.println(achado.toString());
					}
					break;
				case 4:// atualizar
					System.out.print("Id do produto que quer atualizar: ");
					int idAtualiza = sc.nextInt();
					if (ProdutoDao.buscaPorId(idAtualiza) == null) {
						System.out.println("Produto não encontrado!");
					} else {
						System.out.println("Digite os novos dados:");
						Produto novo = preencheProduto();
						novo.setId(idAtualiza);// mantém o mesmo id
						if (ProdutoDao.atualizar(novo)) {
							System.out.println("Produto atualizado!");
						} else
							System.out.println("Falha ao atualizar!");
					}
					break;
				case 5:// deletar
					System.out.print("Id do produto que quer deletar: ");
					int idDeleta = sc.nextInt();
					if (ProdutoDao.deletar(idDeleta)) {
						System.out.println("Produto deletado!");
					} else
						System.out.println("Não foi possível deletar!");
					break;
				case 6:// voltar
					break;
				default:
					System.out.println("Opção inválida!");

			}
		} while (opcao != 6);
	}// fim controllerProduto

	private static void imprimeProdutos(List<Produto> produtos) {
		for (Produto p : produtos) {
			System.out.println(p.toString());
		}
	}

	private static Produto preencheProduto() {
		Scanner sc = new Scanner(System.in);
		Produto p = new Produto();

		int idProduto = Arquivos.lerId("produtos");// puxa automático
		idProduto++;
		p.setId(idProduto);
		System.out.print("Nome: ");
		p.setNome(sc.nextLine());
		System.out.print("Categoria: ");
		p.setCategoria(sc.nextLine());
		System.out.print("Tamanho: ");
		p.setTamanho(sc.nextLine());
		System.out.print("Preço: ");
		p.setPreco(Double.parseDouble(sc.nextLine().replace(",", ".")));
		System.out.print("Quantidade em estoque: ");
		p.setQuantidadeEstoque(Integer.parseInt(sc.nextLine()));

		return p;// retorna o produto p preenchido
	}

	// ------------------------ VENDAS ------------------------

	private static void controllerVenda() {
		Scanner sc = new Scanner(System.in);
		int opcao;
		do {
			System.out.println("VENDAS");
			menuSecundario();
			opcao = sc.nextInt();
			switch (opcao) {
				case 1:// cadastrar
					Venda venda = preencheVenda();
					if (venda != null) {
						if (VendaDao.salvar(venda)) {
							Arquivos.incrementaId("vendas");
							System.out.println("Venda salva com sucesso!");
						} else
							System.out.println("Falha ao salvar a venda!");
					}
					break;
				case 2:// listar
					List<Venda> vendas = VendaDao.listar();
					imprimeVendas(vendas);
					break;
				case 3:// buscar
					System.out.print("Id da venda: ");
					int idBusca = sc.nextInt();
					Venda achada = VendaDao.buscaPorId(idBusca);
					if (achada == null) {
						System.out.println("Venda não encontrada!");
					} else {
						System.out.println(achada.toString());
					}
					break;
				case 4:// atualizar
					System.out.print("Id da venda que quer atualizar: ");
					int idAtualiza = sc.nextInt();
					if (VendaDao.buscaPorId(idAtualiza) == null) {
						System.out.println("Venda não encontrada!");
					} else {
						System.out.println("Digite os novos dados:");
						Venda nova = preencheVenda();
						if (nova != null) {
							nova.setId(idAtualiza);// mantém o mesmo id
							if (VendaDao.atualizar(nova)) {
								System.out.println("Venda atualizada!");
							} else
								System.out.println("Falha ao atualizar!");
						}
					}
					break;
				case 5:// deletar
					System.out.print("Id da venda que quer deletar: ");
					int idDeleta = sc.nextInt();
					if (VendaDao.deletar(idDeleta)) {
						System.out.println("Venda deletada!");
					} else
						System.out.println("Não foi possível deletar!");
					break;
				case 6:// voltar
					break;
				default:
					System.out.println("Opção inválida!");

			}
		} while (opcao != 6);
	}// fim controllerVenda

	private static void imprimeVendas(List<Venda> vendas) {
		for (Venda v : vendas) {
			System.out.println(v.toString());
		}
	}

	private static Venda preencheVenda() {
		Scanner sc = new Scanner(System.in);

		System.out.print("Id do cliente: ");
		Cliente cliente = ClienteDao.buscaPorId(sc.nextInt());
		if (cliente == null) {
			System.out.println("Cliente não encontrado! Venda cancelada.");
			return null;
		}

		System.out.print("Id do produto: ");
		Produto produto = ProdutoDao.buscaPorId(sc.nextInt());
		if (produto == null) {
			System.out.println("Produto não encontrado! Venda cancelada.");
			return null;
		}

		Venda v = new Venda();
		int idVenda = Arquivos.lerId("vendas");// puxa automático
		idVenda++;
		v.setId(idVenda);
		v.setCliente(cliente);
		v.setProduto(produto);

		return v;
	}

	public static void menuPrincipal() {
		System.out.println("------------\n"
				+ "1 - Clientes\n"
				+ "2 - Produtos\n"
				+ "3 - Vendas\n"
				+ "4 - Resetar\n"
				+ "5 - Sair");
	}

	public static void menuSecundario() {
		System.out.println("-------------\n"
				+ "1 - Cadastrar\n"
				+ "2 - Listar\n"
				+ "3 - Buscar \n"
				+ "4 - Atualizar\n"
				+ "5 - Deletar\n"
				+ "6 - Voltar");
	}
}