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

import model.Disciplina;
import model.Inscricao;
import model.ListaEncadeada;
import model.Professor;

public class InscricaoController implements ActionListener {
  private JTextField tfInscricaodisciplina;
  private JTextField tfInscricaocpf;
  private JTextField tfInscricaoprocesso;
  private JTextArea taInscricaolista;
  
  public InscricaoController(JTextField tfInscricaodisciplina, JTextField tfInscricaocpf, JTextField tfInscricaoprocesso,
		JTextArea taInscricaolista) {
	this.tfInscricaodisciplina = tfInscricaodisciplina;
	this.tfInscricaocpf = tfInscricaocpf;
	this.tfInscricaoprocesso = tfInscricaoprocesso;
	this.taInscricaolista = taInscricaolista;
}

	 @Override
	 public void actionPerformed(ActionEvent e) {
	   String cmd = e.getActionCommand();
	   if(cmd.equals("Cadastrar")) {
		   try {
			Cadastrar();
			listarInscricao();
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
			listarInscricao();
		   } catch (Exception e1) {

			e1.printStackTrace();
		   }
	   }
	   if(cmd.equals("Atualizar")) {
		   try {
			Atualizar();
			listarInscricao();
		   } catch (Exception e1) {
			e1.printStackTrace();
		   }
	   }
		
	 }

  private void Buscar() throws IOException {
	Inscricao inscricao = new Inscricao();
	inscricao.cpf = tfInscricaocpf.getText();
    inscricao = buscaInscricao(inscricao);
    if(inscricao.disciplina != null) {
     	  taInscricaolista.setText("CPF: "+ inscricao.cpf + " Disciplina: "+ inscricao.disciplina);
       }else {
     	  taInscricaolista.setText("Curso não encontrado");
       
  	 }
}

  private Inscricao buscaInscricao(Inscricao inscricao) throws IOException{
	     String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
		 File arq = new File(path, "Inscrição.csv");
	     if(arq.exists() && arq.isFile()) {
		  FileInputStream fis = new FileInputStream(arq);
		  InputStreamReader isr = new InputStreamReader(fis);
		  BufferedReader buffer = new BufferedReader(isr);
		  String linha = buffer.readLine();
		  while(linha != null) {
			  String[] vetLinha = linha.split(";");
			  if (vetLinha.length >= 2 && vetLinha[1].trim().equals(inscricao.cpf.trim())) {
				    inscricao.disciplina = vetLinha[0];
				    break;
				}
			  linha = buffer.readLine();
			  }
			  buffer.close();
			  isr.close();
			  fis.close();
		  }
		  return inscricao;
		}  
  
  private void Cadastrar() throws IOException {

	    String disciplina = tfInscricaodisciplina.getText().trim();
	    String cpf = tfInscricaocpf.getText().trim();
	    String processo = tfInscricaoprocesso.getText().trim();

	    if (disciplina.isEmpty() || cpf.isEmpty() || processo.isEmpty()) {
	        taInscricaolista.setText("Preencha todos os campos!");
	        return;
	    }

	    Professor p = buscaProfessorPorCPF(cpf);
	    if (p == null) {
	        taInscricaolista.setText("Professor não cadastrado!");
	        return;
	    }

	    Disciplina d = buscaDisciplinaPorCodigo(disciplina);
	    if (d == null) {
	        taInscricaolista.setText("Disciplina não encontrada!");
	        return;
	    }

	    if (inscricaoJaExiste(cpf, disciplina, processo)) {
	        taInscricaolista.setText("Inscrição já existe!");
	        return;
	    }

	    Inscricao inscricao = new Inscricao();
	    inscricao.disciplina = disciplina;
	    inscricao.cpf = cpf;
	    inscricao.processo = processo;

	    CadastraInscricao(inscricao.toString());

	    taInscricaolista.setText("Cadastro realizado com sucesso!");
	    
	}
  
	 private Disciplina buscaDisciplinaPorCodigo(String codigo) throws IOException {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Disciplina.csv");

		    if (!arq.exists()) return null;

		    BufferedReader buffer = new BufferedReader(new FileReader(arq));
		    String linha;

		    while ((linha = buffer.readLine()) != null) {

		        if (linha.trim().isEmpty()) continue;

		        String[] vet = linha.split(";");

		        if (vet.length >= 6 && vet[1].trim().equals(codigo)) {

		            Disciplina d = new Disciplina();
		            d.nome = vet[0];
		            d.codigo = vet[1];
		            d.dia = vet[2];
		            d.horainicial = vet[3];
		            d.horasdiarias = vet[4];
		            d.curso = vet[5];

		            buffer.close();
		            return d;
		        }
		    }

		    buffer.close();
		    return null;
		}
  
