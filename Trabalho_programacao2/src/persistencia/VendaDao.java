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

import modelo.Venda;

public class VendaDao {
	public static boolean salvar(Venda venda) {

			try {
				// Verifica se a pasta existe
				File pasta = new File(Arquivos.raizVendas);

				// Cria a pasta caso não exista
				if (!pasta.exists()) {
					pasta.mkdirs();
				}

				// Salva o cliente
				ObjectOutputStream out = new ObjectOutputStream(
						new FileOutputStream(
								Arquivos.raizVendas + venda.getId() + ".txt"
						)
				);

				out.writeObject(venda);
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
	public static List<Venda> listar() {
		List<Venda> lista = new ArrayList<Venda>();
		File dir = new File(Arquivos.raizVendas); // pasta
		String[] arquivos = dir.list();
		for (String arquivo : arquivos) {
			Venda venda = leArquivoVenda(arquivo);
			if (venda != null) {
				lista.add(venda);
			}
		}
		return lista;
	}

	private static Venda leArquivoVenda(String arquivo) {
		Venda venda = null;
		try {
			ObjectInputStream in = new ObjectInputStream(
					new FileInputStream(Arquivos.raizVendas + arquivo));
			try {
				venda = (Venda) in.readObject();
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
		return venda;
	}

	public static boolean deletar(int id) {
		File arquivo = new File(Arquivos.raizVendas + id + ".txt");
		return arquivo.delete();
	}

	public static boolean atualizar(Venda venda) {
		return salvar(venda);
	}

	public static Venda buscaPorId(int id) {
		File arquivo = new File(Arquivos.raizVendas+ id + ".txt");
		if (!arquivo.exists()) {
			return null;
		}
		return leArquivoVenda(id + ".txt");

	}
}