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

import modelo.Produto;

public class ProdutoDao {
	public static boolean salvar(Produto produto) {
		try {
			// verifica se a pasta existe
			File pasta = new File(Arquivos.raizProdutos);

			// cria a pasta se não existir
			if (!pasta.exists()) {
				pasta.mkdirs();
			}

			ObjectOutputStream out = new ObjectOutputStream(
					new FileOutputStream(
							Arquivos.raizProdutos + produto.getId() + ".txt"));
			out.writeObject(produto);// grava no arquivo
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
	public static List<Produto> listar() {
		List<Produto> lista = new ArrayList<Produto>();
		File dir = new File(Arquivos.raizProdutos); // pasta
		String[] arquivos = dir.list();
		if (arquivos == null) {
			return lista;
		}
		for (String arquivo : arquivos) {
			Produto produto = leArquivoProduto(arquivo);
			if (produto != null) {
				lista.add(produto);
			}
		}
		return lista;
	}

	private static Produto leArquivoProduto(String arquivo) {
		Produto produto = null;
		try {
			ObjectInputStream in = new ObjectInputStream(
					new FileInputStream(Arquivos.raizProdutos + arquivo));
			try {
				produto = (Produto) in.readObject();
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
		return produto;
	}

	public static boolean deletar(int id) {
		File arquivo = new File(Arquivos.raizProdutos + id + ".txt");
		return arquivo.delete();
	}

	public static boolean atualizar(Produto produto) {
		return salvar(produto);
	}

	public static Produto buscaPorId(int id) {
		File arquivo = new File(Arquivos.raizProdutos + id + ".txt");
		if (!arquivo.exists()) {
			return null;
		}
		return leArquivoProduto(id + ".txt");

	}
}