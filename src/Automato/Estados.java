package Automato;

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;


public class Estados {

    String[] estados;
    String estadoInicial;
    String[] estadosFinais;

    Estados(String estados, String estadoInicial, String estadosFinais) {
        this.estados = estados.split(" ");
        this.estadoInicial = estadoInicial;
        this.estadosFinais = estadosFinais.split(" ");

        Set<String> estadosSet = new HashSet<>();
        for (String estado : this.estados) {
            if (!estadosSet.add(estado)) {
                throw new IllegalArgumentException(
                    "Estado duplicado: '" + estado + "' foi definido mais de uma vez."
                );
            }
        }

        if (!Arrays.asList(this.estados).contains(estadoInicial)) {
            throw new IllegalArgumentException(
                "Estado inicial '" + estadoInicial + "' não existe nos estados."
            );
        }

        for (String ef : this.estadosFinais) {
            if (!Arrays.asList(this.estados).contains(ef)) {
                throw new IllegalArgumentException(
                    "Estado final '" + ef + "' não existe nos estados."
                );
            }
        }
    }
    
    boolean containsEstado(String estado) {
        return Arrays.asList(this.estados).contains(estado);
    }
    
    boolean isFinal(String estado) {
    	return Arrays.asList(this.estadosFinais).contains(estado);
    }
    
    String getEstadoIncial() {
    	return this.estadoInicial;
    }
}