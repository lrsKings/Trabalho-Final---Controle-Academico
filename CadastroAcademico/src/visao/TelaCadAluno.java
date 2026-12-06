package visao;

import excecao.DadoInvalidoException;
import excecao.RegistroDuplicadoException;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Aluno;

/**
 *
 * @author W1021H2
 */
public class TelaCadAluno extends javax.swing.JInternalFrame {
    TelaPrincipal telaPrincipal;
    private int posicao = -1;

    private javax.swing.JLabel lblMatricula;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblCpf;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JTextField txtMatricula;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JButton btnGravar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnProximo;

    /**
     * Creates new form TelaCadAluno
     */
    public TelaCadAluno(TelaPrincipal telaPrincipal) {
        initComponents();
        Estilo.aplicar(this);
        this.telaPrincipal = telaPrincipal;
        this.posicao = -1;
    }

    private void initComponents() {

        lblMatricula = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        lblCpf = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        txtMatricula = new javax.swing.JTextField();
        txtNome = new javax.swing.JTextField();
        txtCpf = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        btnGravar = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();

        setClosable(true);
        setTitle("Alunos");
        setSize(360, 340);
        getContentPane().setLayout(null);

        lblMatricula.setText("Matrícula");
        lblMatricula.setBounds(20, 20, 70, 25);
        txtMatricula.setBounds(100, 20, 220, 25);

        lblNome.setText("Nome");
        lblNome.setBounds(20, 55, 70, 25);
        txtNome.setBounds(100, 55, 220, 25);

        lblCpf.setText("CPF");
        lblCpf.setBounds(20, 90, 70, 25);
        txtCpf.setBounds(100, 90, 220, 25);

        lblEmail.setText("Email");
        lblEmail.setBounds(20, 125, 70, 25);
        txtEmail.setBounds(100, 125, 220, 25);

        btnGravar.setText("Gravar");
        btnGravar.setBounds(100, 170, 105, 28);
        btnGravar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarActionPerformed(evt);
            }
        });

        btnNovo.setText("Novo");
        btnNovo.setBounds(210, 170, 110, 28);
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });

        btnListar.setText("Listar Alunos");
        btnListar.setBounds(100, 203, 220, 28);
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.setBounds(100, 236, 220, 28);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnAnterior.setText("◀");
        btnAnterior.setToolTipText("Cadastro Anterior");
        btnAnterior.setBounds(20, 275, 60, 28);
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });

        btnProximo.setText("▶");
        btnProximo.setToolTipText("Cadastro Posterior");
        btnProximo.setBounds(260, 275, 60, 28);
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });

        getContentPane().add(lblMatricula);
        getContentPane().add(txtMatricula);
        getContentPane().add(lblNome);
        getContentPane().add(txtNome);
        getContentPane().add(lblCpf);
        getContentPane().add(txtCpf);
        getContentPane().add(lblEmail);
        getContentPane().add(txtEmail);
        getContentPane().add(btnGravar);
        getContentPane().add(btnNovo);
        getContentPane().add(btnListar);
        getContentPane().add(btnExcluir);
        getContentPane().add(btnAnterior);
        getContentPane().add(btnProximo);
    }

    private void btnGravarActionPerformed(java.awt.event.ActionEvent evt) {
        if(camposPreenchidos()){
            try{
                validarDados();
                Aluno aluno = new Aluno();
                aluno.setMatricula(txtMatricula.getText().trim());
                aluno.setNome(txtNome.getText().trim());
                //guarda só os números do CPF
                aluno.setCpf(txtCpf.getText().replaceAll("\\D", ""));
                aluno.setEmail(txtEmail.getText().trim());
                String mensagem = "";
                //se a variável posição == -1 gravar novo registro
                //senão (!=) atualizar registro

                //adicionar esse aluno na lista da tela principal
                if(posicao == -1){
                    telaPrincipal.addAlunoLista(aluno);
                    mensagem = "Aluno Cadastrado com Sucesso!";
                }else{
                    telaPrincipal.atualizarAlunoLista(aluno, posicao);
                    mensagem = "Aluno Atualizado com Sucesso!";
                }
                limparTela();
                posicao = -1;
                JOptionPane.showMessageDialog(null, mensagem);
            }catch(DadoInvalidoException e){
                JOptionPane.showMessageDialog(null, e.getMessage());
            }catch(RegistroDuplicadoException e){
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }else{
            JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
        }
    }

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {
        posicao = -1;
        limparTela();
    }

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {
        listarAlunos();
    }

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {
        posicao++;
        if(posicao < telaPrincipal.getListaAluno().size()){
            mostrarAluno(posicao);
        }else{
            JOptionPane.showMessageDialog(null, "Não há mais Cadastros");
            posicao = -1;
            limparTela();
        }
    }

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {
        posicao--;
        if(posicao > -1){
            mostrarAluno(posicao);
        }else{
            JOptionPane.showMessageDialog(null, "Não há mais Cadastros");
            posicao = -1;
            limparTela();
        }
    }

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {
        List<Aluno> lstAluno = telaPrincipal.getListaAluno();
        if (posicao < 0 || posicao >= lstAluno.size()){
            JOptionPane.showMessageDialog(null, "Não há nenhum cadastro");
            return;
        }
        if (telaPrincipal.alunoTemMatricula(lstAluno.get(posicao))){
            JOptionPane.showMessageDialog(null, "Este aluno possui matrículas. Exclua as matrículas antes!");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(null,
                "Deseja realmente excluir este cadastro?",
                "Confirmação", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION){
            lstAluno.remove(posicao);
            if (lstAluno.isEmpty()){
                posicao = -1;
                limparTela();
            }else{
                if (posicao >= lstAluno.size()){
                    posicao = lstAluno.size() -1;
                }
                mostrarAluno(posicao);
            }
            JOptionPane.showMessageDialog(null, "Cadastro Excluído com Sucesso");
        }
    }

    private void limparTela(){
        txtMatricula.setText("");
        txtNome.setText("");
        txtCpf.setText("");
        txtEmail.setText("");
        txtMatricula.requestFocusInWindow();
    }

    private void listarAlunos(){
        List<Aluno> lstAluno = telaPrincipal.getListaAluno();
        if(lstAluno.isEmpty()){
            JOptionPane.showMessageDialog(null, "Não há alunos cadastrados");
            return;
        }
        String texto = "";
        for(Aluno a: lstAluno){
            texto += a.toString() + "\n ----------------------------- \n";
        }
        JOptionPane.showMessageDialog(null, texto);
    }

    private boolean camposPreenchidos() {
        boolean resposta = true;
        if(txtMatricula.getText().trim().length() == 0){
            resposta = false;
        }
        if(txtNome.getText().trim().length() == 0 && resposta){
            resposta = false;
        }
        if(txtCpf.getText().trim().length() == 0 && resposta){
            resposta = false;
        }
        if(txtEmail.getText().trim().length() == 0 && resposta){
            resposta = false;
        }
        return resposta;
    }

    private void validarDados() throws DadoInvalidoException {
        String cpf = txtCpf.getText().replaceAll("\\D", "");
        if(cpf.length() != 11){
            throw new DadoInvalidoException("O CPF deve ter 11 dígitos!");
        }
        if(!txtEmail.getText().trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")){
            throw new DadoInvalidoException("Email inválido! Exemplo: nome@email.com");
        }
    }

    private void mostrarAluno(int pos){
        Aluno aluno = telaPrincipal.getListaAluno().get(pos);
        txtMatricula.setText(aluno.getMatricula());
        txtNome.setText(aluno.getNome());
        txtCpf.setText(aluno.getCpfFormatado());
        txtEmail.setText(aluno.getEmail());
    }
}