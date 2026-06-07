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

import model.Fila;
import model.ListaEncadeada;
import model.Professor;

public class ProfessorController implements ActionListener {
    private JTextField tfProfessornome;
	private JTextField tfProfessorcpf;
	private JTextField tfProfessorarea;
	private JTextField tfProfessorpontos;
	private JTextArea taProfessorlista;
	
	public ProfessorController(JTextField tfProfessornome, JTextField tfProfessorcpf, JTextField tfProfessorarea,
			JTextField tfProfessorpontos, JTextArea taProfessorlista) {
		this.tfProfessornome = tfProfessornome;
		this.tfProfessorcpf = tfProfessorcpf;
		this.tfProfessorarea = tfProfessorarea;
		this.tfProfessorpontos = tfProfessorpontos;
		this.taProfessorlista = taProfessorlista;
	}

	 @Override
	 public void actionPerformed(ActionEvent e) {
	   String cmd = e.getActionCommand();
	   if(cmd.equals("Cadastrar")) {
		   try {
			Cadastrar();
			listarProfessor();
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
			listarProfessor();
		   } catch (Exception e1) {

			e1.printStackTrace();
		   }
	   }
	   if(cmd.equals("Atualizar")) {
		   try {
			Atualizar();
			listarProfessor();
		   } catch (Exception e1) {
			e1.printStackTrace();
		   }
	   }
		
	 }

	 private Professor buscaProfessor(Professor professor) throws IOException{
	      String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
		  File arq = new File(path, "Professor.csv");
		  if(arq.exists() && arq.isFile()) {
			  FileInputStream fis = new FileInputStream(arq);
			  InputStreamReader isr = new InputStreamReader(fis);
			  BufferedReader buffer = new BufferedReader(isr);
			  String linha = buffer.readLine();
			  while(linha != null) {
				  String[] vetLinha = linha.split(";");
				  if (vetLinha.length > 1 && vetLinha[1].equals(professor.cpf)) {
				      professor.nome = vetLinha[0];
				      break;
				  }
				  linha = buffer.readLine();
			  }
			  buffer.close();
			  isr.close();
			  fis.close();
		  }
		  return professor;
		}	
	
	 private void CadastraProfessor(String csvProfessor) throws IOException {
		  String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
		  File dir = new File(path);
		  if(!dir.exists()) {
			  dir.mkdir();
		  }
		  File arq = new File(path, "Professor.csv");
		  boolean existe = false;
		  if(arq.exists()) {
			  existe = true;
		  }
		  FileWriter fw = new FileWriter(arq, existe);
		  PrintWriter pw = new PrintWriter(fw);
		  pw.write(csvProfessor+"\r\n");
		  pw.flush();
		  pw.close();  
	 }	 	 
	 
	 private boolean cpfValido(String cpf) {
		    if (cpf == null) return false;

		    cpf = cpf.trim();

		    if (!cpf.matches("\\d{11}")) {
		        return false;
		    }

		    return true;
		}	
	 
	private void Buscar() throws IOException {
     Professor professor = new Professor();
     professor.cpf = tfProfessorcpf .getText();
     professor = buscaProfessor(professor);
     if(professor.nome != null) {
   	  taProfessorlista.setText("CPF: "+ professor.cpf + " Nome: "+ professor.nome);
     }else {
   	  taProfessorlista.setText("Curso não encontrado");
     
	 }
	}
		
	
	private void Cadastrar() throws IOException {

	    String nome = tfProfessornome.getText().trim();
	    String cpf = tfProfessorcpf.getText().trim();
	    String area = tfProfessorarea.getText().trim();
	    String pontos = tfProfessorpontos.getText().trim();

	    if (nome.isEmpty() || cpf.isEmpty() || area.isEmpty() || pontos.isEmpty()) {
	        taProfessorlista.setText("Preencha todos os campos!");
	        return;
	    }
	    
	    if (!cpfValido(cpf)) {
	        taProfessorlista.setText("CPF inválido! Use 11 números sem pontos.");
	        return;
	    }

	    if (professorJaExiste(cpf)) {
	        taProfessorlista.setText("Professor já cadastrado!");
	        return;
	    }

	    Professor professor = new Professor();
	    professor.nome = nome;
	    professor.cpf = cpf;
	    professor.area = area;
	    professor.pontos = pontos;

	    CadastraProfessor(professor.toString());

	    taProfessorlista.setText("Cadastro realizado com sucesso!");
	}
	
	private boolean professorJaExiste(String cpf) throws IOException {

	    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
	    File arq = new File(path, "Professor.csv");

	    if (!arq.exists()) return false;

	    BufferedReader buffer = new BufferedReader(new FileReader(arq));
	    String linha;

	    while ((linha = buffer.readLine()) != null) {

	        if (linha.trim().isEmpty()) continue;

	        String[] vet = linha.split(";");

	        if (vet.length > 1 && vet[1].trim().equals(cpf)) {
	            buffer.close();
	            return true;
	        }
	    }

	    buffer.close();
	    return false;
	}	
	
	 private void Remover() throws Exception {

		  String codigoRemover = tfProfessorcpf.getText().trim();

	      String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
	      File arq = new File(path, "Professor.csv");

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
	        taProfessorlista.setText("Removido com sucesso!");
	      } else {
	    	  taProfessorlista.setText("Código não encontrado!");
			    }
			}	
	 
	 private void Atualizar() throws Exception {

		  Professor professor = new Professor();
		  professor.nome = tfProfessornome.getText();
		  professor.cpf = tfProfessorcpf.getText().trim();
		  professor.area = tfProfessorarea.getText();
	      professor.pontos = tfProfessorpontos.getText();
	      
		  String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		  File arq = new File(path, "Professor.csv");
	      
		  ListaEncadeada<String> lista = new ListaEncadeada<>();
	      
		  BufferedReader buffer = new BufferedReader(new FileReader(arq));
		  String linha;
	      
		  boolean encontrou = false;
	      
		  while((linha = buffer.readLine()) != null) {
			 if (linha.trim().isEmpty()) {
		         continue;
		     }
	           
		     String[] vet = linha.split(";");
	           
		     if (vet.length > 1 && vet[1].trim().equals(professor.cpf)) {
		         lista.add(professor.toString(), lista.size());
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
		       taProfessorlista.setText("Atualizado com sucesso!");
		   } else {
		       taProfessorlista.setText("Código não encontrado!");
		   } 
			}	 
	 
	 private void listarProfessor() throws IOException {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Professor.csv");

		    if (!arq.exists()) {
		        taProfessorlista.setText("Nenhum professor cadastrado.");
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

		    taProfessorlista.setText(sb.toString());
		}	 
	
}
