package Stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class StackEjercicio7 {

    private int eliminar(Deque<Integer> pila, int objetivo){
        Deque<Integer> aux = new ArrayDeque<>();
        int cantidad = 0;
        while (!pila.isEmpty()) {
            int v = pila.pop();
            if (v == objetivo) cantidad++;
            else aux.push(v);
        }
        while (!aux.isEmpty()) {
            pila.push(aux.pop());
        }
        return cantidad;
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

    private void probar(Deque<Integer> pila, int objetivo){
        String inicial = estado(pila);
        int c = eliminar(pila, objetivo);
        System.out.println(inicial + "; " + objetivo + " -> " + estado(pila) + "; eliminados: " + c);
    }

    public void run(){
        System.out.println("\nEjercicio 3.07 -> Eliminacion de un valor");
        probar(crear(2, 4, 2, 7), 2);
        probar(crear(1, 3), 8);
        probar(crear(5, 5), 5);
        probar(crear(), 1); // extra
    }
}