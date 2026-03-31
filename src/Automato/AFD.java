package Automato;

import java.util.ArrayList;
import java.util.Scanner;

public class AFD {

    Alfabeto alfabeto;
    Estados estados;
    Transicoes transicoes = new Transicoes();

    AFD(String estadosIn, String alfabetoIn, String estadoInicialIn, String estadosFinaisIn, Scanner teclado) {
        this.estados = new Estados(estadosIn, estadoInicialIn, estadosFinaisIn);
        this.alfabeto = new Alfabeto(alfabetoIn);
        this.setTransicoes(teclado);
    }

    String showGramar() {
        String estados       = String.join(", ", this.estados.estados);
        String alfabeto      = String.join(", ", this.alfabeto.alfabeto);
        String estadosFinais = String.join(", ", this.estados.estadosFinais);

        ArrayList<String> transicoesFormatadas = new ArrayList<>();
        for (Transicao t : this.transicoes.transicoes) {
            transicoesFormatadas.add(
                String.format("(%s, %s) -> %s", t.estadoInicial, t.letraConsumida, t.estadoFinal)
            );
        }
        String transicoes = String.join(", ", transicoesFormatadas);

        return String.format("{ {%s} , {%s} , {%s} , %s , {%s} }",
            estados,
            alfabeto,
            transicoes,
            this.estados.estadoInicial,
            estadosFinais
        );
    }

    void verificarAFD(String expressao) {
    	String estadoAtual = estados.getEstadoIncial();
    	String[] cadeia = expressao.split("");
    	boolean transitar = true;
    	
    	try {
	    	for(String letra : cadeia) {
	    		
	    		
	    		if (this.alfabeto.contem(letra)) {
	    			transitar = true;
	    		}
	    		
	    		if (letra.isBlank()) {
	    			transitar = false;
	    		}
	    		
	    		if (!this.alfabeto.contem(letra) && !letra.isBlank()) {
	    			System.out.println("A Cadeia não pode ser resolvida pois existe um erro léxico");
	    			throw new IllegalArgumentException(
	                        "Letra: '" + letra + "' não definida no alfabeto."
	    	                );
	    		}
	    		
	    		if (transitar) {
		    		estadoAtual = transicoes.consumir(estadoAtual, letra);

	    		}
	    			
	    	}
	    	
	    	boolean success = estados.isFinal(estadoAtual);
	    	
	    	if (success) {
	    		System.out.println("A cadeia desse autômato é válida");
	    	} else {
	    		System.out.println("A cadeia desse autômato não é válida");
	    	}
			
		} catch (Exception e) {
			// TODO: handle exception
		}   	
    	
    	
	 }
    
    private void setTransicoes(Scanner teclado) {

        for (String estado : this.estados.estados) {
            for (String letra : this.alfabeto.getAlfabeto()) {

                String nextEstado;
                do {
                    System.out.printf("No estado %s, ao consumir %s, irá para o estado: \n", estado, letra);
                    nextEstado = teclado.nextLine();

                    if (!this.estados.containsEstado(nextEstado)) {
                        System.out.println("Estado '" + nextEstado + "' não existe. Tente novamente.");
                    }

                } while (!this.estados.containsEstado(nextEstado));

                transicoes.addTransicao(estado, letra, nextEstado);
            }
        }
    }
    
}