package main;

import arraylist.Partido;
import arraylist.PartidosFutbol;
import java.util.ArrayList;

public class MainPunto10 {
    public static void main(String[] args) {

        ArrayList<Partido> partidos = new ArrayList<>();

        partidos.add(new Partido("Barcelona", "Real Madrid", 2, 1));
        partidos.add(new Partido("Atletico", "Barcelona", 1, 3));
        partidos.add(new Partido("Valencia", "Sevilla", 0, 2));
        partidos.add(new Partido("Barcelona", "Athletic", 1, 1));
        partidos.add(new Partido("Real Madrid", "Atletico", 2, 2));

        PartidosFutbol service = new PartidosFutbol();

        // Mostrar partidos donde ganó el visitante
        service.partidosVisitanteGanador(partidos);

        // Contar cuántas veces ganó el Barcelona
        int victoriasBarcelona = service.contarVictoriasBarcelona(partidos);
        System.out.println("Victorias del Barcelona: " + victoriasBarcelona);

        // Eliminar partidos que no sean empate e imprimir
        service.eliminarNoEmpates(partidos);
        service.imprimirPartidos(partidos, "Partidos restantes (solo empates):");

        // Contar cuántos partidos ganó el local
        int victoriasLocal = service.contarVictoriasLocal(partidos);
        System.out.println("Partidos ganados por el equipo local: " + victoriasLocal);
    }
}