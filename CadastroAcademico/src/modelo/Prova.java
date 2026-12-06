/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author W1021H2
 */
public class Prova extends Avaliacao {
    public Prova(String descricao, double nota) {
        super(descricao, nota);
    }

    @Override
    public String getTipo() {
        return "Prova";
    }

    @Override
    public double getPeso() {
        return 2; //prova vale o dobro do trabalho
    }
}