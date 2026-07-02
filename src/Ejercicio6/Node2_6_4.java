package Ejercicio6;

//Clase Node
class Node2_6_4 {
    private int value;
    public int count;
    private Node2_6_4 next;

    public Node2_6_4(int value, int count, Node2_6_4 next) {
        this.value = value;
        this.count = count;
        this.next = next;
    }

    public int getValue() {
        return value;
    }

    public int getCount() {
        return count;
    }

    public Node2_6_4 getNext() {
        return next;
    }

    public void setNext(Node2_6_4 next) {
        this.next = next;
    }
}
