package model;

import model.ListaEncadeada;

public class TabelaHash {

    private ListaEncadeada<String>[] tabela;
    private int tamanho = 10;

    @SuppressWarnings("unchecked")
    public TabelaHash() {
        tabela = new ListaEncadeada[tamanho];

        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new ListaEncadeada<>();
        }
    }

    private int hash(String chave) {
        int valor = 0;

        for (int i = 0; i < chave.length(); i++) {
            valor += chave.charAt(i);
        }

        return valor % tamanho;
    }

    public void inserir(String disciplina) throws Exception {
        String[] vet = disciplina.split(";");
        String codigoCurso = vet[5];

        int pos = hash(codigoCurso);

        tabela[pos].add(disciplina, 0);
    }

    public String listar() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tabela[i].size(); j++) {
                try {
					sb.append(tabela[i].get(j)).append("\n");
				} catch (Exception e) {
					e.printStackTrace();
				}
            }
        }

        return sb.toString();
    }
}
