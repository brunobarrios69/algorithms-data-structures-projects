package aed;

// E: cantidad total de estudiantes
// R: cantidad total de respuestas del examen
// k: parámetro para consultarDarkWeb
public class Edr {
    private Estudiante[] estudiantes; // O(1)
    private Heap<Estudiante> puntajesDeEstudiantes; // O(1)
    private int[] ExamenCanonico; // O(1)
    private int LadoAula; // O(1)
    private boolean[] _esCopion = null; // O(1)

    // Complejidad: O(E*R)
    public Edr(int LadoAula, int Cant_estudiantes, int[] ExamenCanonico) {
        this.LadoAula = LadoAula; // O(1)
        this.ExamenCanonico = new int[ExamenCanonico.length]; // O(R)

        for (int i = 0; i < ExamenCanonico.length; i++) { // Bucle O(R)
            this.ExamenCanonico[i] = ExamenCanonico[i]; // O(1)
        }
        this.estudiantes = new Estudiante[Cant_estudiantes]; // O(E)
        int R = this.ExamenCanonico.length; // O(1)
        for (int i = 0; i < Cant_estudiantes; i++) { // Bucle O(E)
            Estudiante est = new Estudiante(i, R); // O(R)
            estudiantes[i] = est; // O(1)
        }

        this.puntajesDeEstudiantes = new Heap<>(estudiantes); // Con Heapify O(E)
        for (int i = 0; i < Cant_estudiantes; i++) { // Bucle O(E)
            estudiantes[i].heap_handle = puntajesDeEstudiantes.getHandle(i); // O(1)
        }

    }

    // Complejidad: O(E)
    public double[] notas() {
        double[] res = new double[estudiantes.length]; // O(E)
        for (int i = 0; i < estudiantes.length; i++) { // Bucle O(E)
            res[i] = estudiantes[i].puntaje; // O(1)
        }

        return res; // O(1)
    }

    // Complejidad: O(log E)
    public void resolver(int estudiante, int NroEjercicio, int res) {
        Estudiante est = estudiantes[estudiante]; // O(1)
        int respuesta_previa = est.respuestas[NroEjercicio]; // O(1)
        est.respuestas[NroEjercicio] = res;

        boolean eraCorrecta = (respuesta_previa != -1 && respuesta_previa == ExamenCanonico[NroEjercicio]); // O(1)
        boolean esCorrecta = (res != -1 && res == ExamenCanonico[NroEjercicio]); // O(1)

        if (eraCorrecta && !esCorrecta) // O(1)
        {
            est.respuestasCorrectas--; // O(1)
        } else if (!eraCorrecta && esCorrecta) { // O(1)
            est.respuestasCorrectas++; // O(1)
        }

        int nuevo_puntaje = (est.respuestasCorrectas * 100) / ExamenCanonico.length; // O(1)

        if (nuevo_puntaje != est.puntaje) { // O(1)
            est.puntaje = nuevo_puntaje; // O(1)
            if (est.heap_handle != null) { // O(1)
                puntajesDeEstudiantes.actualizarPrioridad(est.heap_handle); // O(log E)
            }
        }
    }

