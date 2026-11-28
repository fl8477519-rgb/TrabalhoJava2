package persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import excecao.NaoEncontradoException;
import excecao.ValidacaoException;
import modelo.Cliente;
import modelo.Loja;
import modelo.Produto;
import modelo.Venda;

public class VendaDao {
	
	public static boolean salvar(Venda v) {
		try {
			ObjectOutputStream out = new ObjectOutputStream(
					new FileOutputStream(
							Arquivos.raizVendas + v.getId() + ".txt"));
			out.writeObject(v); // grava no arquivo individual
			out.close();
		} catch (FileNotFoundException e) {
			System.out.println("arquivo não encontrado");			
			e.printStackTrace();
			return false;
		} catch (IOException e) {	
			System.out.println("Falha ao acessar o arquivo");
			e.printStackTrace();
			return false;
		}
		return true;	
	}
	
	public static List<Venda> listar() {
		List<Venda> vendas = new ArrayList<Venda>();
		File dir = new File(Arquivos.raizVendas); // pasta de vendas
		String[] arquivos = dir.list();
		if (arquivos != null) {
			for (String arquivo : arquivos) {
				if (arquivo.endsWith(".txt")) {
					Venda v = leArquivoVenda(arquivo);
					if (v != null) {
						vendas.add(v);
					}
				}
			}
		}
		return vendas;
	}

	private static Venda leArquivoVenda(String arquivo) {
		Venda v = null;
		try {
			ObjectInputStream in = new ObjectInputStream(
					new FileInputStream(Arquivos.raizVendas + arquivo));
			try {
				v = (Venda) in.readObject();
			} catch (ClassNotFoundException e) {
				System.out.println("Classe não encontrada!");
				e.printStackTrace();
			}
			in.close();
		} catch (FileNotFoundException e) {
			System.out.println("Arquivo não encontrado");
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Falha ao acessar arquivo");
			e.printStackTrace();
		}
		return v;
	}

	public static void create(Venda venda) throws ValidacaoException {
		validar(venda);
		salvar(venda);
	}

	public static Venda readById(int id) throws NaoEncontradoException {
		Venda encontrada = buscaPorId(id);
		if (encontrada == null) {
			throw new NaoEncontradoException("Venda com ID " + id + " não encontrada.");
		}
		return encontrada;
	}

	public static void update(Venda vendaAtualizada) throws ValidacaoException {
		validar(vendaAtualizada);
		salvar(vendaAtualizada);
	}

	public static boolean deletar(int id) {
		File arquivo = new File(Arquivos.raizVendas + id + ".txt");
		return arquivo.delete();
	}
	
	public static void delete(int id) throws NaoEncontradoException {
		readById(id);
		deletar(id);
	}

	public static Venda buscaPorId(int id) {
		return leArquivoVenda(id + ".txt");
	}

	private static void validar(Venda venda) throws ValidacaoException {
		if (venda == null) {
			throw new ValidacaoException("Venda inválida.");
		}
		if (venda.getId() <= 0) {
			throw new ValidacaoException("ID da venda deve ser maior que zero.");
		}
		if (venda.getCliente() == null) {
			throw new ValidacaoException("Cliente da venda é obrigatório.");
		}
		if (venda.getProduto() == null) {
			throw new ValidacaoException("Produto da venda é obrigatório.");
		}
	}
}