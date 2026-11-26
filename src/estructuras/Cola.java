package estructuras;

public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tam;

    public Cola() {
        frente = null;
        fin = null;
        tam = 0;
    }

    public boolean vacia() { return frente == null; }
    public int tam() { return tam; }

    public void encolar(T dato) {
        if (dato == null) return;
        Nodo<T> nuevo = new Nodo<T>(dato);
        if (fin == null) {
            frente = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        tam++;
    }

    public T desencolar() {
        if (frente == null) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tam--;
        return dato;
    }

    public T peek() {
        return frente == null ? null : frente.dato;
    }

    public void vaciar() {
        frente = null;
        fin = null;
        tam = 0;
    }
}
