/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class ModelAgenda {
     private String nome;
    private String data;
    private int horario;
    

    // Construtor completo
    public ModelAgenda(String nome, String data, int horario) {
        this.nome = nome;
        this.data = data;
        this.horario = horario;
    }

    // Método para formatar o objeto como uma linha para o arquivo
    public String toFileString() {
        return nome + ";" + data + ";" + horario;
    }

    // Getters
    public String getNome() { return nome; }
    public String getCpf() { return data; }
    public int getIdade() { return horario; }

    // Setters (para atualização)
    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf) { this.data = data; }
    public void setIdade(int idade) { this.horario = horario; }

    void add(ModelAgenda Agenda) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
