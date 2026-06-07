package model;

public class Curso {
 public String nome;
 public String codigo;
 public String area;

 @Override
public String toString() {
	
	 return nome + ";" + codigo + ";" + area;
}
}
