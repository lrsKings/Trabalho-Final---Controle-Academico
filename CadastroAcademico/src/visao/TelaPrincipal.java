package visao;

import excecao.RegistroDuplicadoException;
import java.util.ArrayList;
import java.util.List;
import modelo.Aluno;
import modelo.Disciplina;
import modelo.Matricula;

/**
 *
 * @author W1021H2
 */
public class TelaPrincipal extends javax.swing.JFrame {

    //as listas ficam aqui na tela principal, as outras telas acessam por aqui
    private List<Aluno> listaAluno = new ArrayList<>();
    private List<Disciplina> listaDisciplina = new ArrayList<>();
    private List<Matricula> listaMatricula = new ArrayList<>();

    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu menuArquivo;
    private javax.swing.JMenu menuCadastros;
    private javax.swing.JMenu menuAcademico;
    private javax.swing.JMenuItem itemSair;
    private javax.swing.JMenuItem itemAlunos;
    private javax.swing.JMenuItem itemDisciplinas;
    private javax.swing.JMenuItem itemMatriculas;
    private javax.swing.JMenuItem itemNotas;

    /**
     * Creates new form TelaPrincipal
     */
    public TelaPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuArquivo = new javax.swing.JMenu();
        menuCadastros = new javax.swing.JMenu();
        menuAcademico = new javax.swing.JMenu();
        itemSair = new javax.swing.JMenuItem();
        itemAlunos = new javax.swing.JMenuItem();
        itemDisciplinas = new javax.swing.JMenuItem();
        itemMatriculas = new javax.swing.JMenuItem();
        itemNotas = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Controle Acadêmico");
        setBackground(new java.awt.Color(0, 18, 54));

        jDesktopPane1.setBackground(Estilo.FUNDO);
        jDesktopPane1.setBorder(new javax.swing.border.LineBorder(Estilo.AZUL, 2, true));
        jDesktopPane1.setPreferredSize(new java.awt.Dimension(900, 650));

        jMenuBar1.setBackground(Estilo.FUNDO);
        jMenuBar1.setBorder(new javax.swing.border.LineBorder(Estilo.AZUL, 2, true));
        jMenuBar1.setOpaque(true);

        menuArquivo.setForeground(Estilo.AZUL);
        menuArquivo.setText("Arquivo");

        itemSair.setText("Sair");
        itemSair.addActionListener(this::itemSairActionPerformed);
        menuArquivo.add(itemSair);

        jMenuBar1.add(menuArquivo);

        menuCadastros.setForeground(Estilo.AZUL);
        menuCadastros.setText("Cadastros");

        itemAlunos.setText("Alunos");
        itemAlunos.addActionListener(this::itemAlunosActionPerformed);
        menuCadastros.add(itemAlunos);

        itemDisciplinas.setText("Disciplinas");
        itemDisciplinas.addActionListener(this::itemDisciplinasActionPerformed);
        menuCadastros.add(itemDisciplinas);

        jMenuBar1.add(menuCadastros);

        menuAcademico.setForeground(Estilo.AZUL);
        menuAcademico.setText("Acadêmico");

        itemMatriculas.setText("Matrículas");
        itemMatriculas.addActionListener(this::itemMatriculasActionPerformed);
        menuAcademico.add(itemMatriculas);

        itemNotas.setText("Notas");
        itemNotas.addActionListener(this::itemMatriculasActionPerformed);
        menuAcademico.add(itemNotas);

        jMenuBar1.add(menuAcademico);

        setJMenuBar(jMenuBar1);

