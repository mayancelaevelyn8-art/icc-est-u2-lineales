package Stacks.Demos;

import java.util.Stack;

public class StackDemo1 {

    public void run(){
        System.out.println("\nDemo 1 -> Validacion de delimitadores");
        String c = "{(a)+(a+b)}";
        System.out.println(c + " -> " + validar(c));
    }

    private boolean validar(String c){
        Stack<Character> s = new Stack<>();
        for (char ch : c.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                s.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (s.isEmpty()) return false;
                char u = s.pop();
                if ((ch == ')' && u != '(') ||
                    (ch == ']' && u != '[') ||
                    (ch == '}' && u != '{')) return false;
            }
        }
        return s.isEmpty();
    }
}