package aed;

public class Estudiante implements Comparable<Estudiante> {
    int id; // O(1)
    int[] respuestas; // O(1)
    int puntaje; // O(1)
    boolean entregado; // O(1)
    int respuestasCorrectas; // O(1)
    boolean esCopion; // O(1)
    Handle<Estudiante> heap_handle; // O(1)

    public Estudiante(int id, int R) { // O(R)
        this.id = id; // O(1)
        this.respuestas = new int[R]; // O(R)
        for (int i = 0; i < R; i++) { // Bucle For O(R)
            this.respuestas[i] = -1; // O(1)
        }
        this.puntaje = 0; // O(1)
        this.entregado = false; // O(1)
        this.respuestasCorrectas = 0; // O(1)
        this.esCopion = false; // O(1)
        this.heap_handle = null; // O(1)
    }

    @Override
    public int compareTo(Estudiante otro) { // O(1)
        if (this.puntaje != otro.puntaje) { // O(1)
            return Integer.compare(this.puntaje, otro.puntaje); // O(1)
        }
        return Integer.compare(this.id, otro.id); // O(1)
    }
}