        getContentPane().add(jDesktopPane1);
        pack();
    }

    private void itemAlunosActionPerformed(java.awt.event.ActionEvent evt) {
        TelaCadAluno telaCadAluno = new TelaCadAluno(this);
        jDesktopPane1.add(telaCadAluno);
        telaCadAluno.setLocation(20, 20);
        telaCadAluno.setVisible(true);
    }

    private void itemDisciplinasActionPerformed(java.awt.event.ActionEvent evt) {
        TelaCadDisciplina telaCadDisciplina = new TelaCadDisciplina(this);
        jDesktopPane1.add(telaCadDisciplina);
        telaCadDisciplina.setLocation(60, 60);
        telaCadDisciplina.setVisible(true);
    }

    private void itemMatriculasActionPerformed(java.awt.event.ActionEvent evt) {
        TelaMatricula telaMatricula = new TelaMatricula(this);
        jDesktopPane1.add(telaMatricula);
        telaMatricula.setLocation(100, 20);
        telaMatricula.setVisible(true);
    }

    private void itemSairActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    public List<Aluno> getListaAluno() {
        return listaAluno;
    }

    public void addAlunoLista(Aluno aluno) throws RegistroDuplicadoException {
        verificarAlunoDuplicado(aluno, -1);
        listaAluno.add(aluno);
    }

    public void atualizarAlunoLista(Aluno aluno, int posicao) throws RegistroDuplicadoException {
        verificarAlunoDuplicado(aluno, posicao);
        Aluno existente = listaAluno.get(posicao);
        existente.setMatricula(aluno.getMatricula());
        existente.setNome(aluno.getNome());
        existente.setCpf(aluno.getCpf());
        existente.setEmail(aluno.getEmail());
    }

    private void verificarAlunoDuplicado(Aluno novo, int posicaoIgnorada) throws RegistroDuplicadoException {
        for(int i = 0; i < listaAluno.size(); i++){
            if(i != posicaoIgnorada){
                Aluno a = listaAluno.get(i);
                if(a.getMatricula().equalsIgnoreCase(novo.getMatricula())){
                    throw new RegistroDuplicadoException("Já existe um aluno com esta matrícula!");
                }
                if(a.getCpf().equals(novo.getCpf())){
                    throw new RegistroDuplicadoException("Já existe um aluno com este CPF!");
                }
            }
        }
    }

    public boolean alunoTemMatricula(Aluno aluno) {
        for(Matricula m: listaMatricula){
            if(m.getAluno() == aluno){
                return true;
            }
        }
        return false;
    }

    public List<Disciplina> getListaDisciplina() {
        return listaDisciplina;
    }

    public void addDisciplinaLista(Disciplina disciplina) throws RegistroDuplicadoException {
        verificarDisciplinaDuplicada(disciplina, -1);
        listaDisciplina.add(disciplina);
    }

    public void atualizarDisciplinaLista(Disciplina disciplina, int posicao) throws RegistroDuplicadoException {
        verificarDisciplinaDuplicada(disciplina, posicao);
        Disciplina existente = listaDisciplina.get(posicao);
        existente.setCodigo(disciplina.getCodigo());
        existente.setNome(disciplina.getNome());
        existente.setCargaHoraria(disciplina.getCargaHoraria());
    }

    private void verificarDisciplinaDuplicada(Disciplina nova, int posicaoIgnorada) throws RegistroDuplicadoException {
        for(int i = 0; i < listaDisciplina.size(); i++){
            if(i != posicaoIgnorada){
                if(listaDisciplina.get(i).getCodigo().equalsIgnoreCase(nova.getCodigo())){
                    throw new RegistroDuplicadoException("Já existe uma disciplina com este código!");
                }
            }
        }
    }

    public boolean disciplinaTemMatricula(Disciplina disciplina) {
        for(Matricula m: listaMatricula){
            if(m.getDisciplina() == disciplina){
                return true;
            }
        }
        return false;
    }

    public List<Matricula> getListaMatricula() {
        return listaMatricula;
    }

    public void addMatriculaLista(Matricula matricula) throws RegistroDuplicadoException {
        for(Matricula m: listaMatricula){
            if(m.getAluno() == matricula.getAluno() && m.getDisciplina() == matricula.getDisciplina()){
                throw new RegistroDuplicadoException("Este aluno já está matriculado nesta disciplina!");
            }
        }
        listaMatricula.add(matricula);
    }
}