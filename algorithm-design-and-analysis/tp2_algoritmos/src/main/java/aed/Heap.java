package aed;

import java.util.ArrayList;

public class Heap<T extends Comparable<T>> {

    private ArrayList<HandleHeap> _array; // O(1)
    private int _cardinal; // O(1)

    private class HandleHeap implements Handle<T> {
        private T valor; // O(1)
        private int index; // O(1)

        public HandleHeap(T v, int i) { // O(1)
            this.valor = v; // O(1)
            this.index = i; // O(1)
        }

        @Override
        public T valor() { // O(1)
            return this.valor; // O(1)
        }

        @Override
        public void eliminar() { // O(log N)
            int i = this.index; // O(1)

            swap(i, _cardinal - 1); // O(1)

            _array.remove(_cardinal - 1); // O(1)
            _cardinal--; // O(1)

            if (i < _cardinal) { // O(1)
                flotar(i); // O(log N)
                hundir(i); // O(log N)
            }
        }
    }

    public Heap() { // O(1)
        _array = new ArrayList<HandleHeap>(); // O(1)
        _cardinal = 0; // O(1)
    }

    public Heap(T[] elementos) { // Heapify a partir del array O(N)
        _array = new ArrayList<HandleHeap>(elementos.length); // O(1)
        _cardinal = 0; // O(1)
        for (int i = 0; i < elementos.length; i++) { // O(N)
            HandleHeap handleNuevo = new HandleHeap(elementos[i], i); // O(1)
            _array.add(handleNuevo); // O(1)
            _cardinal++; // O(1)
        }

        for (int i = _cardinal / 2 - 1; i >= 0; i--) { // O(N)
            hundir(i); // O(log N)
        }
    }

    public Handle<T> getHandle(int index) { // O(1)
        if (index >= 0 && index < _cardinal) { // O(1)
            return _array.get(index); // O(1)
        }
        return null; // O(1)
    }

    public int cardinal() { // O(1)
        return _cardinal; // O(1)
    }

    private int padre(int i) { // O(1)
        return (i - 1) / 2; // O(1)
    }

    private int hijoIzq(int i) { // O(1)
        return 2 * i + 1; // O(1)
    }

    private int hijoDer(int i) { // O(1)
        return 2 * i + 2; // O(1)
    }

    private void swap(int i, int j) { // O(1)
        HandleHeap h_i = _array.get(i); // O(1)
        HandleHeap h_j = _array.get(j); // O(1)

        _array.set(i, h_j); // O(1)
        _array.set(j, h_i); // O(1)

        h_i.index = j; // O(1)
        h_j.index = i; // O(1)
    }

    private void flotar(int i) { // O(log N)
        while (i > 0 && _array.get(i).valor.compareTo(_array.get(padre(i)).valor) < 0) { // O(1) por iteración
            swap(i, padre(i)); // O(1)
            i = padre(i); // O(1)
        }
    }

    private void hundir(int i) { // O(log N)
        while (hijoIzq(i) < _cardinal) { // O(1)
            int hijoMenor = hijoIzq(i); // O(1)
            int der = hijoDer(i); // O(1)

            if (der < _cardinal && _array.get(der).valor.compareTo(_array.get(hijoMenor).valor) < 0) { // O(1)
                hijoMenor = der; // O(1)
            }

            if (_array.get(i).valor.compareTo(_array.get(hijoMenor).valor) <= 0) { // O(1)
                break; // O(1)
            }

            swap(i, hijoMenor); // O(1)
            i = hijoMenor; // O(1)
        }
    }

    public void actualizarPrioridad(Handle<T> h) { // O(log N)
        HandleHeap hh = (HandleHeap) h; // O(1)
        int i = hh.index; // O(1)
        flotar(i); // O(log N)
        hundir(i); // O(log N)
    }

    public Handle<T> insertar(T elem) { // O(log N)
        HandleHeap handleNuevo = new HandleHeap(elem, _cardinal); // O(1)
        _array.add(handleNuevo); // O(1)
        _cardinal++; // O(1)

        flotar(_cardinal - 1); // O(log N)

        return handleNuevo; // O(1)
    }

    public T obtenerMinimo() { // O(1)
        if (_cardinal == 0) // O(1)
            return null; // O(1)
        return _array.get(0).valor; // O(1)
    }

    public T extraerMinimo() { // O(log N)
        if (_cardinal == 0) // O(1)
            return null; // O(1)

        HandleHeap minHandle = _array.get(0); // O(1)

        swap(0, _cardinal - 1); // O(1)

        _array.remove(_cardinal - 1); // O(1)
        _cardinal--; // O(1)

        if (_cardinal > 0) { // O(1)
            hundir(0); // O(log N)
        }

        return minHandle.valor; // O(1)
    }
}