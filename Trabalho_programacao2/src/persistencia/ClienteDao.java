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

import modelo.Cliente;

public class ClienteDao {
	public static boolean salvar(Cliente c) {
		try {
			ObjectOutputStream out=
					new ObjectOutputStream(
							new FileOutputStream(
									Arquivos.raizClientes+c.getId()+".txt"));
		out.writeObject(c);//grava no arquivo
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
	
public static List<Cliente> listar() {
	List<Cliente> clientes=new ArrayList<Cliente>();
	File dir= new File(Arquivos.raizClientes); //pasta de clientes
	String []arquivos=dir.list();
	for(String arquivo:arquivos) {
		Cliente c=leArquivoCliente(arquivo);
		clientes.add(c);
	}
		return clientes;
	}

private static Cliente leArquivoCliente(String arquivo) {
	Cliente c=new Cliente();
	try {
		ObjectInputStream in=
				new ObjectInputStream(
						new FileInputStream(Arquivos.raizClientes+arquivo));
	 try {
		c=(Cliente)in.readObject();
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
	return c;
}
	public static boolean deletar(int id) {
		File arquivo = new File(Arquivos.raizClientes + id + ".txt");
		return arquivo.delete();
	}
	
	public static boolean atualizar(Cliente c) {
		return salvar(c);
	}
	
	public static Cliente buscaPorId(int id) {
		return leArquivoCliente(id + ".txt");
	}


}