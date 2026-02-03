package aed;

public class NotaFinal implements Comparable<NotaFinal> {
    public double _nota; // O(1)
    public int _id; // O(1)

    public NotaFinal(double nota, int id) { // O(1)
        _nota = nota; // O(1)
        _id = id; // O(1)
    }

    public int compareTo(NotaFinal otra) { // O(1)
        if (otra._id != this._id) { // O(1)
            return this._id - otra._id; // O(1)
        } else if (this._nota < otra._nota) { // O(1)
            return -1; // O(1)
        } else if (this._nota > otra._nota) { // O(1)
            return 1; // O(1)
        }
        return 0; // O(1)
    }

    @Override
    public boolean equals(Object obj) { // O(1)
        if (this == obj) { // O(1)
            return true; // O(1)
        }
        if (obj == null || this.getClass() != obj.getClass()) { // O(1)
            return false; // O(1)
        }
        NotaFinal otra = (NotaFinal) obj; // O(1)
        return this._id == otra._id && this._nota == otra._nota; // O(1)
    }
}
