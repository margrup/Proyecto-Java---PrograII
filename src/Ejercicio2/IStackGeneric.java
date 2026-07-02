package Ejercicio2;

/**
 * Precondicion: para usar cualquier de estos metodos la estructura debe estar inicializada.
 */
public interface IStackGeneric<T> {

    /**
     *
     * @param a el número que quiero apilar
     */
    void add(T a);

    /**
     * Precondición: la pila no está vacia
     * Remueve el último número
     */
    void remove();

    /**
     *
     * @return si la pila está vacia
     */
    boolean isEmpty();

    /**
     *
     * @return el úlitmo número agregado
     */
    T getTop();
}
