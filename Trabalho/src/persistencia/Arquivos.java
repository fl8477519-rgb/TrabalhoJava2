package persistencia;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Arquivos {
	public static String raiz = "./dados/";
	public static String raizClientes = raiz + "clientes/";
	public static String raizProdutos = raiz + "produtos/";
	public static String raizLojas = raiz + "lojas/";
	public static String raizVendas = raiz + "vendas/";
	
	public static String raizIds = raiz + "ids/";
	public static String idCliente = raizIds + "idclientes.txt";
	public static String idProdutos = raizIds + "idprodutos.txt";
	public static String idLojas = raizIds + "idlojas.txt";
	public static String idVendas = raizIds + "idvendas.txt";

	public static void resetarInicializarLoja() {
		File dir = new File(raiz);
		if (dir.isDirectory()) {
			excluirDiretorio(raiz);
		}
		dir = new File(raiz);
		dir.mkdir(); // criou a raiz

		dir = new File(raizClientes);
		dir.mkdir(); // criou raiz clientes

		dir = new File(raizProdutos);
		dir.mkdir(); // criou raiz produtos

		dir = new File(raizLojas);
		dir.mkdir(); // criou raiz lojas

		dir = new File(raizVendas);
		dir.mkdir(); // criou raiz vendas

		dir = new File(raizIds);
		dir.mkdir(); // criou raiz ids

		gravarId("clientes", 0);
		gravarId("produtos", 0);
		gravarId("lojas", 0);
		gravarId("vendas", 0);
	}

	public static void incrementaId(String nome) {
		int id = lerId(nome);
		id++;
		gravarId(nome, id);
	}

	public static void gravarId(String nome, int i) {
		PrintWriter print;
		try {
			print = new PrintWriter(new FileWriter(raizIds + "id" + nome + ".txt"));
			print.print(i);
			print.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static int lerId(String nome) {
		File arquivo = new File(raizIds + "id" + nome + ".txt");
		Scanner sc;
		try {
			sc = new Scanner(arquivo);
			int id = sc.nextInt();
			sc.close();
			return id;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return -1;
	}

	public static boolean excluirDiretorio(String nomeDir) {
		File dir = new File(nomeDir);
		String men = "";
		if (dir.isDirectory()) {
			if (dir.delete()) {
				men = dir.getName() + " Excluído com sucesso!";
			} else {
				if (excluirFilhos(dir)) {
					men = dir.getName() + " - Excluído com Sucesso!";
				} else {
					men = "Falha na exclusão de " + dir.getName();
					return false;
				}
			}
			System.out.println(men);
		}
		return true;
	}

	private static boolean excluirFilhos(File dir) {
		if (dir.isDirectory()) {
			String[] arquivos = dir.list();
			if (arquivos != null) {
				for (int i = 0; i < arquivos.length; i++) {
					boolean sucesso = excluirFilhos(new File(dir, arquivos[i]));
					if (sucesso) {
						System.out.println("Excluído: " + arquivos[i]);
					} else {
						System.out.println("Não pode ser excluído: " + arquivos[i]);
						return false;
					}
				}
			}
		}
		return dir.delete();
	}

	public static void resetarInicializar() {

		resetarInicializarLoja();
	}
}