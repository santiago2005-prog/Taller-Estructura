package arraylist;

public class Partido {
    private String local;
    private String visitante;
    private int golesLocal;
    private int golesVisitante;

    public Partido(String local, String visitante, int golesLocal, int golesVisitante) {
        this.local = local;
        this.visitante = visitante;
        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
    }

    public String getLocal() {
        return local;
    }

    public String getVisitante() {
        return visitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public boolean ganoLocal() {
        return golesLocal > golesVisitante;
    }

    public boolean ganoVisitante() {
        return golesVisitante > golesLocal;
    }

    public boolean empate() {
        return golesLocal == golesVisitante;
    }

    @Override
    public String toString() {
        return local + " " + golesLocal + " - " + golesVisitante + " " + visitante;
    }
}