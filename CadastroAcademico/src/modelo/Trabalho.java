/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author W1021H2
 */
public class Trabalho extends Avaliacao {
    public Trabalho(String descricao, double nota) {
        super(descricao, nota);
    }

    @Override
    public String getTipo() {
        return "Trabalho";
    }

    @Override
    public double getPeso() {
        return 1;
    }
}