    // Complejidad: O(R + log E)
    public void copiarse(int estudiante_id) {
        Estudiante est = estudiantes[estudiante_id]; // O(1)
        int[] vecinos_ids = new int[3]; // O(1)
        int num_vecinos = 0; // O(1)

        // calcular C = estudiantes por fila (si LadoAula par -> LadoAula/2, si impar ->
        // (LadoAula+1)/2)
        int C; // O(1)
        if (LadoAula % 2 == 0) {
            C = LadoAula / 2; // O(1)
        } else {
            C = (LadoAula + 1) / 2; // O(1)
        }

        // izquierda: id-1 (existe si posición en fila > 0)
        if (estudiante_id > 0 && (estudiante_id / C) == ((estudiante_id - 1) / C)) {
            vecinos_ids[num_vecinos++] = estudiante_id - 1; // O(1)
        }
        // derecha id+1 (existe si posición en fila < C-1 y dentro de total estudiantes)
        if ((estudiante_id + 1) < estudiantes.length && (estudiante_id / C) == ((estudiante_id + 1) / C)) {
            vecinos_ids[num_vecinos++] = estudiante_id + 1; // O(1)
        }
        // adelante id - C (existe si estamos en fila > 0, es decir id >= C)
        if (estudiante_id >= C) {
            int adelante = estudiante_id - C; // O(1)
            if (adelante >= 0 && adelante < estudiantes.length) { // O(1)
                vecinos_ids[num_vecinos++] = adelante; // O(1)
            }
        }

        int mejor_vecino_id = -1; // O(1)
        int max_respuestas_nuevas = -1; // O(1)

        // Encontrar el mejor vecino
        for (int i = 0; i < num_vecinos; i++) {
            int vecino_id = vecinos_ids[i]; // O(1)
            Estudiante potencial_vecino = estudiantes[vecino_id]; // O(1)

            int respuestas_nuevas = 0; // O(1)
            for (int j = 0; j < ExamenCanonico.length; j++) { // Bucle O(R)
                if (potencial_vecino.respuestas[j] != -1 && est.respuestas[j] == -1) { // O(1)
                    respuestas_nuevas++; // O(1)
                }
            }
            if (respuestas_nuevas > max_respuestas_nuevas) { // O(1)
                max_respuestas_nuevas = respuestas_nuevas; // O(1)
                mejor_vecino_id = vecino_id; // O(1)
            } else if (respuestas_nuevas == max_respuestas_nuevas) { // O(1)
                if (vecino_id > mejor_vecino_id) { // O(1)
                    mejor_vecino_id = vecino_id; // O(1)
                }
            }
        }
        if (mejor_vecino_id == -1 || max_respuestas_nuevas == 0) { // O(1)
            return;
        }

        // Copiar la primera respuesta y recalcular puntaje
        Estudiante vecino = estudiantes[mejor_vecino_id]; // O(1)
        for (int j = 0; j < ExamenCanonico.length; j++) { // Bucle O(R)
            if (vecino.respuestas[j] != -1 && est.respuestas[j] == -1) { // O(1)
                int respuesta_a_copiar = vecino.respuestas[j]; // O(1)
                boolean esCorrecta = (respuesta_a_copiar == ExamenCanonico[j]); // O(1)

                if (esCorrecta) { // O(1)
                    est.respuestasCorrectas++; // O(1)
                }

                est.respuestas[j] = respuesta_a_copiar; // O(1)
                int nuevo_puntaje = (est.respuestasCorrectas * 100) / ExamenCanonico.length; // O(1)

                if (nuevo_puntaje != est.puntaje) { // O(1)
                    est.puntaje = nuevo_puntaje; // O(1)
                    if (est.heap_handle != null) { // O(1)
                        puntajesDeEstudiantes.actualizarPrioridad(est.heap_handle); // O(log E)
                    }
                }
                // El bucle se corta con return al encontrar una respuesta a copiar, por eso el
                // heap se actualiza una sola vez. Por eso la complejidad final es O(R + log E)
                // y no O(R * log E)
                return; // O(1)
            }
        }
    }

    // Complejidad: O(log E)
    public void entregar(int estudiante) { // O(log E)
        Estudiante est = estudiantes[estudiante]; // O(1)
        if (!est.entregado) { // O(1)
            est.entregado = true; // O(1)
            if (est.heap_handle != null) { // O(1)
                est.heap_handle.eliminar(); // O(log E)
                est.heap_handle = null; // O(1)
            }
        }
    }

