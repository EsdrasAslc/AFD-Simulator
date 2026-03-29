package Automato;

public class Transicao {
    String estadoInicial;
    String letraConsumida;
    String estadoFinal;

    Transicao(String estadoInicial, String letraConsumida, String estadoFinal) {
        this.estadoInicial = estadoInicial;
        this.letraConsumida = letraConsumida;
        this.estadoFinal = estadoFinal;
    }
}