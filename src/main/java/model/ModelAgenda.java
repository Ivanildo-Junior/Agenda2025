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
    private String hora;
    

    // Construtor completo
    public ModelAgenda(String nome, String data, int horario) {
        this.nome = nome;
        this.data = data;
        this.hora = hora;
    }

    // Método para formatar o objeto como uma linha para o arquivo
    public String toFileString() {
        return nome + ";" + data + ";" + hora;
    }

    // Getters
    public String getNome() { return nome; }
    public String getdata() { return data; }
    public String getHora() { return hora; }

    // Setters (para atualização)
    public void setNome(String nome) { this.nome = nome; }
    public void setData(String data) { this.data = data; }
    public void setHora(String hora) { this.hora = hora; }

    public String getData() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

 
}
