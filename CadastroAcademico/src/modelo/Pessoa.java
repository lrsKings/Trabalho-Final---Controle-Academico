/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author W1021H2
 */
public abstract class Pessoa {
    private String nome;
    private String cpf;
    private String email;

    public Pessoa(String nome, String cpf, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }
    //construtor vazio
    public Pessoa(){}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //método abstrato: cada subclasse define o seu papel (polimorfismo)
    public abstract String getPapel();

    //mostra o cpf no formato 123.456.789-00
    public String getCpfFormatado(){
        if(cpf == null || cpf.length() != 11){
            return cpf;
        }
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." +
               cpf.substring(6, 9) + "-" + cpf.substring(9);
    }

    @Override
    public String toString(){
        return  getPapel() + ": " + this.nome + "\n" +
                "CPF: "     + getCpfFormatado() + "\n" +
                "Email: "   + this.email;
    }
}