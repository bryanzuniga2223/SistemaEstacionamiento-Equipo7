package estructuras;

public class Grafo<T> {

    public static class Arista<T> {
        public T destino;
        public double peso;
        public Arista<T> siguiente;

        public Arista(T d, double p) { destino = d; peso = p; siguiente = null; }
    }

    public static class Vertice<T> {
        public T dato;
        public Arista<T> aristas;
        public Vertice<T> siguiente;

        public Vertice(T d) { dato = d; aristas = null; siguiente = null; }
    }

    private Vertice<T> vertices;

    public Grafo() { vertices = null; }

    public Vertice<T> getVertices() { return vertices; }

    public boolean existeVertice(T dato) {
        return buscarVertice(dato) != null;
    }

    private Vertice<T> buscarVertice(T dato) {
        Vertice<T> v = vertices;
        while (v != null) {
            if (v.dato.equals(dato)) return v;
            v = v.siguiente;
        }
        return null;
    }

    public void agregarVertice(T dato) {
        if (dato == null || existeVertice(dato)) return;
        Vertice<T> nuevo = new Vertice<T>(dato);
        nuevo.siguiente = vertices;
        vertices = nuevo;
    }

    public void agregarArista(T origen, T destino, double peso) {
        agregarVertice(origen);
        agregarVertice(destino);
        Vertice<T> v = buscarVertice(origen);
        Arista<T> a = v.aristas;
        while (a != null) {
            if (a.destino.equals(destino)) { a.peso = Math.round((a.peso + peso) * 100.0) / 100.0; return; }
            a = a.siguiente;
        }
        Arista<T> nueva = new Arista<T>(destino, peso);
        if (v.aristas == null) {
            v.aristas = nueva;
        } else {
            Arista<T> ultimo = v.aristas;
            while (ultimo.siguiente != null) ultimo = ultimo.siguiente;
            ultimo.siguiente = nueva;
        }
    }

    public int numVertices() {
        int n = 0;
        Vertice<T> v = vertices;
        while (v != null) { n++; v = v.siguiente; }
        return n;
    }

    public String listar() {
        if (vertices == null) return "(grafo vacio - sin transferencias)";
        StringBuilder sb = new StringBuilder();
        Vertice<T> v = vertices;
        while (v != null) {
            sb.append(v.dato).append(" -> ");
            if (v.aristas == null) sb.append("(sin salidas)");
            Arista<T> a = v.aristas;
            while (a != null) {
                sb.append(a.destino).append(" ($").append(a.peso).append(")  ");
                a = a.siguiente;
            }
            sb.append("\n");
            v = v.siguiente;
        }
        return sb.toString();
    }

    private boolean visitado(T dato, Nodo<T> lista) {
        Nodo<T> p = lista;
        while (p != null) {
            if (p.dato.equals(dato)) return true;
            p = p.siguiente;
        }
        return false;
    }

    private Nodo<T> marcar(T dato, Nodo<T> lista) {
        Nodo<T> nuevo = new Nodo<T>(dato);
        nuevo.siguiente = lista;
        return nuevo;
    }

    public String bfs(T inicio) {
        if (!existeVertice(inicio)) return "(el vertice inicial no esta en el grafo)";
        Nodo<T> visitados = null;
        Cola<T> cola = new Cola<T>();
        cola.encolar(inicio);
        visitados = marcar(inicio, visitados);
        StringBuilder sb = new StringBuilder();
        while (!cola.vacia()) {
            T actual = cola.desencolar();
            sb.append(actual).append(" -> ");
            Vertice<T> v = buscarVertice(actual);
            Arista<T> a = v.aristas;
            while (a != null) {
                if (!visitado(a.destino, visitados)) {
                    visitados = marcar(a.destino, visitados);
                    cola.encolar(a.destino);
                }
                a = a.siguiente;
            }
        }
        return quitarFlecha(sb);
    }

    private String quitarFlecha(StringBuilder sb) {
        if (sb.length() < 4) return sb.toString();
        return sb.substring(0, sb.length() - 4);
    }

    public String dfs(T inicio) {
        if (!existeVertice(inicio)) return "(el vertice inicial no esta en el grafo)";
        Nodo<T> visitados = null;
        Nodo<T> pila = new Nodo<T>(inicio);
        visitados = marcar(inicio, visitados);
        StringBuilder sb = new StringBuilder();
        while (pila != null) {
            T actual = pila.dato;
            pila = pila.siguiente;
            sb.append(actual).append(" -> ");

            Vertice<T> v = buscarVertice(actual);
            Nodo<T> vecinos = null;
            Arista<T> a = v.aristas;
            while (a != null) {
                Nodo<T> n = new Nodo<T>(a.destino);
                n.siguiente = vecinos;
                vecinos = n;
                a = a.siguiente;
            }
            Nodo<T> k = vecinos;
            while (k != null) {
                if (!visitado(k.dato, visitados)) {
                    visitados = marcar(k.dato, visitados);
                    Nodo<T> nuevo = new Nodo<T>(k.dato);
                    nuevo.siguiente = pila;
                    pila = nuevo;
                }
                k = k.siguiente;
            }
        }
        return quitarFlecha(sb);
    }

    public void vaciar() { vertices = null; }
}
