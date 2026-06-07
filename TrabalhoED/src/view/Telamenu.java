package view;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controller.ConsultaDisciplinaCursoController;
import controller.CursoController;
import controller.DisciplinaController;
import controller.InscricaoController;
import controller.ProfessorController;
import controller.consultaInscricoes;

public class Telamenu extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfDisciplinacodigo;
	private JTextField tfDisciplinanome;
	private JTextField tfDisciplinadia;
	private JTextField tfDisciplinahorainicial;
	private JTextField tfCursocodigo;
	private JTextField tfCursonome;
	private JTextField tfCursoarea;
	private JTextField tfProfessornome;
	private JTextField tfProfessorcpf;
	private JTextField tfProfessorarea;
	private JTextField tfProfessorpontos;
	private JTextField tfInscricaodisciplina;
	private JTextField tfInscricaocpf;
	private JTextField tfInscricaocodprocesso;
	private JTextField tfDisciplinahorasdiarias;
	private JTextField tfDisciplinacodigocurso;
	private JTextField tfSelecionaDisciplina;
	private JTextField tfCodigoCurso;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Telamenu frame = new Telamenu();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public Telamenu() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(10, 11, 530, 246);
		contentPane.add(tabbedPane);
		
		JPanel tabdisciplina = new JPanel();
		tabbedPane.addTab("Disciplina", null, tabdisciplina, "Cadastro de disciplinas");
		tabdisciplina.setLayout(null);
		
		JLabel lblCodDIs = new JLabel("Código");
		lblCodDIs.setBounds(10, 11, 62, 24);
		tabdisciplina.add(lblCodDIs);
		
		JLabel lblNomeDis = new JLabel("Nome");
		lblNomeDis.setBounds(10, 46, 62, 24);
		tabdisciplina.add(lblNomeDis);
		
		JLabel lblDiaSemana = new JLabel("Dia da semana");
		lblDiaSemana.setBounds(195, 11, 88, 24);
		tabdisciplina.add(lblDiaSemana);
		
		JLabel lblHoraInicial = new JLabel("Hora inicial");
		lblHoraInicial.setBounds(10, 79, 88, 24);
		tabdisciplina.add(lblHoraInicial);
		
		JLabel lblCodCurso = new JLabel("Código do curso");
		lblCodCurso.setBounds(195, 46, 96, 24);
		tabdisciplina.add(lblCodCurso);
		
		tfDisciplinacodigo = new JTextField();
		tfDisciplinacodigo.setBounds(56, 13, 96, 20);
		tabdisciplina.add(tfDisciplinacodigo);
		tfDisciplinacodigo.setColumns(10);
		
		tfDisciplinanome = new JTextField();
		tfDisciplinanome.setBounds(56, 48, 96, 20);
		tabdisciplina.add(tfDisciplinanome);
		tfDisciplinanome.setColumns(10);
		
		tfDisciplinadia = new JTextField();
		tfDisciplinadia.setBounds(300, 13, 96, 20);
		tabdisciplina.add(tfDisciplinadia);
		tfDisciplinadia.setColumns(10);
		
		tfDisciplinahorainicial = new JTextField();
		tfDisciplinahorainicial.setBounds(94, 83, 96, 20);
		tabdisciplina.add(tfDisciplinahorainicial);
		tfDisciplinahorainicial.setColumns(10);
		
		JButton btnCadastrarDis = new JButton("Cadastrar");
		btnCadastrarDis.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnCadastrarDis.setBounds(300, 108, 101, 22);
		tabdisciplina.add(btnCadastrarDis);
		
		JButton btnBuscarDis = new JButton("Buscar");
		btnBuscarDis.setBounds(10, 108, 88, 22);
		tabdisciplina.add(btnBuscarDis);
		
		JScrollPane scrollPaneDisc = new JScrollPane();
		scrollPaneDisc.setBounds(10, 141, 401, 61);
		tabdisciplina.add(scrollPaneDisc);
		
		JTextArea taDisciplinaLista = new JTextArea();
		scrollPaneDisc.setViewportView(taDisciplinaLista);
		
		JPanel tabCurso = new JPanel();
		tabbedPane.addTab("Curso", null, tabCurso, "Cadastro dos Cursos");
		tabCurso.setLayout(null);
		
		JLabel lblCodigoCurso = new JLabel("Codigo do Curso");
		lblCodigoCurso.setBounds(10, 11, 107, 14);
		tabCurso.add(lblCodigoCurso);
		
		JLabel lblNomeCurso = new JLabel("Nome");
		lblNomeCurso.setBounds(10, 36, 76, 14);
		tabCurso.add(lblNomeCurso);
		
		JLabel lblAreaCurso = new JLabel("Área");
		lblAreaCurso.setBounds(10, 61, 76, 14);
		tabCurso.add(lblAreaCurso);
		
		tfCursocodigo = new JTextField();
		tfCursocodigo.setBounds(112, 8, 96, 20);
		tabCurso.add(tfCursocodigo);
		tfCursocodigo.setColumns(10);
		
		tfCursonome = new JTextField();
		tfCursonome.setBounds(55, 36, 96, 20);
		tabCurso.add(tfCursonome);
		tfCursonome.setColumns(10);
		
		tfCursoarea = new JTextField();
		tfCursoarea.setBounds(55, 61, 96, 20);
		tabCurso.add(tfCursoarea);
		tfCursoarea.setColumns(10);
		
		JScrollPane scrollPaneCurso = new JScrollPane();
		scrollPaneCurso.setBounds(10, 128, 401, 74);
		tabCurso.add(scrollPaneCurso);
		
		JTextArea taCursolista = new JTextArea();
		scrollPaneCurso.setViewportView(taCursolista);
		
		JButton btnCadastrarCurso = new JButton("Cadastrar");
		btnCadastrarCurso.setBounds(315, 7, 96, 22);
		tabCurso.add(btnCadastrarCurso);
		
		JButton btnBuscarCurso = new JButton("Buscar");
		btnBuscarCurso.setBounds(10, 95, 88, 22);
		tabCurso.add(btnBuscarCurso);
		
		JPanel tabProfessor = new JPanel();
		tabbedPane.addTab("Professor", null, tabProfessor, "Cadastro dos Professores");
		tabProfessor.setLayout(null);
		
		JLabel lblNomeProf = new JLabel("Nome");
		lblNomeProf.setBounds(10, 11, 66, 14);
		tabProfessor.add(lblNomeProf);
		
		JLabel lblCPFProf = new JLabel("CPF");
		lblCPFProf.setBounds(10, 53, 48, 14);
		tabProfessor.add(lblCPFProf);
		
		JLabel lblAreaProf = new JLabel("Área");
		lblAreaProf.setBounds(174, 11, 48, 14);
		tabProfessor.add(lblAreaProf);
		
		JLabel lblPontosProf = new JLabel("Pontos");
		lblPontosProf.setBounds(174, 53, 58, 14);
		tabProfessor.add(lblPontosProf);
		
		tfProfessornome = new JTextField();
		tfProfessornome.setBounds(48, 8, 96, 20);
		tabProfessor.add(tfProfessornome);
		tfProfessornome.setColumns(10);
		
		tfProfessorcpf = new JTextField();
		tfProfessorcpf.setBounds(48, 50, 96, 20);
		tabProfessor.add(tfProfessorcpf);
		tfProfessorcpf.setColumns(10);
		
		tfProfessorarea = new JTextField();
		tfProfessorarea.setBounds(212, 8, 96, 20);
		tabProfessor.add(tfProfessorarea);
		tfProfessorarea.setColumns(10);
		
		tfProfessorpontos = new JTextField();
		tfProfessorpontos.setBounds(227, 50, 96, 20);
		tabProfessor.add(tfProfessorpontos);
		tfProfessorpontos.setColumns(10);
		
		JButton bntCadastrarProf = new JButton("Cadastrar");
		bntCadastrarProf.setBounds(323, 7, 98, 22);
		tabProfessor.add(bntCadastrarProf);
		
		JScrollPane scrollPaneProf = new JScrollPane();
		scrollPaneProf.setBounds(10, 108, 401, 94);
		tabProfessor.add(scrollPaneProf);
		
		JTextArea taProfessorlista = new JTextArea();
		scrollPaneProf.setViewportView(taProfessorlista);
		
		JButton bntBuscarProf = new JButton("Buscar");
		bntBuscarProf.setBounds(10, 78, 88, 22);
		tabProfessor.add(bntBuscarProf);
		
		JPanel tabInscricao = new JPanel();
		tabbedPane.addTab("Inscrição", null, tabInscricao, null);
		tabInscricao.setLayout(null);
		
		JLabel lblCodigoDisInsc = new JLabel("Código da Disciplina");
		lblCodigoDisInsc.setBounds(10, 11, 116, 14);
		tabInscricao.add(lblCodigoDisInsc);
		
		JLabel lblCPFInsc = new JLabel("CPF");
		lblCPFInsc.setBounds(10, 46, 48, 14);
		tabInscricao.add(lblCPFInsc);
		
		JLabel lblCodProcessoInsc = new JLabel("Código do Processo");
		lblCodProcessoInsc.setBounds(10, 84, 133, 14);
		tabInscricao.add(lblCodProcessoInsc);
		
		tfInscricaodisciplina = new JTextField();
		tfInscricaodisciplina.setBounds(136, 8, 96, 20);
		tabInscricao.add(tfInscricaodisciplina);
		tfInscricaodisciplina.setColumns(10);
		
		tfInscricaocpf = new JTextField();
		tfInscricaocpf.setBounds(43, 43, 96, 20);
		tabInscricao.add(tfInscricaocpf);
		tfInscricaocpf.setColumns(10);
		
		tfInscricaocodprocesso = new JTextField();
		tfInscricaocodprocesso.setBounds(136, 81, 96, 20);
		tabInscricao.add(tfInscricaocodprocesso);
		tfInscricaocodprocesso.setColumns(10);
		
		JScrollPane scrollPaneInsc = new JScrollPane();
		scrollPaneInsc.setBounds(10, 136, 401, 66);
		tabInscricao.add(scrollPaneInsc);
		
		JTextArea taInscricaolista = new JTextArea();
		scrollPaneInsc.setViewportView(taInscricaolista);
		
		JButton btnCadastroInsc = new JButton("Cadastrar");
		btnCadastroInsc.setBounds(300, 7, 111, 22);
		tabInscricao.add(btnCadastroInsc);
		
		JButton btnBuscarIncs = new JButton("Buscar");
		btnBuscarIncs.setBounds(10, 109, 88, 22);
		tabInscricao.add(btnBuscarIncs);
		
		tfDisciplinahorasdiarias = new JTextField();
		tfDisciplinahorasdiarias.setBounds(300, 81, 96, 20);
		tabdisciplina.add(tfDisciplinahorasdiarias);
		tfDisciplinahorasdiarias.setColumns(10);
		
		JLabel lblHorasdiarias = new JLabel("Horas diárias");
		lblHorasdiarias.setBounds(205, 84, 86, 14);
		tabdisciplina.add(lblHorasdiarias);
		
		tfDisciplinacodigocurso = new JTextField();
		tfDisciplinacodigocurso.setBounds(301, 48, 96, 20);
		tabdisciplina.add(tfDisciplinacodigocurso);
		tfDisciplinacodigocurso.setColumns(10); 
		
		DisciplinaController Dcont = new DisciplinaController(tfDisciplinanome,tfDisciplinacodigo,tfDisciplinadia,tfDisciplinahorainicial,tfDisciplinahorasdiarias,
				tfDisciplinacodigocurso, taDisciplinaLista);
		
		JButton btnRemoverDisciplinas = new JButton("Remover");
		btnRemoverDisciplinas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnRemoverDisciplinas.setBounds(104, 108, 88, 22);
		tabdisciplina.add(btnRemoverDisciplinas);
		
		JButton btnAtualizarDisciplina = new JButton("Atualizar");
		btnAtualizarDisciplina.setBounds(203, 108, 88, 22);
		tabdisciplina.add(btnAtualizarDisciplina);
		
		CursoController Ccont = new CursoController(tfCursonome, tfCursocodigo, tfCursoarea, taCursolista);
		
		JButton btnRemoverCurso = new JButton("Remover");
		btnRemoverCurso.setBounds(165, 95, 88, 22);
		tabCurso.add(btnRemoverCurso);
		
		JButton btnAtualizarCurso = new JButton("Atualizar");
		btnAtualizarCurso.setBounds(323, 95, 88, 22);
		tabCurso.add(btnAtualizarCurso);
		
		ProfessorController Pcont = new ProfessorController(tfProfessornome, tfProfessorcpf, tfProfessorarea, tfProfessorpontos, taProfessorlista);
		
		JButton btnRemoverProfessor = new JButton("Remover");
		btnRemoverProfessor.setBounds(108, 78, 88, 22);
		tabProfessor.add(btnRemoverProfessor);
		
		JButton btnAtualizarProfessor = new JButton("Atualizar");
		btnAtualizarProfessor.setBounds(212, 78, 88, 22);
		tabProfessor.add(btnAtualizarProfessor);
		
		InscricaoController Icont = new InscricaoController(tfInscricaodisciplina, tfInscricaocpf, tfInscricaocodprocesso, taInscricaolista);
		
		JButton btnRemoverInscricao = new JButton("Remover");
		btnRemoverInscricao.setBounds(104, 109, 88, 22);
		tabInscricao.add(btnRemoverInscricao);
		
		JButton btnAtualizarInscricao = new JButton("Atualizar");
		btnAtualizarInscricao.setBounds(202, 109, 88, 22);
		tabInscricao.add(btnAtualizarInscricao);
		
		JPanel tabConsultaInscricao = new JPanel();
		tabbedPane.addTab("Consulta", null, tabConsultaInscricao, null);
		tabConsultaInscricao.setLayout(null);
		
		JTextArea taIncricaoPontos = new JTextArea();
		taIncricaoPontos.setBounds(10, 42, 401, 160);
		tabConsultaInscricao.add(taIncricaoPontos);
		
		tfSelecionaDisciplina = new JTextField();
		tfSelecionaDisciplina.setBounds(10, 11, 96, 20);
		tabConsultaInscricao.add(tfSelecionaDisciplina);
		tfSelecionaDisciplina.setColumns(10);
		
		JButton btnSelecionaDisciplina = new JButton("Buscar");
		btnSelecionaDisciplina.setBounds(117, 10, 88, 22);
		tabConsultaInscricao.add(btnSelecionaDisciplina);
		
		consultaInscricoes CIcont = new consultaInscricoes(tfSelecionaDisciplina, taIncricaoPontos);
		
		JPanel tabConsultaDisciplinaCurso = new JPanel();
		tabbedPane.addTab("Consulta Processos", null, tabConsultaDisciplinaCurso, "Consulta de Processos");
		tabConsultaDisciplinaCurso.setLayout(null);
		
		JTextArea taProcessoLista = new JTextArea();
		taProcessoLista.setBounds(10, 74, 401, 128);
		tabConsultaDisciplinaCurso.add(taProcessoLista);
		
		tfCodigoCurso = new JTextField();
		tfCodigoCurso.setBounds(10, 27, 96, 20);
		tabConsultaDisciplinaCurso.add(tfCodigoCurso);
		tfCodigoCurso.setColumns(10);
		
		JButton btnBuscarProcesso = new JButton("Buscar");
		btnBuscarProcesso.setBounds(116, 26, 88, 22);
		tabConsultaDisciplinaCurso.add(btnBuscarProcesso);
		
		ConsultaDisciplinaCursoController cont =
			    new ConsultaDisciplinaCursoController(tfCodigoCurso, taProcessoLista);

			btnBuscarProcesso.addActionListener(cont);
		
		btnSelecionaDisciplina.addActionListener(CIcont);
		
		btnRemoverDisciplinas.addActionListener(Dcont);
		btnAtualizarDisciplina.addActionListener(Dcont);
		
		btnRemoverCurso.addActionListener(Ccont);
		btnAtualizarCurso.addActionListener(Ccont);
		
		btnRemoverProfessor.addActionListener(Pcont);
		btnAtualizarProfessor.addActionListener(Pcont);
		
		btnRemoverInscricao.addActionListener(Icont);
		btnAtualizarInscricao.addActionListener(Icont);
		
		btnCadastrarDis.addActionListener(Dcont);
		btnBuscarDis.addActionListener(Dcont);
		
		btnCadastrarCurso.addActionListener(Ccont);
		btnBuscarCurso.addActionListener(Ccont);
		
		bntCadastrarProf.addActionListener(Pcont);
		bntBuscarProf.addActionListener(Pcont);
		
		btnCadastroInsc.addActionListener(Icont);
		btnBuscarIncs.addActionListener(Icont);		
		
	}
}
