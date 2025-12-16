/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import model.ModelAgenda;
import java.util.List;
import model.AgendaDao;


/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class ControllerAgenda {
    
   private AgendaDao dao = new AgendaDao();
   
   public boolean cadastrarAgenda(String nome, String data, int horario) {
     
        if (nome == null || nome.trim().isEmpty() || data == null || data.trim().isEmpty()) {
            System.err.println("Erro: Nome e data não podem ser vazios.");
            return false;
        }
        
        // cria o objeto ModelCliente
        ModelAgenda novoAgenda = new ModelAgenda(nome, data, horario);
        
        // delega a persistência ao DAO
        dao.salvar(novoAgenda);
        return true;
    }
    
 
    public ModelAgenda buscarAgendaPorNome(String nome) {
        List<ModelAgenda> agenda = dao.listarTodos();
        System.out.println(nome);
        // busca o cliente na lista
        for (ModelAgenda Agenda : agenda) {
            if (Agenda.getNome().equals(nome)) {
                return Agenda; // Agenda encontrado
            }
        }
     
        return null; // Agenda nao encontrado
    }
 
    public boolean atualizarAgenda(String nome, String data, int novaHorario) {
        // nome 
        ModelAgenda AgendaAtualizado = new ModelAgenda(nome, data, novaHorario);
        
        // delega a persistência ao DAO
        return dao.atualizar(AgendaAtualizado);
    }

   
    public boolean deletarAgenda(String data) {
        // delega a deleção ao DAO
        return dao.deletar(data);
    }

    
           
       }
   

