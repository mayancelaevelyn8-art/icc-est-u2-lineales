package Stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class StackEjercicio3 {

    private int[] extraer(Deque<Integer> pila, int k){
        int n = Math.min(k, pila.size());
        int[] r = new int[n];
        for (int i = 0; i < n; i++) {
            r[i] = pila.pop();
        }
        return r;
    }

    private Deque<Integer> crear(int... valores){
        Deque<Integer> pila = new ArrayDeque<>();
        for (int v : valores) {
            pila.push(v);
        }
        return pila;
    }

    private String estado(Deque<Integer> pila){
        List<Integer> l = new ArrayList<>(pila);
        Collections.reverse(l);
        return l.toString();
    }

    private void probar(Deque<Integer> pila, int k){
        String inicial = estado(pila);
        int[] r = extraer(pila, k);
        System.out.println(inicial + "; k=" + k + " -> " + Arrays.toString(r) + "; " + estado(pila));
    }

    public void run(){
        System.out.println("\nEjercicio 3.03 -> Ultimos k elementos");
        probar(crear(1, 2, 3), 2);
        probar(crear(1), 5);
        probar(crear(1), 0);
        //extra
        probar(crear(), 2); 
    }
}