package visao;

import excecao.DadoInvalidoException;
import excecao.RegistroDuplicadoException;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Aluno;
import modelo.Avaliacao;
import modelo.Disciplina;
import modelo.Matricula;
import modelo.Prova;
import modelo.Trabalho;

/**
 *
 * @author W1021H2
 */
public class TelaMatricula extends javax.swing.JInternalFrame {
    TelaPrincipal telaPrincipal;
    private int posicao = -1;

    private javax.swing.JLabel lblAluno;
    private javax.swing.JLabel lblDisciplina;
    private javax.swing.JComboBox<String> cmbAluno;
    private javax.swing.JComboBox<String> cmbDisciplina;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnGravar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnBoletim;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JTextField txtDescricao;
    private javax.swing.JLabel lblNota;
    private javax.swing.JTextField txtNota;
    private javax.swing.JButton btnLancarNota;
    private javax.swing.JButton btnRemoverNota;
    private javax.swing.JList<String> lstAvaliacoes;
    private javax.swing.DefaultListModel<String> modeloAvaliacoes;
    private javax.swing.JScrollPane scrollAvaliacoes;
    private javax.swing.JLabel lblFaltas;
    private javax.swing.JTextField txtFaltas;
    private javax.swing.JButton btnFaltas;
    private javax.swing.JLabel lblMedia;
    private javax.swing.JLabel lblSituacao;

    /**
     * Creates new form TelaMatricula
     */
    public TelaMatricula(TelaPrincipal telaPrincipal) {
        initComponents();
        Estilo.aplicar(this);
        this.telaPrincipal = telaPrincipal;
        this.posicao = -1;
        carregarCombos();
    }

