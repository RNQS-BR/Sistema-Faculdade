package model;

public class Professor {
 public String nome;
 public String cpf;
 public String area;
 public String pontos; 
 
 @Override
public String toString() {
	return cpf + ";" + nome + ";" + area + ";" + pontos;
}
}
