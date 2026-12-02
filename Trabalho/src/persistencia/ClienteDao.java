package persistencia;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import modelo.Cliente;

public class ClienteDao implements Serializable {
	public static boolean salvar(Cliente cliente) {
		try {
			// Verifica se a pasta existe
			File pasta = new File(Arquivos.raizClientes);
			// Cria a pasta caso não exista
			if (!pasta.exists()) {
				pasta.mkdirs();
			}
			// Usa a classe File para garantir a separação correta do diretório e arquivo
			File arquivoCliente = new File(pasta, cliente.getId() + ".txt");
			// Salva o cliente
			ObjectOutputStream out = new ObjectOutputStream(
					new FileOutputStream(arquivoCliente)
			);
			out.writeObject(cliente);
			out.close();

		} catch (FileNotFoundException e) {
			System.out.println("Arquivo não encontrado");
			e.printStackTrace();
			return false;

		} catch (IOException e) {
			System.out.println("Falha ao acessar o arquivo");
			e.printStackTrace();
			return false;
		}

		return true;
	}

	public static List<Cliente> listar() {
		List<Cliente> lista = new ArrayList<>();
		File dir = new File(Arquivos.raizClientes); // pasta

		// Verifica se o diretório existe ou está vazio para evitar NullPointerException
		if (!dir.exists() || dir.list() == null) {
			return lista;
		}
		String[] arquivos = dir.list();
		for (String arquivo : arquivos) {
			// Processa apenas arquivos .txt
			if (arquivo.endsWith(".txt")) {
				Cliente cliente = leArquivoCliente(arquivo);
				if (cliente != null) {
					lista.add(cliente);
				}
			}
		}
		return lista;
	}
	private static Cliente leArquivoCliente(String arquivo) {
		Cliente cliente = null;
		try {
			File arquivoCliente = new File(Arquivos.raizClientes, arquivo);
			ObjectInputStream in = new ObjectInputStream(
					new FileInputStream(arquivoCliente));
			try {
				cliente = (Cliente) in.readObject();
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
		return cliente;
	}
	public static boolean deletar(int id) {
		File arquivo = new File(Arquivos.raizClientes, id + ".txt");
		return arquivo.delete();
	}

	public static boolean atualizar(Cliente cliente) {
		return salvar(cliente);
	}

	public static Cliente buscaPorId(int id) {
		File arquivo = new File(Arquivos.raizClientes, id + ".txt");
		if (!arquivo.exists()) {
			return null;
		}
		return leArquivoCliente(id + ".txt");
	}
}