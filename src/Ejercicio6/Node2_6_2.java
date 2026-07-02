package Ejercicio6;

//Clase Node
public class Node2_6_2 {
    private int value;
    private Node2_6_2 next;

    public Node2_6_2(int value, Node2_6_2 next) {
        this.value = value;
        this.next = next;
    }

    public int getValue() {
        return value;
    }

    public Node2_6_2 getNext() {
        return next;
    }

    public void setNext(Node2_6_2 next) {
        this.next = next;
    }
}