    // Complejidad: O(k * (R + log E))
    public void consultarDarkWeb(int k, int[] examenDW) { // O(k * (R + log E))
        int count = (k < puntajesDeEstudiantes.cardinal()) ? k : puntajesDeEstudiantes.cardinal(); // O(1)
        Estudiante[] peores = new Estudiante[count]; // O(k)
        for (int i = 0; i < count; i++) { // Bucle O(k)
            peores[i] = puntajesDeEstudiantes.extraerMinimo(); // O(log E)
        }
        for (int i = 0; i < count; i++) { // Bucle O(k)
            Estudiante est = peores[i]; // O(1)
            est.respuestas = examenDW.clone(); // O(R)
            est.respuestasCorrectas = 0; // O(1)
            for (int j = 0; j < est.respuestas.length; j++) { // Bucle O(R)
                if (est.respuestas[j] != -1 && est.respuestas[j] == ExamenCanonico[j]) { // O(1)
                    est.respuestasCorrectas++; // O(1)
                }
            }
            int nuevo_puntaje = (est.respuestasCorrectas * 100) / ExamenCanonico.length; // O(1)
            est.puntaje = nuevo_puntaje; // O(1)
            est.heap_handle = puntajesDeEstudiantes.insertar(est); // O(log E)
        }
    }

    // Complejidad: O(E*R) ya que el valor de las respuestas es acotado.
    public int[] chequearCopias() {
        boolean alguienSeCopio = false; // O(1)
        for (int i = 0; i < estudiantes.length; i++) { // Bucle O(E)
            if (estudiantes[i].esCopion) { // O(1)
                alguienSeCopio = true; // O(1)
                break; // O(1)
            }
        }

        if (alguienSeCopio) { // O(1)
            int count = 0; // O(1)
            for (int i = 0; i < estudiantes.length; i++) { // Bucle O(E)
                if (estudiantes[i].esCopion) { // O(1)
                    count++; // O(1)
                }
            }
            int[] res = new int[count]; // O(E)
            int index = 0; // O(1)
            for (int i = 0; i < estudiantes.length; i++) { // Bucle O(E)
                if (estudiantes[i].esCopion) { // O(1)
                    res[index++] = i; // O(1)
                }
            }
            this._esCopion = new boolean[estudiantes.length]; // O(E)
            for (int i = 0; i < res.length; i++) { // Bucle O(E)
                this._esCopion[res[i]] = true; // O(1)
            }
            return res; // O(1)

        } else { // O(1)
            int E = estudiantes.length; // O(1)
            if (E <= 1) { // O(1)
                this._esCopion = new boolean[E]; // O(1)
                return new int[0]; // O(1)
            }

            int maxRespuesta = 0; // O(1)
            for (int i = 0; i < E; i++) { // Bucle O(E)
                for (int j = 0; j < ExamenCanonico.length; j++) { // Bucle O(R)
                    if (estudiantes[i].respuestas[j] > maxRespuesta) { // O(1)
                        maxRespuesta = estudiantes[i].respuestas[j]; // O(1)
                    }
                }
            }

            int umbral = (E - 1 + 3) / 4; // O(1)
            int R = ExamenCanonico.length; // O(1)

            boolean[][] esRespuestaSospechosa = new boolean[E][R]; // O(E*R)
            for (int j = 0; j < R; j++) { // Bucle externo O(R)
                int[] counts = new int[maxRespuesta + 1]; // O(1) (dominio acotado)
                for (int i = 0; i < E; i++) { // Bucle interno O(E)
                    int respuesta = estudiantes[i].respuestas[j]; // O(1)
                    if (respuesta != -1) { // O(1)
                        counts[respuesta]++; // O(1)
                    }
                }
                for (int i = 0; i < E; i++) { // Bucle interno O(E)
                    int respuesta = estudiantes[i].respuestas[j]; // O(1)
                    if (respuesta != -1) { // O(1)
                        int count = counts[respuesta]; // O(1)
                        if ((count - 1) >= umbral) { // O(1)
                            esRespuestaSospechosa[i][j] = true; // O(1)
                        }
                    }
                }
            }

            boolean[] esCopion = new boolean[E]; // O(E)
            for (int i = 0; i < E; i++) { // Bucle O(E)
                boolean todasSospechosas = true; // O(1)
                int respuestasContestadas = 0; // O(1)
                for (int j = 0; j < R; j++) { // Bucle interno O(R)
                    if (estudiantes[i].respuestas[j] == -1)
                        continue; // O(1)
                    respuestasContestadas++; // O(1)
                    if (!esRespuestaSospechosa[i][j]) { // O(1)
                        todasSospechosas = false; // O(1)
                        break; // O(1)
                    }
                }
                if (respuestasContestadas > 0 && todasSospechosas) { // O(1)
                    esCopion[i] = true; // O(1)
                }
            }

            this._esCopion = esCopion; // O(1)

            int countSospechosos = 0; // O(1)
            for (int i = 0; i < E; i++) { // Bucle O(E)
                if (esCopion[i]) { // O(1)
                    countSospechosos++; // O(1)
                }
            }

            int[] res = new int[countSospechosos]; // O(E)
            int index = 0; // O(1)
            for (int i = 0; i < E; i++) { // Bucle O(E)
                if (esCopion[i]) { // O(1)
                    res[index++] = i; // O(1)
                }
            }
            return res; // O(1)
        }
    }

