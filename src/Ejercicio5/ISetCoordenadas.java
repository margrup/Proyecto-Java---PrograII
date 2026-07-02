package Ejercicio5;

/**
 * Precondicion: para usar cualquier de estos metodos la estructura debe estar inicializada.
 */
public interface ISetCoordenadas {

    /**
     * Postcondicion: Agrega un valor al conjunto.
     *
     * @param coord valor a agregar.
     */
    void add(ICoordenada coord);

    /**
     * Postcondicion: Quita el elemento indicado si existe, de lo contrario no hace nada.
     *
     * @param coord valor a quitar.
     */
    void remove(ICoordenada coord);

    /**
     * @return <code>true</code> si es el conjunto vacio, <code>false</code> en otro caso.
     */
    boolean isEmpty();

    /**
     * @return <code>true</code> si es el conjunto lleno, <code>false</code> en otro caso.
     */
    boolean isFull();

    /**
     * @return Devuelve el un elemento del conjunto.
     */
    ICoordenada choose();
}
