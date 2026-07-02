package Ejercicio6;

//Codigo de la clase LimitedStack
public class LimitedStack implements IStack2_6_1 {
    private Node2_6_1 first;
    private int capacity;
    private int size;

    public LimitedStack(int capacity) {
        this.capacity = capacity;
        this.size = 0;
    }

    @Override
    public void add(int a) {
        if (this.size == this.capacity) {
            System.out.println("No se puede apilar más elementos, la pila está llena");
            return;
        }
        this.first = new Node2_6_1(a, this.first);
        this.size++;
    }

    @Override
    public void remove() {
        if(this.first == null) {
            System.out.println("No se puede desapilar una pila vacia");
            return;
        }
        this.first = this.first.getNext();
        this.size--;
    }

    @Override
    public boolean isEmpty() {
        return this.first == null;
    }

    @Override
    public int getTop() {
        if(this.first == null) {
            System.out.println("No se puede obtener el tope una pila vacia");
            return -1;
        }
        return this.first.getValue();
    }

    @Override
    public void printStack() {
        if (this.first == null) {
            System.out.println("La pila está vacía");
            return;
        }
        Node2_6_1 current = this.first;
        while (current != null) {
            System.out.print(current.getValue() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
}
