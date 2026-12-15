package Stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio9 {

    private Deque<Integer> datos = new ArrayDeque<>();
    private Deque<Integer> minimos = new ArrayDeque<>();

    public void push(int v){
        datos.push(v);
        if (minimos.isEmpty() || v <= minimos.peek()) {
            minimos.push(v);
        }
    }

    public int pop(){
        if (datos.isEmpty()) throw new IllegalStateException("Pila vacia");
        int v = datos.pop();
        if (v == minimos.peek()) {
            minimos.pop();
        }
        return v;
    }

    public int min(){
        if (minimos.isEmpty()) throw new IllegalStateException("Pila vacia");
        return minimos.peek();
    }

    public void run(){
        System.out.println("\nEjercicio 3.09 -> Pila con minimo");

        StackEjercicio9 s = new StackEjercicio9();
        s.push(5); s.push(2); s.push(2);
        System.out.println("pop = " + s.pop() + "; min = " + s.min());

        s = new StackEjercicio9();
        s.push(4); s.push(1);
        System.out.println("pop = " + s.pop() + "; min = " + s.min());

        //Caso extra: pila vacia
        s = new StackEjercicio9();
        try {
            s.min();
        } catch (IllegalStateException e) {
            System.out.println("min en pila vacia -> " + e.getMessage());
        }
    }
}