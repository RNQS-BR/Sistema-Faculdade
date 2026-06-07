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
import model.ListaEncadeada;
import model.Fila;
import model.Disciplina;
import model.Curso;

public class DisciplinaController implements ActionListener {
	 private JTextField tfDisciplinanome;
	 private JTextField tfDisciplinacodigo;
	 private JTextField tfDisciplinadia;
	 private JTextField tfDisciplinahorainicial;
	 private JTextField tfDisciplinahorasdiarias;
	 private JTextField tfDisciplinacodigocurso; 
	 private JTextArea taDisciplinaLista;
	
	 public DisciplinaController(JTextField tfDisciplinanome, JTextField tfDisciplinacodigo, JTextField tfDisciplinadia,
			JTextField tfDisciplinahorainicial, JTextField tfDisciplinahorasdiarias, JTextField tfDisciplinacodigocurso,
			JTextArea taDisciplinaLista) {
		this.tfDisciplinanome = tfDisciplinanome;
		this.tfDisciplinacodigo = tfDisciplinacodigo;
		this.tfDisciplinadia = tfDisciplinadia;
		this.tfDisciplinahorainicial = tfDisciplinahorainicial;
		this.tfDisciplinahorasdiarias = tfDisciplinahorasdiarias;
		this.tfDisciplinacodigocurso  = tfDisciplinacodigocurso;
		this.taDisciplinaLista = taDisciplinaLista;
	 }

	 @Override
	 public void actionPerformed(ActionEvent e) {
	   String cmd = e.getActionCommand();
	   if(cmd.equals("Cadastrar")) {
		   try {
			Cadastrar();
			listarDisciplinas();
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
			listarDisciplinas();
		   } catch (Exception e1) {

			e1.printStackTrace();
		   }
	   }
	   if(cmd.equals("Atualizar")) {
		   try {
			Atualizar();
			listarDisciplinas();
		   } catch (Exception e1) {
			e1.printStackTrace();
		   }
	   }
		
	 }

	 private void Buscar() throws IOException {
      Disciplina disciplina = new Disciplina();
	  disciplina.codigo = tfDisciplinacodigo.getText();
	  disciplina = buscaDisciplina(disciplina);
	   
	  if(disciplina.nome != null) {
		  taDisciplinaLista.setText("Código: "+ disciplina.codigo+" - Nome: "+ disciplina.nome);
	  }else {
		  taDisciplinaLista.setText("Disciplina não encontrada");
	  }
	}

	 private Disciplina buscaDisciplina(Disciplina disciplina) throws IOException{
      String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
	  File arq = new File(path, "Disciplina.csv");
	  if(arq.exists() && arq.isFile()) {
		  FileInputStream fis = new FileInputStream(arq);
		  InputStreamReader isr = new InputStreamReader(fis);
		  BufferedReader buffer = new BufferedReader(isr);
		  String linha = buffer.readLine();
		  while(linha != null) {
			  String[] vetLinha = linha.split(";");
			  if (vetLinha.length > 1 && vetLinha[1].equals(disciplina.codigo)) {
			      disciplina.nome = vetLinha[0];
			      break;
			  }
			  linha = buffer.readLine();
		  }
		  buffer.close();
		  isr.close();
		  fis.close();
	  }
	  return disciplina;
	}
	 
