package estructuras;

public class Pila<T> {

    public static final int MAX = 10;

    private Nodo<T> tope;
    private int tam;

    public Pila() {
        tope = null;
        tam = 0;
    }

    public boolean vacia() { return tope == null; }
    public int tam() { return tam; }

    public void push(T dato) {
        if (dato == null) return;
        if (tam == MAX) descartarBase();
        Nodo<T> nuevo = new Nodo<T>(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
        tam++;
    }

    private void descartarBase() {
        if (tope == null) return;
        if (tope.siguiente == null) {
            tope = null;
            tam = 0;
            return;
        }
        Nodo<T> p = tope;
        while (p.siguiente.siguiente != null) p = p.siguiente;
        p.siguiente = null;
        tam--;
    }

    public T pop() {
        if (tope == null) return null;
        T dato = tope.dato;
        tope = tope.siguiente;
        tam--;
        return dato;
    }

    public T peek() {
        return tope == null ? null : tope.dato;
    }

    public boolean eliminar(T dato) {
        if (tope == null || dato == null) return false;
        if (tope.dato.equals(dato)) {
            tope = tope.siguiente;
            tam--;
            return true;
        }
        Nodo<T> p = tope;
        while (p.siguiente != null) {
            if (p.siguiente.dato.equals(dato)) {
                p.siguiente = p.siguiente.siguiente;
                tam--;
                return true;
            }
            p = p.siguiente;
        }
        return false;
    }

    public boolean contiene(T dato) {
        Nodo<T> p = tope;
        while (p != null) {
            if (p.dato.equals(dato)) return true;
            p = p.siguiente;
        }
        return false;
    }

    public String listar() {
        if (tope == null) return "(pila vacia)";
        StringBuilder sb = new StringBuilder();
        Nodo<T> p = tope;
        int i = 1;
        while (p != null) {
            sb.append(i).append(". ").append(p.dato.toString()).append("\n");
            p = p.siguiente;
            i++;
        }
        return sb.toString();
    }

    public void vaciar() {
        tope = null;
        tam = 0;
    }
}
