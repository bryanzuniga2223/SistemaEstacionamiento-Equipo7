package estructuras;

import java.lang.reflect.Array;

public class ArbolBST<T extends Comparable<T>> {

    public static class NodoArbol<T> {
        public T dato;
        public NodoArbol<T> izq;
        public NodoArbol<T> der;

        public NodoArbol(T d) {
            dato = d;
            izq = null;
            der = null;
        }
    }

    private NodoArbol<T> raiz;
    private int tam;
    private Etiqueta<T> etiqueta;

    public ArbolBST() {
        raiz = null;
        tam = 0;
    }

    public boolean vacio() { return raiz == null; }
    public int tam() { return tam; }
    public void setEtiqueta(Etiqueta<T> e) { etiqueta = e; }

    private String et(T d) { return etiqueta == null ? d.toString() : etiqueta.de(d); }

    public NodoArbol<T> getRaiz() { return raiz; }

    public boolean insertar(T b) {
        if (b == null) return false;
        if (buscar(b) != null) return false;
        raiz = insertarRec(raiz, b);
        tam++;
        return true;
    }

    private NodoArbol<T> insertarRec(NodoArbol<T> n, T b) {
        if (n == null) return new NodoArbol<T>(b);
        int c = b.compareTo(n.dato);
        if (c < 0) n.izq = insertarRec(n.izq, b);
        else if (c > 0) n.der = insertarRec(n.der, b);
        return n;
    }

    public T buscar(T dato) {
        NodoArbol<T> p = raiz;
        while (p != null) {
            int c = dato.compareTo(p.dato);
            if (c == 0) return p.dato;
            p = c < 0 ? p.izq : p.der;
        }
        return null;
    }

    public String inorden() {
        StringBuilder sb = new StringBuilder();
        inordenRec(raiz, sb);
        return limpiar(sb);
    }

    private void inordenRec(NodoArbol<T> n, StringBuilder sb) {
        if (n == null) return;
        inordenRec(n.izq, sb);
        sb.append(et(n.dato)).append(" -> ");
        inordenRec(n.der, sb);
    }

    public String preorden() {
        StringBuilder sb = new StringBuilder();
        preordenRec(raiz, sb);
        return limpiar(sb);
    }

    private void preordenRec(NodoArbol<T> n, StringBuilder sb) {
        if (n == null) return;
        sb.append(et(n.dato)).append(" -> ");
        preordenRec(n.izq, sb);
        preordenRec(n.der, sb);
    }

    public String postorden() {
        StringBuilder sb = new StringBuilder();
        postordenRec(raiz, sb);
        return limpiar(sb);
    }

    private void postordenRec(NodoArbol<T> n, StringBuilder sb) {
        if (n == null) return;
        postordenRec(n.izq, sb);
        postordenRec(n.der, sb);
        sb.append(et(n.dato)).append(" -> ");
    }

    private String limpiar(StringBuilder sb) {
        if (sb.length() == 0) return "(arbol vacio)";
        return sb.substring(0, sb.length() - 4);
    }

    @SuppressWarnings("unchecked")
    public T[] inordenArreglo(Class<T> clase) {
        T[] arr = (T[]) Array.newInstance(clase, tam);
        int[] i = new int[]{0};
        inordenArrRec(raiz, arr, i);
        return arr;
    }

    private void inordenArrRec(NodoArbol<T> n, T[] arr, int[] i) {
        if (n == null) return;
        inordenArrRec(n.izq, arr, i);
        arr[i[0]++] = n.dato;
        inordenArrRec(n.der, arr, i);
    }

    public void construirBalanceado(T[] ordenados) {
        vaciar();
        construirRec(ordenados, 0, ordenados.length - 1);
    }

    private void construirRec(T[] arr, int ini, int fin) {
        if (ini > fin) return;
        int medio = (ini + fin) / 2;
        insertar(arr[medio]);
        construirRec(arr, ini, medio - 1);
        construirRec(arr, medio + 1, fin);
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(NodoArbol<T> n) {
        if (n == null) return 0;
        int a = alturaRec(n.izq);
        int b = alturaRec(n.der);
        return 1 + (a > b ? a : b);
    }

    public void vaciar() {
        raiz = null;
        tam = 0;
    }
}