	 private Curso buscaCursoPorCodigo(String codigo) throws IOException {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Disciplina.csv");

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

	 private void Cadastrar() throws IOException {

		    Disciplina disciplina = new Disciplina();
		    disciplina.nome = tfDisciplinanome.getText().trim();
		    disciplina.codigo = tfDisciplinacodigo.getText().trim();
		    disciplina.dia = tfDisciplinadia.getText().trim();
		    disciplina.horainicial = tfDisciplinahorainicial.getText().trim();
		    disciplina.horasdiarias = tfDisciplinahorasdiarias.getText().trim();
		    disciplina.curso = tfDisciplinacodigocurso.getText().trim();

		    if (disciplina.nome.isEmpty() ||
		        disciplina.codigo.isEmpty() ||
		        disciplina.dia.isEmpty() ||
		        disciplina.horainicial.isEmpty() ||
		        disciplina.horasdiarias.isEmpty() ||
		        disciplina.curso.isEmpty()) {

		        taDisciplinaLista.setText("Preencha todos os campos!");
		        return;
		    }

		    CadastraDisciplina(disciplina.toString());

		    taDisciplinaLista.setText("Disciplina cadastrada com sucesso!");
		}
	 
	 
	 
	 private void CadastraDisciplina(String csvCliente) throws IOException {
	  String path = System.getProperty("user.home") + File.separator +"SistemaCadastro";
	  File dir = new File(path);
	  if(!dir.exists()) {
		  dir.mkdir();
	  }
	  File arq = new File(path, "Disciplina.csv");
	  boolean existe = false;
	  if(arq.exists()) {
		  existe = true;
	  }
	  FileWriter fw = new FileWriter(arq, existe);
	  PrintWriter pw = new PrintWriter(fw);
	  pw.write(csvCliente+"\r\n");
	  pw.flush();
	  pw.close();
	  
	 }
	 
	 private void Remover() throws Exception {

		    String codigoRemover = tfDisciplinacodigo.getText().trim();

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Disciplina.csv");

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
		        removerInscricoesPorDisciplina(codigoRemover);
		        taDisciplinaLista.setText("Removido com sucesso!");
		    } else {
		        taDisciplinaLista.setText("Código não encontrado!");
		    }
		}

	 private void removerInscricoesPorDisciplina(String codigoRemover) throws Exception {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Disciplina.csv");

		    ListaEncadeada<String> lista = new ListaEncadeada<>();

		    BufferedReader buffer = new BufferedReader(new FileReader(arq));
		    String linha;

		    while((linha = buffer.readLine()) != null) {

		        String[] vet = linha.split(";");

		        if(!vet[1].equals(codigoRemover)) {
		            lista.add(linha, lista.size());
		        }
		    }

		    buffer.close();

		    PrintWriter pw = new PrintWriter(new FileWriter(arq, false));

		    for(int i = 0; i < lista.size(); i++) {
		        pw.println(lista.get(i));
		    }

		    pw.close();
		} 
	 
	 private void Atualizar() throws Exception {

		    Disciplina disciplina = new Disciplina();
		    disciplina.nome = tfDisciplinanome.getText();
		    disciplina.codigo = tfDisciplinacodigo.getText().trim();
		    disciplina.dia = tfDisciplinadia.getText();
		    disciplina.horainicial = tfDisciplinahorainicial.getText();
		    disciplina.horasdiarias = tfDisciplinahorasdiarias.getText();
		    disciplina.curso = tfDisciplinacodigocurso.getText();

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Disciplina.csv");

		    ListaEncadeada<String> lista = new ListaEncadeada<>();

		    BufferedReader buffer = new BufferedReader(new FileReader(arq));
		    String linha;

		    boolean encontrou = false;

		    while((linha = buffer.readLine()) != null) {

		        if (linha.trim().isEmpty()) {
		            continue;
		        }

		        String[] vet = linha.split(";");

		        if (vet.length > 1 && vet[1].trim().equals(disciplina.codigo)) {
		            lista.add(disciplina.toString(), lista.size());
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
		        taDisciplinaLista.setText("Atualizado com sucesso!");
		    } else {
		        taDisciplinaLista.setText("Código não encontrado!");
		    }
		}

	 private void listarDisciplinas() throws IOException {

		    String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
		    File arq = new File(path, "Disciplina.csv");

		    if (!arq.exists()) {
		        taDisciplinaLista.setText("Nenhuma disciplina cadastrada.");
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

		    taDisciplinaLista.setText(sb.toString());
		}	 
}

