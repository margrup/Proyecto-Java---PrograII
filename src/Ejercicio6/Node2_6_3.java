package Ejercicio6;

// interfaz Node
public class Node2_6_3 {
    private int value;
    private Node2_6_3 next;
    private Node2_6_3 previous;

    public Node2_6_3(int value, Node2_6_3 next, Node2_6_3 previous) {
        this.value = value;
        this.next = next;
        this.previous = previous;
    }

    public int getValue() {
        return value;
    }

    public Node2_6_3 getNext() {
        return next;
    }

    public Node2_6_3 getPrevious() {
        return previous;
    }

    public void setNext(Node2_6_3 next) {
        this.next = next;
    }

    public void setPrevious(Node2_6_3 previous) {
        this.previous = previous;
    }
}
