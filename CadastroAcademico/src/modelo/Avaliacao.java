package modelo;

/**
 *
 * @author W1021H2
 */
//classe abstrata: cada tipo de avaliação define o seu tipo e o seu peso (polimorfismo)
public abstract class Avaliacao {
    private String descricao;
    private double nota;

    public Avaliacao(String descricao, double nota) {
        this.descricao = descricao;
        this.nota = nota;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    //nome do tipo da avaliação (ex.: Prova)
    public abstract String getTipo();

    //peso da avaliação no cálculo da média
    public abstract double getPeso();

    @Override
    public String toString(){
        return getTipo() + " - " + descricao + ": " + String.format("%.2f", nota);
    }
}