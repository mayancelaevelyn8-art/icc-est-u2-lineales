package Stacks.Demos;

import java.util.Stack;

public class StackDemo3 {

    public void run(){
        System.out.println("\nDemo 3 -> Expresiones posfijas");
        String expr = "5 1 2 + 4 * + 3 -";
        System.out.println(expr + " = " + evaluar(expr));
    }

    private int evaluar(String expr){
        Stack<Integer> s = new Stack<>();
        for (String t : expr.split(" ")) {
            if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/")) {
                int b = s.pop();
                int a = s.pop();
                if (t.equals("+")) s.push(a + b);
                if (t.equals("-")) s.push(a - b);
                if (t.equals("*")) s.push(a * b);
                if (t.equals("/")) s.push(a / b);
            } else {
                s.push(Integer.parseInt(t));
            }
        }
        return s.pop();
    }
}