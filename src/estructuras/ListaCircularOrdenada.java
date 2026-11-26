package estructuras;

import java.lang.reflect.Array;

public class ListaCircularOrdenada<T extends Comparable<T>> {

    private Nodo<T> cabeza;
    private Nodo<T> actual;
    private int tam;

    public ListaCircularOrdenada() {
        cabeza = null;
        actual = null;
        tam = 0;
    }

    public boolean vacia() { return cabeza == null; }
    public int tam() { return tam; }

    public boolean insertar(T dato) {
        if (dato == null) return false;
        if (buscar(dato) != null) return false;
        Nodo<T> nuevo = new Nodo<T>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            nuevo.siguiente = nuevo;
            tam = 1;
            return true;
        }
        if (dato.compareTo(cabeza.dato) < 0) {
            Nodo<T> ultimo = cabeza;
            while (ultimo.siguiente != cabeza) ultimo = ultimo.siguiente;
            nuevo.siguiente = cabeza;
            ultimo.siguiente = nuevo;
            cabeza = nuevo;
            tam++;
            return true;
        }
        Nodo<T> p = cabeza;
        while (p.siguiente != cabeza && dato.compareTo(p.siguiente.dato) > 0) {
            p = p.siguiente;
        }
        nuevo.siguiente = p.siguiente;
        p.siguiente = nuevo;
        tam++;
        return true;
    }

    public T buscar(T dato) {
        if (cabeza == null || dato == null) return null;
        Nodo<T> p = cabeza;
        do {
            if (dato.compareTo(p.dato) == 0) return p.dato;
            p = p.siguiente;
        } while (p != cabeza);
        return null;
    }

    public boolean eliminar(T dato) {
        if (cabeza == null || dato == null) return false;
        if (dato.compareTo(cabeza.dato) == 0) {
            if (tam == 1) {
                cabeza = null;
                actual = null;
            } else {
                Nodo<T> ultimo = cabeza;
                while (ultimo.siguiente != cabeza) ultimo = ultimo.siguiente;
                cabeza = cabeza.siguiente;
                ultimo.siguiente = cabeza;
                if (actual != null && dato.compareTo(actual.dato) == 0) actual = cabeza;
            }
            tam--;
            return true;
        }
        Nodo<T> p = cabeza;
        while (p.siguiente != cabeza) {
            if (dato.compareTo(p.siguiente.dato) == 0) {
                if (actual != null && dato.compareTo(actual.dato) == 0) actual = p.siguiente.siguiente;
                p.siguiente = p.siguiente.siguiente;
                tam--;
                return true;
            }
            p = p.siguiente;
        }
        return false;
    }

    public String recorrer() {
        if (cabeza == null) return "(lista vacia)";
        StringBuilder sb = new StringBuilder();
        Nodo<T> p = cabeza;
        int i = 1;
        do {
            sb.append(i++).append(". ").append(p.dato.toString()).append("\n");
            p = p.siguiente;
        } while (p != cabeza);
        sb.append("(ciclo completo: el ultimo vuelve al primero)\n");
        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    public T[] toArreglo(Class<T> clase) {
        T[] arr = (T[]) Array.newInstance(clase, tam);
        if (cabeza == null) return arr;
        Nodo<T> p = cabeza;
        int i = 0;
        do {
            arr[i++] = p.dato;
            p = p.siguiente;
        } while (p != cabeza);
        return arr;
    }

    public T getPrimero() {
        return cabeza == null ? null : cabeza.dato;
    }

    public T siguiente() {
        if (cabeza == null) return null;
        if (actual == null) actual = cabeza;
        else actual = actual.siguiente;
        return actual.dato;
    }

    public T anterior() {
        if (cabeza == null) return null;
        if (actual == null || actual == cabeza) {
            Nodo<T> p = cabeza;
            while (p.siguiente != cabeza) p = p.siguiente;
            actual = p;
            return actual.dato;
        }
        Nodo<T> p = cabeza;
        while (p.siguiente != actual) p = p.siguiente;
        actual = p;
        return actual.dato;
    }

    public T getActual() {
        return actual == null ? null : actual.dato;
    }

    public int posicionActual() {
        if (cabeza == null || actual == null) return 0;
        Nodo<T> p = cabeza;
        int i = 1;
        while (p != actual) {
            p = p.siguiente;
            i++;
        }
        return i;
    }

    public void reiniciarCursor() {
        actual = null;
    }

    public void vaciar() {
        cabeza = null;
        actual = null;
        tam = 0;
    }
}
