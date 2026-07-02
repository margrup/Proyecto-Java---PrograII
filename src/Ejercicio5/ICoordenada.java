package Ejercicio5;

/**
 * Precondicion: para usar cualquier de estos metodos la estructura debe estar inicializada.
 */
public interface ICoordenada {

    /**
     * Postcondición: Obtener la coordenada x.
     *
     * @return la coordenada x.
     */
    double getX();

    /**
     * Postcondición: Establecer la coordenada x.
     *
     * @param x el valor de la coordenada x.
     */
    void setX(double x);

    /**
     * Postcondición: Obtener la coordenada y.
     *
     * @return la coordenada y.
     */
    double getY();

    /**
     * Postcondición: Establecer la coordenada y.
     *
     * @param y el valor de la coordenada y.
     */
    void setY(double y);

    /**
     * Postcondición: Devuelve una representación en formato de cadena de la coordenada.
     *
     * @return una cadena que representa la coordenada en formato (x, y).
     */
    @Override
    String toString();
}
