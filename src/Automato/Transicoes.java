package Automato;

import java.util.ArrayList;

public class Transicoes {
    ArrayList<Transicao> transicoes = new ArrayList<>();

    Transicoes() {}

    void addTransicao(String estadoInicial, String letraConsumida, String estadoFinal) {
        this.transicoes.add(new Transicao(estadoInicial, letraConsumida, estadoFinal));
    }
    
    String consumir(String estado, String letra) {
        Transicao t = this.buscar(estado, letra);
        

        if (t == null) {
            return null;
        }

        return t.estadoFinal;
    }

    Transicao buscar(String estadoInicial, String letraConsumida) {
        for (Transicao t : this.transicoes) {
            if (t.estadoInicial.equals(estadoInicial) && t.letraConsumida.equals(letraConsumida)) {
                return t;
            }
        }
        return null;
    }
}