    // Complejidad: O(E*log E)
    public NotaFinal[] corregir() {
        if (this._esCopion == null) { // O(1)
            return null; // O(1)
        }

        int cantidadValidas = 0; // O(1)
        for (int i = 0; i < estudiantes.length; i++) { // Bucle O(E)
            if (estudiantes[i].entregado && !_esCopion[i]) { // O(1)
                cantidadValidas++; // O(1)
            }
        }

        NotaFinal[] notas_array = new NotaFinal[cantidadValidas]; // O(E)
        int idx = 0; // O(1)
        for (int i = 0; i < estudiantes.length; i++) { // Bucle O(E)
            if (estudiantes[i].entregado && !_esCopion[i]) { // O(1)
                notas_array[idx] = new NotaFinal(estudiantes[i].puntaje, estudiantes[i].id); // O(1)
                idx++; // O(1)
            }
        }

        if (notas_array.length > 0) { // O(1)
            mergeSort(notas_array, 0, notas_array.length - 1); // O(E log E)
        }
        return notas_array; // O(1)
    }

    private void mergeSort(NotaFinal[] arr, int inicio, int fin) { // O(N log N) donde N = fin - inicio
        if (inicio < fin) { // O(1)
            int medio = inicio + (fin - inicio) / 2; // O(1)
            mergeSort(arr, inicio, medio);
            mergeSort(arr, medio + 1, fin);
            merge(arr, inicio, medio, fin);
        }
    }

    private void merge(NotaFinal[] arr, int inicio, int medio, int fin) { // O(N)
        int n1 = medio - inicio + 1;
        int n2 = fin - medio;
        NotaFinal[] izq = new NotaFinal[n1];
        NotaFinal[] der = new NotaFinal[n2];
        for (int i = 0; i < n1; i++)
            izq[i] = arr[inicio + i]; //
        for (int j = 0; j < n2; j++)
            der[j] = arr[medio + 1 + j];

        int i = 0, j = 0, k = inicio;
        while (i < n1 && j < n2) {
            if (compararNotaFinal(izq[i], der[j]) <= 0) {
                arr[k++] = izq[i++];
            } else {
                arr[k++] = der[j++];
            }
        }
        while (i < n1)
            arr[k++] = izq[i++];
        while (j < n2)
            arr[k++] = der[j++];
    }

    private int compararNotaFinal(NotaFinal a, NotaFinal b) { // O(1)
        if (a._nota != b._nota) { // O(1)
            return Double.compare(b._nota, a._nota); // O(1) // descendiente por nota
        }
        return Integer.compare(b._id, a._id); // O(1) // descendiente por ID
    }
}
