package arraylist;

import java.util.ArrayList;

public class PartidosFutbol {

    // Muestra los partidos donde ganó el visitante
    public void partidosVisitanteGanador(ArrayList<Partido> lista) {
        System.out.println("Partidos donde ganó el visitante:");
        for (Partido p : lista) {
            if (p.ganoVisitante()) {
                System.out.println(p);
            }
        }
    }
    
        // Cuenta cuántos partidos ganó el equipo local
    public int contarVictoriasLocal(ArrayList<Partido> lista) {
        int count = 0;
        for (Partido p : lista) {
            if (p.ganoLocal()) count++;
        }
        return count;
    }

    public int contarVictoriasBarcelona(ArrayList<Partido> lista) {
        int count = 0;
        for (Partido p : lista) {
            if ((p.getLocal().equalsIgnoreCase("Barcelona") && p.ganoLocal()) ||
                (p.getVisitante().equalsIgnoreCase("Barcelona") && p.ganoVisitante())) {
                count++;
            }
        }
        return count;
    }

    // Elimina los partidos cuyo resultado no sea empate
    public void eliminarNoEmpates(ArrayList<Partido> lista) {
        lista.removeIf(p -> !p.empate());
    }


    public void imprimirPartidos(ArrayList<Partido> lista, String titulo) {
        System.out.println(titulo);
        for (Partido p : lista) {
            System.out.println(p);
        }
    }
}