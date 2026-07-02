package Ejercicio5;

import java.util.Random;

public class UtilsEjercicio5 {

    public static Coordenada[] generarCoordenadasAleatorias(int cantidad, double maximo) {
        Coordenada[] coordenadas = new Coordenada[cantidad];
        Random random = new Random();

        for (int i = 0; i < cantidad; i++) {
            double x = random.nextDouble() * maximo;
            double y = random.nextDouble() * maximo;
            Coordenada coordenada = new Coordenada(x, y);
            coordenadas[i] = coordenada;
        }

        return coordenadas;
    }

    public static double aproximarPi(Coordenada[] coordenadas) {
        int dentroCirculo = 0;
        int total = coordenadas.length;

        for (Coordenada coordenada : coordenadas) {
            if (dentroCirculo(coordenada)) {
                dentroCirculo++;
            }
        }

        // Área cuadrado = lado * lado = (2r) * (2r) = 4r^2
        // Área círculo = π * r^2
        // Aproximación de π = (puntos dentro del círculo / total de puntos) * 4
        return 4.0 * dentroCirculo / total;
    }

    private static boolean dentroCirculo(Coordenada coordenada) {
        double radio = coordenada.getX(); // o coordenada.getY(), ya que es un círculo inscrito
        return coordenada.getX() * coordenada.getX() + coordenada.getY() * coordenada.getY() <= radio * radio;
    }
}
