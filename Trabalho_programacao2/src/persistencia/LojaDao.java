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

import modelo.Loja;

public class LojaDao {

	// grava a loja em um arquivo dados/lojas/<id>.txt
	public static boolean salvar(Loja l) {
		try {
			ObjectOutputStream out =
					new ObjectOutputStream(
							new FileOutputStream(
									Arquivos.raizLojas + l.getId() + ".txt"));
			out.writeObject(l); // grava no arquivo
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

	// lê todos os arquivos da pasta de lojas
	public static List<Loja> listar() {
		List<Loja> lojas = new ArrayList<Loja>();
		File dir = new File(Arquivos.raizLojas); // pasta de lojas
		String[] arquivos = dir.list();
		if (arquivos == null) {
			return lojas; // pasta não existe ainda
		}
		for (String arquivo : arquivos) {
			Loja l = leArquivoLoja(arquivo);
			if (l != null) {
				lojas.add(l);
			}
		}
		return lojas;
	}

	// abre um arquivo e devolve a loja que está dentro (ou null se der erro)
	private static Loja leArquivoLoja(String arquivo) {
		Loja l = null;
		try {
			ObjectInputStream in =
					new ObjectInputStream(
							new FileInputStream(Arquivos.raizLojas + arquivo));
			try {
				l = (Loja) in.readObject();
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
		return l;
	}

	public static boolean deletar(int id) {
		File arquivo = new File(Arquivos.raizLojas + id + ".txt");
		return arquivo.delete();
	}

	public static boolean atualizar(Loja l) {
		return salvar(l); // grava por cima do arquivo antigo
	}

	public static Loja buscaPorId(int id) {
		return leArquivoLoja(id + ".txt");
	}
}
