/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author W1021H2
 */
public class Aluno extends Pessoa {
    private String matricula;
    
    public Aluno(String nome, String cpf, String email, String matricula) {
        super(nome, cpf, email);
        this.matricula = matricula;
    }
    
    public Aluno(){}

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public String getPapel() {
        return "Aluno";
    }

    @Override
    public String toString(){
        return  super.toString() + "\n" +
                "Matrícula: " + this.matricula;
    }
}
