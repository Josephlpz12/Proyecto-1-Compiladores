/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto1;

import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author jose-lopez
 */
public class Proyecto1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la entrada: ");
        String cadena = scanner.nextLine();

        // crear lista de palabras que ingreso el user
        String[] palabrasCadena = cadena.split(" ");
        LinkedList<Simbolo> simbolos = new LinkedList<>();

        for (String palabra : palabrasCadena) {
            Simbolo sl = new Simbolo();
            sl.token = "";
            sl.lexema = "";
            simbolos.add(sl);
        }

        for (String palabra : palabrasCadena) {
            Simbolo s = new Simbolo();
            s.token = palabra;
            s.lexema = palabra;
            simbolos.add(s);
        }

        // pongo un $ en el final de la cadena
        Simbolo s = new Simbolo();
        s.token = "$";
        s.lexema = "$";
        simbolos.add(s);

        for (Simbolo x : simbolos) {
            System.out.print(x.token + "");
        }
        System.out.println("");

        Automata a = new Automata();
        System.out.println("La cadena es aceptada: " + a.parsear(simbolos));

        boolean resultado = evaluar(simbolos);
        // aca desplegare el resultado de la operacion
        System.out.println("Resultado operacion: " + resultado);
    }

    private static boolean evaluar(LinkedList<Simbolo> simbolos) {
        Stack<Boolean> valores = new Stack<>();
        Stack<String> operadores = new Stack<>();

        for (Simbolo s : simbolos) {
            String simbolo = s.lexema;

            if (simbolo.equals("true")) {
                valores.push(true);
            } else if (simbolo.equals("false")) {
                valores.push(false);
            } else if (simbolo.equals("!")) {
                operadores.push("!");
            } else if (simbolo.equals("&") || simbolo.equals("|") || simbolo.equals("X")) {
                while (!operadores.isEmpty() && precedencia(operadores.peek()) >= precedencia(simbolo)) {
                    procesarOperador(valores, operadores.pop());
                }
                operadores.push(simbolo);
            } else if (simbolo.equals("(")) {
                operadores.push("(");
            } else if (simbolo.equals(")")) {
                while (!operadores.isEmpty() && !operadores.peek().equals("(")) {
                    procesarOperador(valores, operadores.pop());
                }
                operadores.pop();
            }
        }

        while (!operadores.isEmpty()) {
            procesarOperador(valores, operadores.pop());
        }

        return valores.isEmpty() ? false : valores.pop();
    }

    private static void procesarOperador(Stack<Boolean> valores, String operador) {
        if (operador.equals("!")) {
            if (!valores.isEmpty()) {
                valores.push(!valores.pop());
            }
        } else {
            if (valores.size() < 2) {
                return;
            }
            boolean b = valores.pop();
            boolean a = valores.pop();
            // hare un switch para alternar si entro un OR o un AND y operar a b 
            switch (operador) {
                case "&" ->
                    valores.push(a && b);
                case "|" ->
                    valores.push(a || b);
                case "X" ->
                    valores.push(a ^ b);
            }
        }
    }

// Precendia o importancia de OP
    private static int precedencia(String operador) {
        return switch (operador) {
            case "!" ->
                3;
            case "&","X" ->
                2;
            case "|" ->
                1;
            default ->
                0;
        };
    }

}

