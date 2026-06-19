package model;

public class TarefaPrioritaria extends Tarefa {

    public TarefaPrioritaria(String titulo) {
        super(titulo);
    }

    @Override
    public String toString() {
        return "[PRIORIDADE] " + super.toString();
    }
}