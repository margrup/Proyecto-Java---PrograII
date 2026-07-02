package Ejercicio5;

/**
 * Precondicion: para usar cualquier de estos metodos la estructura debe estar inicializada.
 */
public interface IRegion {

    /**
     * Postcondicion: Agrega coordenada al array.
     *
     * @param s
     */
    void add(ICoordenada s);

    /**
     * Postcondicion: Elimina coordenada
     */
    void remove();

    /**
     *
     * @return <code>true</code> si es el conjunto vacio, <code>false</code> en otro caso.
     */
    boolean isEmpty();

    /**
     * Postcondicion: develve la primera coordenada, si está vacio tira error
     *
     * @return la primera coordenada
     */
    ICoordenada getFirst();

    /**
     * Postcondicion: develve la última coordenada, si está vacio tira error
     *
     * @return la última coordenada
     */
    ICoordenada getSecond();
}
