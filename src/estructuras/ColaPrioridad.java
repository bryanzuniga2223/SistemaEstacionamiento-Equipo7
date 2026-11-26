package estructuras;

public class ColaPrioridad<T extends Comparable<T>> {

    private static class NodoCola<T> {
        T dato;
        int prioridad;
        NodoCola<T> siguiente;

        NodoCola(T d, int p) {
            dato = d;
            prioridad = p;
            siguiente = null;
        }
    }

    private NodoCola<T> frente;
    private int tam;

    public ColaPrioridad() {
        frente = null;
        tam = 0;
    }

    public boolean vacia() { return frente == null; }
    public int tam() { return tam; }

    public boolean encolar(T dato, int prioridad) {
        if (dato == null || contiene(dato)) return false;
        NodoCola<T> nuevo = new NodoCola<T>(dato, prioridad);
        if (frente == null || nuevo.prioridad < frente.prioridad) {
            nuevo.siguiente = frente;
            frente = nuevo;
            tam++;
            return true;
        }
        NodoCola<T> p = frente;
        while (p.siguiente != null && p.siguiente.prioridad <= nuevo.prioridad) {
            p = p.siguiente;
        }
        nuevo.siguiente = p.siguiente;
        p.siguiente = nuevo;
        tam++;
        return true;
    }

    public T desencolar() {
        if (frente == null) return null;
        T d = frente.dato;
        frente = frente.siguiente;
        tam--;
        return d;
    }

    public T peek() {
        return frente == null ? null : frente.dato;
    }

    public boolean contiene(T dato) {
        NodoCola<T> p = frente;
        while (p != null) {
            if (p.dato.compareTo(dato) == 0) return true;
            p = p.siguiente;
        }
        return false;
    }

    public String listar() {
        if (frente == null) return "(cola vacia - nadie en espera)";
        StringBuilder sb = new StringBuilder();
        NodoCola<T> p = frente;
        int i = 1;
        while (p != null) {
            sb.append(i).append(". P").append(p.prioridad).append(" | ")
              .append(p.dato.toString()).append("\n");
            p = p.siguiente;
            i++;
        }
        return sb.toString();
    }

    public void vaciar() {
        frente = null;
        tam = 0;
    }
}
