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
	public static boolean salvar( Produto  p) {
		try {
			ObjectOutputStream out=
					new ObjectOutputStream(
							new FileOutputStream(
									Arquivos.raizProdutos+p.getId()+".txt"));
		out.writeObject(p);//grava no arquivo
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
	List<Produto> produtos=new ArrayList<Produto>();
	File dir= new File(Arquivos.raizProdutos); //pasta de produtos
	String []arquivos=dir.list();
	for(String arquivo:arquivos) {
		Produto p=leArquivoProduto(arquivo);
		produtos.add(p);
	}
		return produtos;
	}

private static Produto leArquivoProduto(String arquivo) {
	Produto p=new Produto();
	try {
		ObjectInputStream in=
				new ObjectInputStream(
						new FileInputStream(Arquivos.raizProdutos+arquivo));
	 try {
		p=(Produto)in.readObject();
	} catch (ClassNotFoundException e) {
		System.out.println("Classe não encontrada!");
		e.printStackTrace();
	}
	} catch (FileNotFoundException e) {
		System.out.println("Arquivo não encontrado");
		e.printStackTrace();
	} catch (IOException e) {
		System.out.println("Falha ao acessar arquivo");
		e.printStackTrace();
	}
	return p;
}
	public static boolean deletar(int id) {
		File arquivo = new File(Arquivos.raizProdutos + id + ".txt");
		return arquivo.delete();
	}
	
	public static boolean atualizar(Produto p) {
		return salvar(p);
	}
	
	public static Produto buscaPorId(int id) {
		return leArquivoProduto(id + ".txt");
	}


}