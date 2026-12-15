package Stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    private String reverse(String text){
        Deque<Character> pila = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            pila.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while (!pila.isEmpty()) {
            sb.append(pila.pop());
        }
        return sb.toString();
    }

    public void run(){
        System.out.println("\nEjercicio 3.02 -> Inversion de caracteres");
        String[] casos = {"Java", "a b", "", "Stack"};
        for (String c : casos) {
            System.out.println("\"" + c + "\" -> \"" + reverse(c) + "\"");
        }
    }
}