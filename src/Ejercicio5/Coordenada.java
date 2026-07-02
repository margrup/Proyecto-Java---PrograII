package Ejercicio5;

public class Coordenada implements ICoordenada {

    private double x;
    private double y;

    public Coordenada(double lado) {
        this.x = lado;
        this.y = lado;
    }

    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Coordenada) {
            Coordenada otra = (Coordenada) obj;
            return this.x == otra.x && this.y == otra.y;
        }
        return false;
    }
}
