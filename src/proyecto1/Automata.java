/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto1;

import java.util.LinkedList;
import java.util.Stack;

/**
 *
 * @author jose-lopez
 */
public class Automata {
 
    Stack<String> pila = new Stack<>();
    
    String[] palabras = {"true","false","|","!","&","(",")","$","","","X"};

    public boolean parsear(LinkedList<Simbolo> entrada) {

        pila.push("$");
        pila.push("E");
        return reconocer(entrada);

    }

    private boolean reconocer(LinkedList<Simbolo> entrada) {
        boolean aceptar = true;
        
        for (Simbolo s : entrada) {
            boolean encontrado = false;

            for (String p : palabras) {
                if (s.lexema.equals(p)) {
                    encontrado = true;
                    break; 
                }
            }

            if (!encontrado) {
                aceptar = false;
                System.out.println("Caracter no reconocido: " + s.lexema);
                break; 
            }
        }
        
        
        
        
        switch (entrada.getFirst().token) {
            case "!" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        pila.pop();
                        pila.push("E'");
                        pila.push("T");
                        aceptar = reconocer(entrada);
                    }
                    case "E'" -> {
                        aceptar = false;
                    }
                    case "T" -> {
                        pila.pop();
                        pila.push("T'");
                        pila.push("F");
                        aceptar = reconocer(entrada);
                    }
                    case "T'" -> {
                        aceptar = false;
                    }
                    case "F" -> {
                        pila.pop();
                        pila.push("F");
                        pila.push("!");
                        aceptar = reconocer(entrada);
                    }
                    case "!"->{
                        pila.pop();
                        entrada.removeFirst();
                        aceptar = reconocer(entrada);
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
            case "|" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        aceptar = false;
                    }
                    case "E'" -> {
                        pila.pop();
                        pila.push("E'");
                        pila.push("T");
                        pila.push("|");
                        aceptar = reconocer(entrada);
                    }
                    case "T" -> {
                        aceptar = false;
                    }
                    case "T'" -> {
                        pila.pop();
                        aceptar = reconocer(entrada);
                    }
                    case "F" -> {
                        aceptar = false;
                    }
                    case "|"->{
                        pila.pop();
                        entrada.removeFirst();
                        aceptar = reconocer(entrada);
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
            case "&" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        aceptar = false;
                    }
                    case "E'" -> {
                       aceptar = false;
                    }
                    case "T" -> {
                        aceptar = false;
                    }
                    case "T'" -> {
                        pila.pop();
                        pila.push("F");
                        pila.push("&");
                        aceptar = reconocer(entrada);
                    }
                    case "F" -> {
                        aceptar = false;
                    }
                    case "&"->{
                        pila.pop();
                        entrada.removeFirst();
                        aceptar = reconocer(entrada);
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
            
            case "X" -> {
    switch (pila.peek()) {
        case "E" -> {
            pila.pop();
            pila.push("E'");
            pila.push("T");
            pila.push("X");
            aceptar = reconocer(entrada);
        }
        case "E'" -> {
            pila.pop();
            aceptar = reconocer(entrada);
        }
        case "T" -> {
            pila.pop();
            pila.push("T'");
            pila.push("F");
            pila.push("X");
            aceptar = reconocer(entrada);
        }
        case "T'" -> {
            pila.pop();
            aceptar = reconocer(entrada);
        }
        case "F" -> {
            pila.pop();
            pila.push("F");
            pila.push("X");
            aceptar = reconocer(entrada);
        }
        case "X" -> {
            pila.pop();
            entrada.removeFirst();
            aceptar = reconocer(entrada);
        }
        default -> {
            aceptar = false;
        }
    }
}
            
            case "(" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        pila.pop();
                        pila.push("E'");
                        pila.push("T");
                        aceptar = reconocer(entrada);
                    }
                    case "E'" -> {
                       aceptar = false;
                    }
                    case "T" -> {
                        pila.pop();
                        pila.push("T'");
                        pila.push("F");
                        aceptar = reconocer(entrada);
                    }
                    case "T'" -> {
                         aceptar = false;
                    }
                    case "F" -> {
                        pila.pop();
                        pila.push(")");
                        pila.push("E");
                        pila.push("(");
                        aceptar = reconocer(entrada);
                    }
                    case "("->{
                        pila.pop();
                        entrada.removeFirst();
                        aceptar = reconocer(entrada);
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
            case ")" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        aceptar = false;
                    }
                    case "E'" -> {
                       pila.pop();
                       aceptar = reconocer(entrada);
                    }
                    case "T" -> {
                        aceptar = false;
                    }
                    case "T'" -> {
                        pila.pop();
                        aceptar = reconocer(entrada);
                    }
                    case "F" -> {
                        aceptar = false;
                    }
                    case ")"->{
                        pila.pop();
                        entrada.removeFirst();
                        aceptar = reconocer(entrada);
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
            case "true" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        pila.pop();
                        pila.push("E'");
                        pila.push("T");
                        aceptar = reconocer(entrada);
                    }
                    case "E'" -> {
                       aceptar = false;
                    }
                    case "T" -> {
                        pila.pop();
                        pila.push("T'");
                        pila.push("F");
                        aceptar = reconocer(entrada);
                    }
                    case "T'" -> {
                         aceptar = false;
                    }
                    case "F" -> {
                        pila.pop();
                        pila.push("true");                   
                        aceptar = reconocer(entrada);
                    }
                    case "true"->{
                        pila.pop();
                        entrada.removeFirst();
                        aceptar = reconocer(entrada);
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
            case "false" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        pila.pop();
                        pila.push("E'");
                        pila.push("T");
                        aceptar = reconocer(entrada);
                    }
                    case "E'" -> {
                       aceptar = false;
                    }
                    case "T" -> {
                        pila.pop();
                        pila.push("T'");
                        pila.push("F");
                        aceptar = reconocer(entrada);
                    }
                    case "T'" -> {
                         aceptar = false;
                    }
                    case "F" -> {
                        pila.pop();
                        pila.push("false");                   
                        aceptar = reconocer(entrada);
                    }
                    case "false"->{
                        pila.pop();
                        entrada.removeFirst();
                        aceptar = reconocer(entrada);
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
            case "$" -> {
                switch (pila.peek()) {
                    case "E" -> {
                        aceptar = false;
                    }
                    case "E'" -> {
                       pila.pop();
                       aceptar = reconocer(entrada);
                    }
                    case "T" -> {
                        aceptar = false;
                    }
                    case "T'" -> {
                        pila.pop();
                        aceptar = reconocer(entrada);
                    }
                    case "F" -> {
                        aceptar = false;
                    }
                    case "$"->{
                        return true;
                    }
                    default ->{
                        aceptar = false;
                    }                    
                }
            }
        }

        return aceptar;
    }
}
