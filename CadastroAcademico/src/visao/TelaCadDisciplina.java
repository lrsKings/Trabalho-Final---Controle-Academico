package visao;

import excecao.DadoInvalidoException;
import excecao.RegistroDuplicadoException;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Disciplina;

/**
 *
 * @author W1021H2
 */
public class TelaCadDisciplina extends javax.swing.JInternalFrame {
    TelaPrincipal telaPrincipal;
    private int posicao = -1;

    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblCarga;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtCarga;
    private javax.swing.JButton btnGravar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnProximo;

    /**
     * Creates new form TelaCadDisciplina
     */
    public TelaCadDisciplina(TelaPrincipal telaPrincipal) {
        initComponents();
        Estilo.aplicar(this);
        this.telaPrincipal = telaPrincipal;
        this.posicao = -1;
    }

    private void initComponents() {

        lblCodigo = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        lblCarga = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtNome = new javax.swing.JTextField();
        txtCarga = new javax.swing.JTextField();
        btnGravar = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();

        setClosable(true);
        setTitle("Disciplinas");
        setSize(380, 305);
        getContentPane().setLayout(null);

        lblCodigo.setText("Código");
        lblCodigo.setBounds(20, 20, 90, 25);
        txtCodigo.setBounds(120, 20, 220, 25);

        lblNome.setText("Nome");
        lblNome.setBounds(20, 55, 90, 25);
        txtNome.setBounds(120, 55, 220, 25);

        lblCarga.setText("Carga Horária (h)");
        lblCarga.setBounds(20, 90, 100, 25);
        txtCarga.setBounds(120, 90, 220, 25);

        btnGravar.setText("Gravar");
        btnGravar.setBounds(120, 135, 105, 28);
        btnGravar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarActionPerformed(evt);
            }
        });

        btnNovo.setText("Novo");
        btnNovo.setBounds(230, 135, 110, 28);
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });

        btnListar.setText("Listar Disciplinas");
        btnListar.setBounds(120, 168, 220, 28);
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.setBounds(120, 201, 220, 28);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnAnterior.setText("◀");
        btnAnterior.setToolTipText("Cadastro Anterior");
        btnAnterior.setBounds(20, 240, 60, 28);
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });

        btnProximo.setText("▶");
        btnProximo.setToolTipText("Cadastro Posterior");
        btnProximo.setBounds(280, 240, 60, 28);
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });

        getContentPane().add(lblCodigo);
        getContentPane().add(txtCodigo);
        getContentPane().add(lblNome);
        getContentPane().add(txtNome);
        getContentPane().add(lblCarga);
        getContentPane().add(txtCarga);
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
                int carga = Integer.parseInt(txtCarga.getText().trim());
                if(carga <= 0){
                    throw new DadoInvalidoException("A carga horária deve ser maior que zero!");
                }
                Disciplina disciplina = new Disciplina();
                disciplina.setCodigo(txtCodigo.getText().trim().toUpperCase());
                disciplina.setNome(txtNome.getText().trim());
                disciplina.setCargaHoraria(carga);
                String mensagem = "";

                if(posicao == -1){
                    telaPrincipal.addDisciplinaLista(disciplina);
                    mensagem = "Disciplina Cadastrada com Sucesso!";
                }else{
                    telaPrincipal.atualizarDisciplinaLista(disciplina, posicao);
                    mensagem = "Disciplina Atualizada com Sucesso!";
                }
                limparTela();
                posicao = -1;
                JOptionPane.showMessageDialog(null, mensagem);
            }catch(NumberFormatException e){
                JOptionPane.showMessageDialog(null, "A carga horária deve ser um número inteiro (ex.: 60)!");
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
        listarDisciplinas();
    }

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {
        posicao++;
        if(posicao < telaPrincipal.getListaDisciplina().size()){
            mostrarDisciplina(posicao);
        }else{
            JOptionPane.showMessageDialog(null, "Não há mais Cadastros");
            posicao = -1;
            limparTela();
        }
    }

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {
        posicao--;
        if(posicao > -1){
            mostrarDisciplina(posicao);
        }else{
            JOptionPane.showMessageDialog(null, "Não há mais Cadastros");
            posicao = -1;
            limparTela();
        }
    }

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {
        List<Disciplina> lstDisciplina = telaPrincipal.getListaDisciplina();
        if (posicao < 0 || posicao >= lstDisciplina.size()){
            JOptionPane.showMessageDialog(null, "Não há nenhum cadastro");
            return;
        }
        if (telaPrincipal.disciplinaTemMatricula(lstDisciplina.get(posicao))){
            JOptionPane.showMessageDialog(null, "Esta disciplina possui alunos matriculados. Exclua as matrículas antes!");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(null,
                "Deseja realmente excluir este cadastro?",
                "Confirmação", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION){
            lstDisciplina.remove(posicao);
            if (lstDisciplina.isEmpty()){
                posicao = -1;
                limparTela();
            }else{
                if (posicao >= lstDisciplina.size()){
                    posicao = lstDisciplina.size() -1;
                }
                mostrarDisciplina(posicao);
            }
            JOptionPane.showMessageDialog(null, "Cadastro Excluído com Sucesso");
        }
    }

    private void limparTela(){
        txtCodigo.setText("");
        txtNome.setText("");
        txtCarga.setText("");
        txtCodigo.requestFocusInWindow();
    }

    private void listarDisciplinas(){
        List<Disciplina> lstDisciplina = telaPrincipal.getListaDisciplina();
        if(lstDisciplina.isEmpty()){
            JOptionPane.showMessageDialog(null, "Não há disciplinas cadastradas");
            return;
        }
        String texto = "";
        for(Disciplina d: lstDisciplina){
            //+= --> texto = texto + concatenar
            texto += d.toString() + "\n ----------------------------- \n";
        }
        JOptionPane.showMessageDialog(null, texto);
    }

    private boolean camposPreenchidos() {
        boolean resposta = true;
        if(txtCodigo.getText().trim().length() == 0){
            resposta = false;
        }
        if(txtNome.getText().trim().length() == 0 && resposta){
            resposta = false;
        }
        if(txtCarga.getText().trim().length() == 0 && resposta){
            resposta = false;
        }
        return resposta;
    }

    private void mostrarDisciplina(int pos){
        Disciplina disciplina = telaPrincipal.getListaDisciplina().get(pos);
        txtCodigo.setText(disciplina.getCodigo());
        txtNome.setText(disciplina.getNome());
        txtCarga.setText(String.valueOf(disciplina.getCargaHoraria()));
    }
}