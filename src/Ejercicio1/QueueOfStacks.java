package Ejercicio1;
import model.IStack;


/**
 * Precondicion: para usar cualquiera de estos metodos la estructura debe estar inicializada.
 */
public interface QueueOfStacks {

    /**
     * Postcondicion: Acola (coloca en el final de la cola una pila).
     *
     * @param stack pila a acolar
     *
     */
    void add(IStack stack);

    /**
     * Precondicion: la cola no esta vacia
     * Postcondicion: desacola (quita el primer elemento)
     */
    void remove();

    /**
     * @return true si la cola esta vacia, false si sucede lo contrario
     */
    boolean isEmpty();

    /**
     * Precondicion: la cola debe tener por lo menos una pila
     *
     * @return devuelve la primer pila
     */
    IStack getFirst();

    /**
     *
     * @return el NxN  de la matriz que se genera
     */
    int getLenght();
}
