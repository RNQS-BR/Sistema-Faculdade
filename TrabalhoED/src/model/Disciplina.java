package model;

public class Disciplina {
 public String nome;
 public String codigo;
 public String dia;
 public String horainicial;
 public String horasdiarias;
 public String curso;
 
 @Override
 public String toString() {
	    return nome + ";" + codigo + ";" + dia + ";" + horainicial + ";" + horasdiarias + ";" + curso;
	}
}
