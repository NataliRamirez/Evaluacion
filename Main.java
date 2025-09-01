package Evaluacion;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Personaje maguito = new Mago("Sabe programar controla el mundo discretamente", "Mike", 1, 100, 22, "Maguito", 100, "Programadorcita");
        Personaje elfito = new Elfo("Le roba hechizos al mago", "Laura", 3, 1, 17, "Elfito",  20, "Agua");
        Personaje dragoncito = new Dragon("Le gusta comer magos", "Mario Tadeo", 1, 300, 30, "Dragoncito", 3000000, "Rojo");

        ArrayList<Personaje> Personajes = new ArrayList<>();
        Personajes.add(maguito);
        Personajes.add(elfito);
        Personajes.add(dragoncito);

        for(Personaje x : Personajes) {
            x.InfoPersonaje();
            System.out.println();
        }
    }
}
