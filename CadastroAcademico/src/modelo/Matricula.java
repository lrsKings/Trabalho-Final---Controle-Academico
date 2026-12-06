package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author W1021H2
 */
//liga um aluno a uma disciplina e guarda as avaliações e as faltas
//é aqui que ficam o cálculo da média e a situação do aluno
public class Matricula implements Calculavel {
    private Aluno aluno;
    private Disciplina disciplina;
    private List<Avaliacao> listaAvaliacao = new ArrayList<>();
    private int faltas;

    public Matricula(Aluno aluno, Disciplina disciplina) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.faltas = 0;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public int getFaltas() {
        return faltas;
    }

    public void setFaltas(int faltas) {
        this.faltas = faltas;
    }

    public List<Avaliacao> getListaAvaliacao() {
        return listaAvaliacao;
    }

    //o aluno pode faltar no máximo 25% da carga horária
    public int getLimiteFaltas(){
        return disciplina.getCargaHoraria() / 4;
    }

    //média ponderada: cada avaliação tem o seu peso (prova = 2, trabalho = 1)
    @Override
    public double calcularMedia() {
        double soma = 0;
        double pesos = 0;
        for(Avaliacao a: listaAvaliacao){
            soma += a.getNota() * a.getPeso();
            pesos += a.getPeso();
        }
        if(pesos == 0){
            return 0;
        }
        return soma / pesos;
    }

    @Override
    public String getSituacao() {
        if(faltas > getLimiteFaltas()){
            return "Reprovado por falta";
        }
        if(listaAvaliacao.isEmpty()){
            return "Em andamento";
        }
        double media = calcularMedia();
        if(media >= 7){
            return "Aprovado";
        }else if(media >= 5){
            return "Recuperação";
        }else{
            return "Reprovado";
        }
    }

    //texto do boletim do aluno nesta disciplina
    public String gerarBoletim(){
        String texto = "BOLETIM\n\n";
        texto += "Aluno: " + aluno.getNome() + " (" + aluno.getMatricula() + ")\n";
        texto += "Disciplina: " + disciplina.getCodigo() + " - " + disciplina.getNome() + "\n\n";
        texto += "Avaliações:\n";
        if(listaAvaliacao.isEmpty()){
            texto += "  (nenhuma lançada)\n";
        }
        for(Avaliacao a: listaAvaliacao){
            texto += "  " + a.toString() + " (peso " + (int) a.getPeso() + ")\n";
        }
        texto += "\nMédia: " + String.format("%.2f", calcularMedia()) + "\n";
        texto += "Faltas: " + faltas + " (limite " + getLimiteFaltas() + ")\n";
        texto += "Situação: " + getSituacao();
        return texto;
    }

    @Override
    public String toString(){
        return  "Aluno: "      + aluno.getNome() + "\n" +
                "Disciplina: " + disciplina.getNome() + "\n" +
                "Média: "      + String.format("%.2f", calcularMedia()) + "\n" +
                "Faltas: "     + faltas + " (limite " + getLimiteFaltas() + ")\n" +
                "Situação: "   + getSituacao();
    }
}