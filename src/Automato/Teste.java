package Automato;

import java.util.Scanner;


public class Teste {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Defina os estados do autômato utilizando espaço para separar. EX: q1 q2 q3");
        String estadosEntrada = teclado.nextLine();

        System.out.println("Defina o estado inicial:");
        String estadoInicial = teclado.nextLine();

        System.out.println("Defina os estados finais:");
        String estadosFinais = teclado.nextLine();

        System.out.println("Defina o alfabeto do AFD:");
        String alfabeto = teclado.nextLine();
        

        try {
            AFD automato = new AFD(estadosEntrada, alfabeto, estadoInicial, estadosFinais, teclado);
            System.out.println("Autômato criado com sucesso!");
            System.out.println(automato.showGramar());
            
            for (int i = 0; i<10; i++) {
                System.out.println("--------------------------------------------------");

            	System.out.println("Digite a expressão a ser testada");
            	String expressao = teclado.nextLine();
            	
                automato.verificarAFD(expressao);
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        
        teclado.close();

    }
}