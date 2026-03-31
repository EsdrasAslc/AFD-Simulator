package Automato;

import java.util.HashSet;
import java.util.Set;

public class Alfabeto {
    String[] alfabeto;

    Alfabeto(String letras) {
        this.alfabeto = letras.split(" "); 
        
        Set<String> alfabetoSet = new HashSet<>();
        for (String letra : this.alfabeto) {
            if (!alfabetoSet.add(letra)) {
                throw new IllegalArgumentException(
                    "Letra duplicada: '" + letra + "' foi definida mais de uma vez."
                );
            }
        }
    }

    boolean contem (String letra) {
    	for (String l : this.alfabeto) {
    		if (l.equals(letra)) {
    			return true;
    		}
    	}
    	
    	return false;
    }
    
    String[] getAlfabeto() { 
        return alfabeto;
    }
    
}