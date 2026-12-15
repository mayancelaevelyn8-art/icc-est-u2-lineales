package Stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {

    private Deque<Integer> pila = new ArrayDeque<>();

    private void insertar(int v){ pila.push(v); }
    private Integer retirar(){ return pila.isEmpty() ? null : pila.pop(); }
    private Integer consultar(){ return pila.peek(); }
    private String texto(Integer v){ return v == null ? "Pila vacia" : "" + v; }

    public void run(){
        System.out.println("\nEjercicio 3.01 -> Registro de numeros");
        insertar(4);
        insertar(7);
        System.out.println(texto(consultar()) + ", " + texto(retirar()) + ", " + pila.size());

        pila.clear();
        System.out.println(texto(retirar()) + ", " + texto(consultar()));

        //Caso extra
        pila.clear();
        insertar(1);
        retirar();
        System.out.println(texto(retirar()) + ", " + pila.size());
    }
}