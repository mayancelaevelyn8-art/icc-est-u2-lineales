package Stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio12 {

    private int[] temperaturas(int[] t){
        int[] r = new int[t.length];
        Deque<Integer> pila = new ArrayDeque<>();
        for (int i = 0; i < t.length; i++) {
            while (!pila.isEmpty() && t[pila.peek()] < t[i]) {
                int j = pila.pop();
                r[j] = i - j;
            }
            pila.push(i);
        }
        return r;
    }

    public void run(){
        System.out.println("\nEjercicio 3.12 -> Temperaturas futuras");
        int[][] casos = {{30, 25, 28, 35}, {20, 20, 21}, {30, 20, 10}, {}, {10, 20, 30, 40}};
        for (int[] c : casos) {
            System.out.println(Arrays.toString(c) + " -> " + Arrays.toString(temperaturas(c)));
        }
    }
}