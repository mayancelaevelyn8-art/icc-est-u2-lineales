package Stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {

    private String binario(int n){
        if (n == 0) return "0";
        Deque<Integer> pila = new ArrayDeque<>();
        while (n > 0) {
            pila.push(n % 2);
            n /= 2;
        }
        StringBuilder sb = new StringBuilder();
        while (!pila.isEmpty()) {
            sb.append(pila.pop());
        }
        return sb.toString();
    }

    public void run(){
        System.out.println("\nEjercicio 3.05 -> Decimal a binario");
        int[] casos = {13, 8, 0, 255};
        for (int c : casos) {
            System.out.println(c + " -> " + binario(c));
        }
    }
}