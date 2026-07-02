package Ejercicio5;

public class Region implements  IRegion{

    private ICoordenada[] coordenadas;
    private int count;
    private static final int LENGTH = 2;

    public Region() {
        this.coordenadas = new Coordenada[LENGTH];
        this.count = 0;
        this.addOrigin();
    }

    private void addOrigin() {
        ICoordenada c = new Coordenada(0, 0);
        this.coordenadas[this.count] = c;
        this.count++;
    }

    @Override
    public void add(ICoordenada c) {
        if(this.count == LENGTH) throw new RuntimeException("Is full");
        this.coordenadas[this.count] = c;
        this.count++;
    }

    @Override
    public void remove() {
        if(this.isEmpty()) throw new RuntimeException("There was an error");

        for (int i = 0; i < this.coordenadas.length - 1; i++) {
            this.coordenadas[i] = this.coordenadas[i + 1];
        }
        this.count--;
    }

    @Override
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override
    public ICoordenada getFirst() {
        if(this.isEmpty()) throw new RuntimeException("There was an error");
        return this.coordenadas[0];
    }

    @Override
    public ICoordenada getSecond() {
        if(this.isEmpty()) throw new RuntimeException("There was an error");
        return this.coordenadas[1];
    }

}
