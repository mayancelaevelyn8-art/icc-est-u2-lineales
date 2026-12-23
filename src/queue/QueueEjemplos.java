package queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import Models.Person;

public class QueueEjemplos {

    
    public QueueEjemplos() {
    runEjemplo1();
    runEjemplo2();
    runEjemplo3();
    runEjemplo4();
    
    }
    


    private void runEjemplo4() {
        Queue<Person> colaFifo = new ArrayDeque<>();
        Queue<Person> colaPriority = new PriorityQueue<>(
            Comparator.comparingInt(Person::age)
                    .thenComparing(Person::name).reversed());

        Person[] personas = {
            new Person(1, "Carlos", 25),
            new Person(2, "Ana", 18),
            new Person(3, "david", 21),
            new Person(4, "Juan", 25),
        };
        for(Person person : personas) {
            colaFifo.offer(person);
            colaPriority.offer(person);
        }
        System.out.println("FIFO");
        while (!colaFifo.isEmpty()) {
            System.out.print(colaFifo.poll() + "-");
        }
        System.out.println("\nPriotiy");
        System.out.println(colaPriority.peek());
        while (!colaPriority.isEmpty()) {
            System.out.print(colaPriority.poll() + "-");
        }
    }



    private void runEjemplo3() {
        Queue<Integer> colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPriority = new PriorityQueue<>();

        for(int n : new int [] {8, 2, 5}) {
            colaFifo.offer(n);
            colaPriority.offer(n);
        }
        //sacar todos los items
        while (!colaFifo.isEmpty()) {
            System.out.print(colaFifo.poll() + "-");
        }
        System.out.println();
        while (!colaPriority.isEmpty()) {
            System.out.print(colaPriority.poll() + "-");
        }
        System.out.println();
    }



    private void runEjemplo2(){
        Queue<Integer> colaArrayQueue = new ArrayDeque<>();
        colaArrayQueue.offer(8);
        colaArrayQueue.poll();

    }



    private void runEjemplo1(){

        //cola tipo LinkedList -> FIFO
        Queue<Integer> colaLinkedList = new LinkedList<>();

        //cola tipo ArrayDeque -> FIFO
        Queue<Integer> colaArrayDeque = new ArrayDeque<>();
        
        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colaArrayDeque.offer(10);
        colaArrayDeque.offer(20);
        colaArrayDeque.offer(30);

        colaLinkedList.poll();
        colaArrayDeque.poll();

        colaLinkedList.peek();
        colaArrayDeque.peek();


    }
    
    
}