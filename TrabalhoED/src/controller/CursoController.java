package controller;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Curso;
import model.Fila;
import model.ListaEncadeada;

public class CursoController implements ActionListener {
	 private JTextField tfCursonome;
	 private JTextField tfCursocodigo;
	 private JTextField tfCursoarea;
	 private JTextArea taCursolista;
    
	 public CursoController(JTextField tfCursonome, JTextField tfCursocodigo, JTextField tfCursoarea,
			JTextArea taCursolista) {
		this.tfCursonome = tfCursonome;
		this.tfCursocodigo = tfCursocodigo;
		this.tfCursoarea = tfCursoarea;	
		this.taCursolista = taCursolista;
	 }

	 @Override
	 public void actionPerformed(ActionEvent e) {
	   String cmd = e.getActionCommand();
	   if(cmd.equals("Cadastrar")) {
		   try {
			Cadastrar();
			listarCurso();
		   } catch (IOException e1) {
			e1.printStackTrace();
		   }
	   }
	   if(cmd.equals("Buscar")) {
		   try {
			Buscar();
		   } catch (IOException e1) {
			e1.printStackTrace();
		   }
	   }	
	   if(cmd.equals("Remover")) {
		   try {
			Remover();
			listarCurso();
		   } catch (Exception e1) {

			e1.printStackTrace();
		   }
	   }
	   if(cmd.equals("Atualizar")) {
		   try {
			Atualizar();
			listarCurso();
		   } catch (Exception e1) {
			e1.printStackTrace();
		   }
	   }
		
	 }
	 
	 private Curso buscaCurso(Curso curso) throws IOException{
	      String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
		  File arq = new File(path, "Curso.csv");
		  if(arq.exists() && arq.isFile()) {
			  FileInputStream fis = new FileInputStream(arq);
			  InputStreamReader isr = new InputStreamReader(fis);
			  BufferedReader buffer = new BufferedReader(isr);
			  String linha = buffer.readLine();
			  while(linha != null) {
				  String[] vetLinha = linha.split(";");
				  if (vetLinha.length > 1 && vetLinha[1].trim().equals(curso.codigo.trim())) {
					    curso.nome = vetLinha[0];
					    break;
					}
				  linha = buffer.readLine();
			  }
			  buffer.close();
			  isr.close();
			  fis.close();
		  }
		  return curso;
		}
	 private void CadastraCurso(String csvCurso) throws IOException {
		  String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
		  File dir = new File(path);
		  if(!dir.exists()) {
			  dir.mkdir();
		  }
		  File arq = new File(path, "Curso.csv");
		  boolean existe = false;
		  if(arq.exists()) {
			  existe = true;
		  }
		  FileWriter fw = new FileWriter(arq, existe);
		  PrintWriter pw = new PrintWriter(fw);
		  pw.write(csvCurso+"\r\n");
		  pw.flush();
		  pw.close();  
	 }	 
	 
	 private void Buscar() throws IOException {
      Curso curso = new Curso();    
      curso.codigo = tfCursocodigo.getText();
      curso = buscaCurso(curso);
      if(curso.nome != null) {
    	  taCursolista.setText("Código: "+ curso.codigo + " Nome: "+ curso.nome);
      }else {
    	  taCursolista.setText("Curso não encontrado");
      }
	}
	 
	 private void Cadastrar() throws IOException {

		    Curso curso = new Curso();

		    curso.nome = tfCursonome.getText().trim();
		    curso.codigo = tfCursocodigo.getText().trim();
		    curso.area = tfCursoarea.getText().trim();

		    if (curso.nome.isEmpty() || curso.codigo.isEmpty() || curso.area.isEmpty()) {
		        taCursolista.setText("Preencha todos os campos!");
		        return;
		    }

		    Curso existente = buscaCursoPorCodigo(curso.codigo);

		    if (existente != null) {
		        taCursolista.setText("Já existe um curso com esse código!");
		        return;
		    }

		    CadastraCurso(curso.toString());

		    taCursolista.setText("Cadastro realizado com sucesso!");
		}
	 
