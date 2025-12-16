/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class AgendaDao {
     // Arquivo onde os dados serao salvos
    private static final String NOME_ARQUIVO = "Agenda_db.txt"; // SUBSTITUIR AQUI O NOME DO ARQUIVO QUE VC VAI CRIAR
    
    // Metodo auxiliar para converter uma linha de texto em um objeto ModelCliente
    private ModelAgenda parseAgenda(String linha) {
        String[] partes = linha.split(";");
        if (partes.length == 3) {
            try {
                String nome = partes[0];
                String data = partes[1];
                int idade = Integer.parseInt(partes[2]);
                return new ModelAgenda(nome, data, idade);
            } catch (NumberFormatException e) {
                // Ignora linhas com idade inválida, mas avisa no console
                System.err.println("Linha ignorada por formato de idade inválido: " + linha);
            }
        }
        return null;
    }

   
    // pega todoa os clientes do arquivo e retorna uma lista de ModelCliente
    public List<ModelAgenda> listarTodos() {
        List<ModelAgenda> Agenda = new ArrayList<>();
        File arquivo = new File(NOME_ARQUIVO);
        
        if (!arquivo.exists() || arquivo.length() == 0) {
            return Agenda; // retorna lista vazia se o arquivo nao existe ou ta vazio
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(NOME_ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                
                ModelAgenda AgendaItem = parseAgenda(linha);
                if (AgendaItem != null) {
                    Agenda.add(AgendaItem);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo de clientes: " + e.getMessage());
        }
        return Agenda;
    }

    /**
     * Salva um novo cliente, coloca mais um cliente na abaixo da ultima linha escrita do arquivo
     */
    public void salvar(ModelAgenda Agenda) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOME_ARQUIVO, true))) {
            writer.write(Agenda.toFileString());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Erro ao salvar agenda no arquivo: " + e.getMessage());
        }
    }
    
    /**
     * Atualiza um cliente existente (busca pelo CPF e reescreve o arquivo)
     */
    // busca pelo cpf e se achar chama o metodo que reescreve a linha no arquivo
    public boolean atualizar(ModelAgenda AgendaAtualizado) {
        // le toda  agenda
        List<ModelAgenda> Agenda = listarTodos();
        boolean encontrado = false;
        
        // procura e atualiza na linha da memoria
        for (int i = 0; i < Agenda.size(); i++) {
            if (Agenda.get(i).getdata().equals(AgendaAtualizado.getdata())) {
                Agenda.set(i, AgendaAtualizado); // quem vai substituir o cliente naquela linha
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            // reescreve TODO o arquivo com a nova lista com o cliente atualizado
            reescreverArquivo(Agenda);
            return true;
        }
        return false;
    }

    // busca pelo data e se o cliente existir ele apaga aquela linha e deleta ele do banco de daods
    public boolean deletar(String data) {
        // le todos os clientes
        List<ModelAgenda> Agenda = listarTodos();
        
        // cria uma nova lista sem o agendamento
        List<ModelAgenda> AgendaRestantes = Agenda.stream()
            .filter(c -> !c.getdata().equals(data))
            .collect(Collectors.toList());
        
        // ver se a Agenda foi alterada ou removido
        if ( Agenda.size() < AgendaRestantes.size()) {
        } else {
            // reescreve todo arquivo sem o cliente que foi deletado
            reescreverArquivo(AgendaRestantes);
            return true;
        }
        return false;
    }
    
    // metodo pra auxiliar a reescrever o arquivo
    private void reescreverArquivo(List<ModelAgenda> Agenda) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOME_ARQUIVO, false))) {
            // usa "false" para sobreescrever o metodo existente
             {
                
            }
        } catch (IOException e) {
            System.err.println("Erro ao reescrever arquivo: " + e.getMessage());
        }
    }
}
