package Ejercicio5;

public class Montecarlo implements IMontecarlo {

    private ICoordenada[] coordenadas;
    private int count;
    private static final int LENGTH = 1000;

    public Montecarlo() {
        this.coordenadas = new Coordenada[LENGTH];
        this.count = 0;
    }

    private void add(ICoordenada c) {
        if(this.count == LENGTH) throw new RuntimeException("Is full");
        this.coordenadas[this.count] = c;
        this.count++;
    }

    @Override
    public boolean isInside(IRegion r, ICoordenada c) {
        ICoordenada c1 = r.getFirst();
        ICoordenada c2 = r.getSecond();

        double x1 = c1.getX();
        double y1 = c1.getY();

        double x2 = c2.getX();
        double y2 = c2.getY();

        double x = c.getX();
        double y = c.getY();

        if(x1 == 0 && y1 == 0) {
            return x2 > x && y2 > y;
        }

        return x1 > x && x2 > x && y1 > y && y2 > y;
    }

    @Override
    public boolean save(IRegion r, ICoordenada coordenada) {
        if(isInside(r, coordenada)) {
            this.add(coordenada);
            return true;
        }
        return false;
    }

    @Override
    public double getPI(ISetCoordenadas s, IRegion region) {
        int totalCoords = 0;

        while(!s.isEmpty()) {
            ICoordenada c = s.choose();
            s.remove(c);
            totalCoords++;

            if(!this.isFull()) this.save(region, c);
            else break;
        }

        return (double) totalCoords / (this.count * 4);
    }

    @Override
    public boolean isFull() {
        return this.count == LENGTH;
    }


}