	 private Curso buscaCursoPorCodigo(String codigo) throws IOException {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Curso.csv");

		    if (!arq.exists()) return null;

		    BufferedReader buffer = new BufferedReader(new FileReader(arq));
		    String linha;

		    while ((linha = buffer.readLine()) != null) {

		        if (linha.trim().isEmpty()) continue;

		        String[] vet = linha.split(";");

		        if (vet.length >= 3 && vet[1].trim().equals(codigo)) {

		            Curso c = new Curso();
		            c.nome = vet[0];
		            c.codigo = vet[1];
		            c.area = vet[2];

		            buffer.close();
		            return c;
		        }
		    }

		    buffer.close();
		    return null;
		}	 
	 private void Remover() throws Exception {

	  String codigoRemover = tfCursocodigo.getText().trim();

      String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
      File arq = new File(path, "Curso.csv");

      ListaEncadeada<String> lista = new ListaEncadeada<>();

      BufferedReader buffer = new BufferedReader(new FileReader(arq));
      String linha;
      boolean encontrou = false;
	  while ((linha = buffer.readLine()) != null) {
      if (linha.trim().isEmpty()) {
    	  continue;
      }
      String[] vet = linha.split(";");

      if (vet.length > 1 && vet[1].trim().equals(codigoRemover)) {
    	  encontrou = true;
	 } else {
		 lista.add(linha, lista.size());
		 }
     }

	  buffer.close();

      PrintWriter pw = new PrintWriter(new FileWriter(arq, false));

      for (int i = 0; i < lista.size(); i++) {
	        pw.println(lista.get(i));
	    }
      pw.close();

      if (encontrou) {
        taCursolista.setText("Removido com sucesso!");
      } else {
    	  taCursolista.setText("Código não encontrado!");
		    }
		}
	 
	 private void Atualizar() throws Exception {

	  Curso curso = new Curso();
	  curso.nome = tfCursonome.getText();
	  curso.codigo = tfCursocodigo.getText().trim();
	  curso.area = tfCursoarea.getText();
      
	  String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
	  File arq = new File(path, "Curso.csv");
      
	  ListaEncadeada<String> lista = new ListaEncadeada<>();
      
	  BufferedReader buffer = new BufferedReader(new FileReader(arq));
	  String linha;
      
	  boolean encontrou = false;
      
	  while((linha = buffer.readLine()) != null) {
		 if (linha.trim().isEmpty()) {
	         continue;
	     }
           
	     String[] vet = linha.split(";");
           
	     if (vet.length > 1 && vet[1].trim().equals(curso.codigo)) {
	         lista.add(curso.toString(), lista.size());
	         encontrou = true;
	     } else {
	        lista.add(linha, lista.size());
    	 }
	      }
       
	   buffer.close();
         
	   PrintWriter pw = new PrintWriter(new FileWriter(arq, false));
         
	   for(int i = 0; i < lista.size(); i++) {
	       pw.println(lista.get(i));
	   } 
         
	   pw.close();
         
	   if(encontrou) {
	       taCursolista.setText("Atualizado com sucesso!");
	   } else {
	       taCursolista.setText("Código não encontrado!");
	   } 
		}	 
	 
	 private void listarCurso() throws IOException {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Curso.csv");

		    if (!arq.exists()) {
		        taCursolista.setText("Nenhum curso cadastrado.");
		        return;
		    }

		    Fila<String> fila = new Fila<>();

		    BufferedReader buffer = new BufferedReader(new FileReader(arq));
		    String linha;

		    while ((linha = buffer.readLine()) != null) {

		        if (linha.trim().isEmpty()) continue;

		        fila.Insert(linha);
		    }

		    buffer.close();

		    StringBuilder sb = new StringBuilder();

		    while (!fila.isEmpty()) {
		        try {
		            sb.append(fila.remove()).append("\n");
		        } catch (Exception e) {
		            break;
		        }
		    }

		    taCursolista.setText(sb.toString());
		}	 
}
