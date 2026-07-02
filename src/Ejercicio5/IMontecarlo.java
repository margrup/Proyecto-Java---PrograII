package Ejercicio5;

/**
 * Precondicion: para usar cualquier de estos metodos la estructura debe estar inicializada.
 */
public interface IMontecarlo {

    /**
     * Verifica si una coordenada está dentro de la región de interés.
     *
     * @param coordenada la coordenada a verificar.
     * @return true si la coordenada está dentro de la región de interés, false en caso contrario.
     */
    boolean isInside(IRegion r, ICoordenada coordenada);

    /**
     * Guarda coordenada si está dentro de la region
     *
     * @param coordenada conjunto de coordenadas, region.
     * @return true si se guardó, falso si no.
     */
    boolean save(IRegion r, ICoordenada coordenada);

    /**
     * Obtiene una aproximacion de PI.
     *
     * Si N es el número total de puntos lanzados y M es el número de puntos que cayeron dentro del círculo,
     * entonces PI se puede aproximar como 4 * M / N.
     *
     * @param setCoordenadas conjunto de coordenadas, region.
     * @return aproximacion de pi.
     */
    double getPI(ISetCoordenadas s, IRegion region);

    /**
     * Verifica si el array de coordenadas está lleno.
     *
     * @param coordenada la coordenada a verificar.
     * @return true si el array está lleno, false si no.
     */
    boolean isFull();

}
