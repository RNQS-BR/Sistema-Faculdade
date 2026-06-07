package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Professor;

public class consultaInscricoes implements ActionListener {

    private JTextField tfDisciplina;
    private JTextArea taResultado;

    public consultaInscricoes(JTextField tfDisciplina, JTextArea taResultado) {
        this.tfDisciplina = tfDisciplina;
        this.taResultado = taResultado;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            consultar();
        } catch (IOException ex) {
            taResultado.setText("Erro na consulta.");
        }
    }

    class Item {
        String cpf;
        String nome;
        String area;
        int pontos;
    }

    private void consultar() throws IOException {

        String codDisciplina = tfDisciplina.getText().trim();

        if (codDisciplina.isEmpty()) {
            taResultado.setText("Digite o código da disciplina!");
            return;
        }

        String path = System.getProperty("user.home") + File.separator + "SistemaCadastro";
        File arq = new File(path, "Inscrição.csv");

        if (!arq.exists()) {
            taResultado.setText("Nenhuma inscrição encontrada.");
            return;
        }

        Item[] lista = new Item[1000];
        int count = 0;

        BufferedReader buffer = new BufferedReader(new FileReader(arq));
        String linha;

        while ((linha = buffer.readLine()) != null) {

            if (linha.trim().isEmpty()) continue;

            String[] vet = linha.split(";");

            if (vet.length >= 3 && vet[0].trim().equals(codDisciplina)) {

                Professor p = buscaProfessorPorCPF(vet[1].trim());

                if (p != null) {

                    Item it = new Item();
                    it.cpf = p.cpf;
                    it.nome = p.nome;
                    it.area = p.area;

                    try {
                        it.pontos = Integer.parseInt(p.pontos.trim());
                    } catch (Exception e) {
                        it.pontos = 0;
                    }

                    lista[count++] = it;
                }
            }
        }

        buffer.close();

        if (count == 0) {
            taResultado.setText("Nenhum inscrito encontrado.");
            return;
        }

        quickSort(lista, 0, count - 1);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < count; i++) {
            sb.append("CPF: ").append(lista[i].cpf)
              .append(" | Nome: ").append(lista[i].nome)
              .append(" | Área: ").append(lista[i].area)
              .append(" | Pontos: ").append(lista[i].pontos)
              .append("\n");
        }

        taResultado.setText(sb.toString());
    }
    
    private void quickSort(Item[] v, int inicio, int fim) {

        if (inicio < fim) {
            int p = particionar(v, inicio, fim);
            quickSort(v, inicio, p - 1);
            quickSort(v, p + 1, fim);
        }
    }

    private int particionar(Item[] v, int inicio, int fim) {

        Item pivo = v[fim];
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {

            if (v[j].pontos > pivo.pontos) {
                i++;

                Item temp = v[i];
                v[i] = v[j];
                v[j] = temp;
            }
        }

        Item temp = v[i + 1];
        v[i + 1] = v[fim];
        v[fim] = temp;

        return i + 1;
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
                p.cpf = vet[0].trim();
                p.nome = vet[1].trim();
                p.area = vet[2].trim();
                p.pontos = vet[3].trim();

                buffer.close();
                return p;
            }
        }

        buffer.close();
        return null;
    }
}