  private Professor buscaProfessorPorCPF(String cpf) throws IOException {

	    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
	    File arq = new File(path, "Professor.csv");

	    if (!arq.exists()) return null;

	    BufferedReader buffer = new BufferedReader(new FileReader(arq));
	    String linha;

	    while ((linha = buffer.readLine()) != null) {

	        if (linha.trim().isEmpty()) continue;

	        String[] vet = linha.split(";");

	        if (vet.length >= 4 && vet[0].trim().equals(cpf)) {

	            Professor p = new Professor();
	            p.cpf = vet[0];
	            p.nome = vet[1];
	            p.area = vet[2];
	            p.pontos = vet[3];

	            buffer.close();
	            return p;
	        }
	    }

	    buffer.close();
	    return null;
	}
  
  private boolean inscricaoJaExiste(String cpf, String disciplina, String processo) throws IOException {

	    File arq = new File(System.getProperty("user.home") + "/SistemaCadastro/Inscrição.csv");

	    if (!arq.exists()) return false;

	    BufferedReader buffer = new BufferedReader(new FileReader(arq));
	    String linha;

	    while ((linha = buffer.readLine()) != null) {

	        String[] vet = linha.split(";");

	        if (vet.length >= 3 &&
	            vet[0].equals(disciplina) &&
	            vet[1].equals(cpf) &&
	            vet[2].equals(processo)) {

	            buffer.close();
	            return true;
	        }
	    }

	    buffer.close();
	    return false;
	}
  
  private void CadastraInscricao(String csvInscricao) throws IOException {
	  String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
	  File dir = new File(path);
	  if(!dir.exists()) {
		  dir.mkdir();
		  }
	  File arq = new File(path, "Inscrição.csv");
	  boolean existe = false;
	  if(arq.exists()) {
		  existe = true;
	  }
	  FileWriter fw = new FileWriter(arq, existe);
	  PrintWriter pw = new PrintWriter(fw);
	  pw.write(csvInscricao+"\r\n");
	  pw.flush();
	  pw.close();  
	 }	
  
	 private void Remover() throws Exception {

		  String codigoRemover = tfInscricaocpf.getText().trim();

	      String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
	      File arq = new File(path, "Inscrição.csv");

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
	        taInscricaolista.setText("Removido com sucesso!");
	      } else {
	    	  taInscricaolista.setText("Código não encontrado!");
			    }
			}	
	 
	 private void Atualizar() throws Exception {

	      Inscricao inscricao = new Inscricao();
		  inscricao.disciplina = tfInscricaodisciplina.getText();
		  inscricao.cpf = tfInscricaocpf.getText().trim();
		  inscricao.processo= tfInscricaoprocesso.getText();
	      
		  String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		  File arq = new File(path, "Inscrição.csv");
	      
		  ListaEncadeada<String> lista = new ListaEncadeada<>();
	      
		  BufferedReader buffer = new BufferedReader(new FileReader(arq));
		  String linha;
	      
		  boolean encontrou = false;
	      
		  while((linha = buffer.readLine()) != null) {
			 if (linha.trim().isEmpty()) {
		         continue;
		     }
	           
		     String[] vet = linha.split(";");
	           
		     if (vet.length > 1 && vet[1].trim().equals(inscricao.cpf)) {
		         lista.add(inscricao.toString(), lista.size());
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
		       taInscricaolista.setText("Atualizado com sucesso!");
		   } else {
		       taInscricaolista.setText("Código não encontrado!");
		   } 
			}	
	 
	 private void listarInscricao() throws IOException {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Inscrição.csv");

		    if(!arq.exists()) {
		        taInscricaolista.setText("Nenhuma inscricao cadastrada.");
		        return;
		    }

		    BufferedReader buffer = new BufferedReader(new FileReader(arq));
		    String linha;

		    StringBuilder sb = new StringBuilder();

		    while((linha = buffer.readLine()) != null) {
		        sb.append(linha).append("\n");
		    }

		    buffer.close();
		    String conteudoAtual = taInscricaolista.getText();
		    taInscricaolista.setText(conteudoAtual + "\n" + sb.toString());
		}	 
}
