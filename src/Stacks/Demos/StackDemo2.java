package Stacks.Demos;

import java.util.Stack;

public class StackDemo2 {

    public void run(){
        System.out.println("\nDemo 2 -> Inversion de palabras");
        String frase = "hola mundo cruel";
        System.out.println(frase + " -> " + invertir(frase));
    }

    private String invertir(String frase){
        Stack<String> s = new Stack<>();
        for (String p : frase.split(" ")) {
            s.push(p);
        }
        String r = "";
        while (!s.isEmpty()) {
            r += s.pop() + " ";
        }
        return r.trim();
    }
}