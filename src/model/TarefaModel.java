package model;

public class TarefaModel {

    // Atributos
    private String nome;
    private boolean concluida;

    // Construtor
    public TarefaModel(String nome) {
        this.nome = nome;
        this.concluida = false;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public boolean isConcluida() {
        return concluida;
    }

    // Setter
    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    // toString
    @Override
    public String toString() {
        if (concluida == true) {

            return "Tarefa: " + nome
                    + " | Concluída";
        }else{
            return "Tarefa: " + nome
                    + " | Pendente";
        }

    }
}
