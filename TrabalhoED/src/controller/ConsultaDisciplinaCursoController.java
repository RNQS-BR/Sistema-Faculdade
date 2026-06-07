package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Disciplina;
import model.ListaEncadeada;

public class ConsultaDisciplinaCursoController implements ActionListener {

    private JTextField tfCodigoCurso;
    private JTextArea taResultado;

    private ListaEncadeada<Disciplina>[] tabela;

    public ConsultaDisciplinaCursoController(JTextField tfCodigoCurso, JTextArea taResultado) {
        this.tfCodigoCurso = tfCodigoCurso;
        this.taResultado = taResultado;

        tabela = new ListaEncadeada[31]; 
        for (int i = 0; i < 10; i++) {
            tabela[i] = new ListaEncadeada<>();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
			buscar();
			} catch (Exception e1) {
				e1.printStackTrace();
			}

    }

    private int hash(String curso) {
        return Math.abs(curso.hashCode()) % tabela.length;
    }

    private void inserir(Disciplina d) throws Exception {
        int pos = hash(d.curso);
        tabela[pos].add(d, tabela[pos].size());
    }

    private void buscar() throws Exception {

        String cursoBusca = tfCodigoCurso.getText().trim();

        if (cursoBusca.isEmpty()) {
            taResultado.setText("Digite o código do curso!");
            return;
        }

        carregarDisciplinas();

        int pos = hash(cursoBusca);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < tabela[pos].size(); i++) {

            Disciplina d = tabela[pos].get(i);

            if (d != null && d.curso != null && d.curso.equals(cursoBusca)) {

                sb.append("Disciplina: ").append(d.nome)
                  .append(" | Código: ").append(d.codigo)
                  .append(" | Dia: ").append(d.dia)
                  .append("\n");
            }
        }

        if (sb.length() == 0) {
            taResultado.setText("Nenhuma disciplina encontrada para esse curso.");
        } else {
            taResultado.setText(sb.toString());
        }
    }

    private void carregarDisciplinas() throws Exception {

        for (int i = 0; i < tabela.length; i++) {
            tabela[i] = new ListaEncadeada<>();
        }

        String path = System.getProperty("user.home")
                + File.separator + "SistemaCadastro"
                + File.separator + "Disciplina.csv";

        File arq = new File(path);

        if (!arq.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(arq));
        String linha;

        while ((linha = br.readLine()) != null) {

            if (linha.trim().isEmpty()) continue;

            String[] v = linha.split(";");

            if (v.length >= 6) {

                Disciplina d = new Disciplina();
                d.nome = v[0];
                d.codigo = v[1];
                d.dia = v[2];
                d.horainicial = v[3];
                d.horasdiarias = v[4];
                d.curso = v[5];

                inserir(d);
            }
        }

        br.close();
    }
}
