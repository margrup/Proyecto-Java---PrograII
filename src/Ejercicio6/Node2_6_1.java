package Ejercicio6;

//Codigo de la clase Node
public class Node2_6_1 {
    private int value;
    private Node2_6_1 next;

    public Node2_6_1(int value, Node2_6_1 next) {
        this.value = value;
        this.next = next;
    }

    public int getValue() {
        return value;
    }

    public Node2_6_1 getNext() {
        return next;
    }

    public void setNext(Node2_6_1 next) {
        this.next = next;
    }
}
