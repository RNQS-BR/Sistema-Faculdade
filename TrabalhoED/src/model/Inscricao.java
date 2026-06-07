package model;

public class Inscricao {
 public String disciplina;
 public String cpf;
 public String processo;
 
 @Override
public String toString() {
	return disciplina + ";" + cpf + ";" + processo;
}
}
