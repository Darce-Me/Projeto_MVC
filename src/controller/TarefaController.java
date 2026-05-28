package controller;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.TarefaModel;

public class TarefaController {

    // Lista de tarefas
    private ArrayList<TarefaModel> lista = new ArrayList<>();

    // Método cadastrar
    public boolean adicionar(String nome) {
        if (nome.isBlank()) {
            return false;
        }
        
        // Verifica se já existe
        for (TarefaModel tarefa : lista) {
            if (tarefa.getNome().equalsIgnoreCase(nome)) {
                return false;
            }
        }

        TarefaModel tarefa = new TarefaModel(nome);
        lista.add(tarefa);
        return true;

    }

    // Método remover
    public void remover(String nome) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNome().equals(nome)) {
                lista.remove(i);
                break;
            }
        }
    }

    // Método concluir
    public void concluir(String nome) {
        for (TarefaModel tarefa : lista) {
            if (tarefa.getNome().equals(nome)) {
                tarefa.setConcluida(true);
                break;
            }
        }
    }
    
    // Método lista para o View
    public int listaV(){
        return lista.size();
    }

    // Método listar
    public ArrayList<TarefaModel> listar() {
        return lista;
    }
}
