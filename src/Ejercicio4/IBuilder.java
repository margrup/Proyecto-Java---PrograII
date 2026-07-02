package Ejercicio4;

import model.ISet;

public interface IBuilder {

    /**
     * Agrega un valor
     *
     * @param a el número a agregar
     */
    IBuilder add(int a);

    /**
     * Agrega todos los valores de un set
     *
     * @param set
     */
    IBuilder addAll(ISet set);

    /**
     * Devuelve la instancia de la pila o set.
     *
     * @param set
     */
    <T> T build();
}