    private void initComponents() {

        lblAluno = new javax.swing.JLabel();
        lblDisciplina = new javax.swing.JLabel();
        cmbAluno = new javax.swing.JComboBox<>();
        cmbDisciplina = new javax.swing.JComboBox<>();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnGravar = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnBoletim = new javax.swing.JButton();
        lblTipo = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox<>();
        lblDescricao = new javax.swing.JLabel();
        txtDescricao = new javax.swing.JTextField();
        lblNota = new javax.swing.JLabel();
        txtNota = new javax.swing.JTextField();
        btnLancarNota = new javax.swing.JButton();
        btnRemoverNota = new javax.swing.JButton();
        modeloAvaliacoes = new javax.swing.DefaultListModel<>();
        lstAvaliacoes = new javax.swing.JList<>(modeloAvaliacoes);
        scrollAvaliacoes = new javax.swing.JScrollPane(lstAvaliacoes);
        lblFaltas = new javax.swing.JLabel();
        txtFaltas = new javax.swing.JTextField();
        btnFaltas = new javax.swing.JButton();
        lblMedia = new javax.swing.JLabel();
        lblSituacao = new javax.swing.JLabel();

        setClosable(true);
        setTitle("Matrículas e Notas");
        setSize(520, 500);
        getContentPane().setLayout(null);

        lblAluno.setText("Aluno");
        lblAluno.setBounds(20, 15, 80, 25);
        cmbAluno.setBounds(110, 15, 380, 25);

        lblDisciplina.setText("Disciplina");
        lblDisciplina.setBounds(20, 50, 80, 25);
        cmbDisciplina.setBounds(110, 50, 380, 25);

        btnAnterior.setText("◀");
        btnAnterior.setToolTipText("Cadastro Anterior");
        btnAnterior.setBounds(20, 90, 55, 28);
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });

        btnProximo.setText("▶");
        btnProximo.setToolTipText("Cadastro Posterior");
        btnProximo.setBounds(80, 90, 55, 28);
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });

        btnGravar.setText("Gravar");
        btnGravar.setBounds(145, 90, 100, 28);
        btnGravar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarActionPerformed(evt);
            }
        });

        btnNovo.setText("Novo");
        btnNovo.setBounds(250, 90, 100, 28);
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.setBounds(355, 90, 100, 28);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnListar.setText("Listar Matrículas");
        btnListar.setBounds(20, 125, 160, 28);
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        btnBoletim.setText("Ver Boletim");
        btnBoletim.setBounds(185, 125, 120, 28);
        btnBoletim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBoletimActionPerformed(evt);
            }
        });

        lblTipo.setText("Tipo");
        lblTipo.setBounds(20, 175, 40, 25);
        cmbTipo.addItem("Prova");
        cmbTipo.addItem("Trabalho");
        cmbTipo.setBounds(60, 175, 100, 25);

        lblDescricao.setText("Descrição");
        lblDescricao.setBounds(175, 175, 65, 25);
        txtDescricao.setBounds(240, 175, 110, 25);

        lblNota.setText("Nota (0 a 10)");
        lblNota.setBounds(360, 175, 80, 25);
        txtNota.setBounds(440, 175, 50, 25);

        btnLancarNota.setText("Lançar Nota");
        btnLancarNota.setBounds(20, 210, 120, 28);
        btnLancarNota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLancarNotaActionPerformed(evt);
            }
        });

        btnRemoverNota.setText("Remover Nota Selecionada");
        btnRemoverNota.setBounds(145, 210, 210, 28);
        btnRemoverNota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverNotaActionPerformed(evt);
            }
        });

        scrollAvaliacoes.setBounds(20, 245, 470, 100);

        lblFaltas.setText("Faltas (horas-aula)");
        lblFaltas.setBounds(20, 360, 120, 25);
        txtFaltas.setBounds(145, 360, 60, 25);

        btnFaltas.setText("Atualizar Faltas");
        btnFaltas.setBounds(215, 358, 140, 28);
        btnFaltas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFaltasActionPerformed(evt);
            }
        });

        lblMedia.setText("Média: --");
        lblMedia.setBounds(20, 405, 200, 25);
        lblSituacao.setText("Situação: --");
        lblSituacao.setBounds(230, 405, 260, 25);

        getContentPane().add(lblAluno);
        getContentPane().add(cmbAluno);
        getContentPane().add(lblDisciplina);
        getContentPane().add(cmbDisciplina);
        getContentPane().add(btnAnterior);
        getContentPane().add(btnProximo);
        getContentPane().add(btnGravar);
        getContentPane().add(btnNovo);
        getContentPane().add(btnExcluir);
        getContentPane().add(btnListar);
        getContentPane().add(btnBoletim);
        getContentPane().add(lblTipo);
        getContentPane().add(cmbTipo);
        getContentPane().add(lblDescricao);
        getContentPane().add(txtDescricao);
        getContentPane().add(lblNota);
        getContentPane().add(txtNota);
        getContentPane().add(btnLancarNota);
        getContentPane().add(btnRemoverNota);
        getContentPane().add(scrollAvaliacoes);
        getContentPane().add(lblFaltas);
        getContentPane().add(txtFaltas);
        getContentPane().add(btnFaltas);
        getContentPane().add(lblMedia);
        getContentPane().add(lblSituacao);
    }

    private void carregarCombos(){
        cmbAluno.removeAllItems();
        for(Aluno a: telaPrincipal.getListaAluno()){
            cmbAluno.addItem(a.getNome() + " (" + a.getMatricula() + ")");
        }
        cmbDisciplina.removeAllItems();
        for(Disciplina d: telaPrincipal.getListaDisciplina()){
            cmbDisciplina.addItem(d.getCodigo() + " - " + d.getNome());
        }
    }

    private void btnGravarActionPerformed(java.awt.event.ActionEvent evt) {
        if(posicao != -1){
            JOptionPane.showMessageDialog(null, "Esta matrícula já está gravada. Clique em Novo para matricular outro aluno!");
            return;
        }
        if(cmbAluno.getSelectedIndex() == -1 || cmbDisciplina.getSelectedIndex() == -1){
            JOptionPane.showMessageDialog(null, "Cadastre pelo menos um aluno e uma disciplina antes!");
            return;
        }
        Aluno aluno = telaPrincipal.getListaAluno().get(cmbAluno.getSelectedIndex());
        Disciplina disciplina = telaPrincipal.getListaDisciplina().get(cmbDisciplina.getSelectedIndex());
        try{
            //adicionar essa matrícula na lista da tela principal
            telaPrincipal.addMatriculaLista(new Matricula(aluno, disciplina));
            //fica posicionado na matrícula nova para já lançar as notas
            posicao = telaPrincipal.getListaMatricula().size() - 1;
            mostrarMatricula(posicao);
            JOptionPane.showMessageDialog(null, "Matrícula Realizada com Sucesso!");
        }catch(RegistroDuplicadoException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {
        posicao = -1;
        limparTela();
    }

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {
        posicao++;
        if(posicao < telaPrincipal.getListaMatricula().size()){
            mostrarMatricula(posicao);
        }else{
            JOptionPane.showMessageDialog(null, "Não há mais Cadastros");
            posicao = -1;
            limparTela();
        }
    }

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {
        posicao--;
        if(posicao > -1){
            mostrarMatricula(posicao);
        }else{
            JOptionPane.showMessageDialog(null, "Não há mais Cadastros");
            posicao = -1;
            limparTela();
        }
    }

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {
        List<Matricula> lstMatricula = telaPrincipal.getListaMatricula();
        if (posicao < 0 || posicao >= lstMatricula.size()){
            JOptionPane.showMessageDialog(null, "Não há nenhum cadastro");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(null,
                "Excluir esta matrícula apaga também as notas e faltas. Deseja continuar?",
                "Confirmação", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION){
            lstMatricula.remove(posicao);
            if (lstMatricula.isEmpty()){
                posicao = -1;
                limparTela();
            }else{
                if (posicao >= lstMatricula.size()){
                    posicao = lstMatricula.size() -1;
                }
                mostrarMatricula(posicao);
            }
            JOptionPane.showMessageDialog(null, "Cadastro Excluído com Sucesso");
        }
    }

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {
        listarMatriculas();
    }

    private void btnBoletimActionPerformed(java.awt.event.ActionEvent evt) {
        if(!existeMatriculaSelecionada()){
            return;
        }
        Matricula matricula = telaPrincipal.getListaMatricula().get(posicao);
        JOptionPane.showMessageDialog(null, matricula.gerarBoletim());
    }

    private void btnLancarNotaActionPerformed(java.awt.event.ActionEvent evt) {
        if(!existeMatriculaSelecionada()){
            return;
        }
        Matricula matricula = telaPrincipal.getListaMatricula().get(posicao);
        try{
            //se digitar letras na nota cai no catch do NumberFormatException
            double nota = Double.parseDouble(txtNota.getText().trim().replace(',', '.'));
            String descricao = txtDescricao.getText().trim();
            if(descricao.length() == 0){
                throw new DadoInvalidoException("Informe a descrição da avaliação (ex.: P1)!");
            }
            if(nota < 0 || nota > 10){
                throw new DadoInvalidoException("A nota deve estar entre 0 e 10!");
            }
            //polimorfismo: a variável é Avaliacao, mas o objeto é Prova ou Trabalho
            Avaliacao avaliacao;
            if(cmbTipo.getSelectedItem().equals("Prova")){
                avaliacao = new Prova(descricao, nota);
            }else{
                avaliacao = new Trabalho(descricao, nota);
            }
            matricula.getListaAvaliacao().add(avaliacao);
            txtDescricao.setText("");
            txtNota.setText("");
            atualizarResumo(matricula);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Nota inválida! Digite um número entre 0 e 10 (ex.: 7,5)");
        }catch(DadoInvalidoException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void btnRemoverNotaActionPerformed(java.awt.event.ActionEvent evt) {
        if(!existeMatriculaSelecionada()){
            return;
        }
        int indice = lstAvaliacoes.getSelectedIndex();
        if(indice == -1){
            JOptionPane.showMessageDialog(null, "Selecione uma nota na lista!");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(null,
                "Deseja realmente remover esta nota?",
                "Confirmação", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION){
            Matricula matricula = telaPrincipal.getListaMatricula().get(posicao);
            matricula.getListaAvaliacao().remove(indice);
            atualizarResumo(matricula);
        }
    }

    private void btnFaltasActionPerformed(java.awt.event.ActionEvent evt) {
        if(!existeMatriculaSelecionada()){
            return;
        }
        Matricula matricula = telaPrincipal.getListaMatricula().get(posicao);
        try{
            int faltas = Integer.parseInt(txtFaltas.getText().trim());
            if(faltas < 0){
                throw new DadoInvalidoException("O número de faltas não pode ser negativo!");
            }
            matricula.setFaltas(faltas);
            atualizarResumo(matricula);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "As faltas devem ser um número inteiro!");
        }catch(DadoInvalidoException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private boolean existeMatriculaSelecionada(){
        if(posicao < 0 || posicao >= telaPrincipal.getListaMatricula().size()){
            JOptionPane.showMessageDialog(null, "Grave uma matrícula ou navegue até uma com ◀ ▶!");
            return false;
        }
        return true;
    }

    private void limparTela(){
        cmbAluno.setEnabled(true);
        cmbDisciplina.setEnabled(true);
        modeloAvaliacoes.clear();
        txtDescricao.setText("");
        txtNota.setText("");
        txtFaltas.setText("");
        lblMedia.setText("Média: --");
        lblSituacao.setText("Situação: --");
    }

    private void listarMatriculas(){
        List<Matricula> lstMatricula = telaPrincipal.getListaMatricula();
        if(lstMatricula.isEmpty()){
            JOptionPane.showMessageDialog(null, "Não há matrículas cadastradas");
            return;
        }
        String texto = "";
        for(Matricula m: lstMatricula){
            texto += m.toString() + "\n ----------------------------- \n";
        }
        JOptionPane.showMessageDialog(null, texto);
    }

    private void mostrarMatricula(int pos){
        Matricula matricula = telaPrincipal.getListaMatricula().get(pos);
        cmbAluno.setSelectedIndex(telaPrincipal.getListaAluno().indexOf(matricula.getAluno()));
        cmbDisciplina.setSelectedIndex(telaPrincipal.getListaDisciplina().indexOf(matricula.getDisciplina()));
        cmbAluno.setEnabled(false);
        cmbDisciplina.setEnabled(false);
        atualizarResumo(matricula);
    }

    private void atualizarResumo(Matricula matricula){
        modeloAvaliacoes.clear();
        for(Avaliacao a: matricula.getListaAvaliacao()){
            modeloAvaliacoes.addElement(a.toString() + " (peso " + (int) a.getPeso() + ")");
        }
        txtFaltas.setText(String.valueOf(matricula.getFaltas()));
        lblMedia.setText("Média: " + String.format("%.2f", matricula.calcularMedia()));
        lblSituacao.setText("Situação: " + matricula.getSituacao());
    }
}