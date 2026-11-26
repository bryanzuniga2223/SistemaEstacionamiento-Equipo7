package vista;

import estructuras.ArbolBST;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import modelo.BoletoEstacionamiento;

public class PanelArbolCanvas extends JPanel {

    private ArbolBST<BoletoEstacionamiento> arbol;
    private int[] xs;
    private int alto;
    private int ancho;
    private int pasoY;
    private int margenY;

    public PanelArbolCanvas() {
        setBackground(Color.WHITE);
    }

    public void setArbol(ArbolBST<BoletoEstacionamiento> arbol) {
        this.arbol = arbol;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        if (arbol == null || arbol.vacio()) {
            g2.setColor(Color.GRAY);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2.drawString("Sin arbol - elige una CURP y pulsa Generar Arbol.", 10, 22);
            return;
        }
        BoletoEstacionamiento[] inorden = arbol.inordenArreglo(BoletoEstacionamiento.class);
        int n = inorden.length;
        ancho = Math.max(getWidth(), 60);
        alto = Math.max(getHeight(), 40);
        xs = new int[n];
        for (int i = 0; i < n; i++) xs[i] = (i + 1) * ancho / (n + 1);
        int niveles = arbol.altura();
        margenY = 16;
        pasoY = niveles > 1 ? (alto - 2 * margenY) / (niveles - 1) : 0;
        if (pasoY > 60) pasoY = 60;
        int slot = ancho / (n + 1);
        boolean completo = slot >= 78;
        g2.setFont(new Font("SansSerif", Font.BOLD, 10));
        dibujarLineas(g2, arbol.getRaiz(), inorden, 0);
        dibujarNodos(g2, arbol.getRaiz(), inorden, 0, completo);
    }

    private int indice(BoletoEstacionamiento[] arr, String folio) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getFolio().equals(folio)) return i;
        }
        return -1;
    }

    private int yDe(int profundidad, int niveles) {
        if (niveles <= 1) return alto / 2;
        int total = pasoY * (niveles - 1);
        int inicio = (alto - total) / 2;
        return inicio + profundidad * pasoY;
    }

    private void dibujarLineas(Graphics2D g, ArbolBST.NodoArbol<BoletoEstacionamiento> nodo, BoletoEstacionamiento[] inorden, int profundidad) {
        if (nodo == null) return;
        int niveles = arbol.altura();
        int x = xs[indice(inorden, nodo.dato.getFolio())];
        int y = yDe(profundidad, niveles);
        g.setColor(Color.DARK_GRAY);
        g.setStroke(new BasicStroke(1.5f));
        if (nodo.izq != null) {
            int xi = xs[indice(inorden, nodo.izq.dato.getFolio())];
            g.drawLine(x, y, xi, yDe(profundidad + 1, niveles));
        }
        if (nodo.der != null) {
            int xd = xs[indice(inorden, nodo.der.dato.getFolio())];
            g.drawLine(x, y, xd, yDe(profundidad + 1, niveles));
        }
        dibujarLineas(g, nodo.izq, inorden, profundidad + 1);
        dibujarLineas(g, nodo.der, inorden, profundidad + 1);
    }

    private void dibujarNodos(Graphics2D g, ArbolBST.NodoArbol<BoletoEstacionamiento> nodo, BoletoEstacionamiento[] inorden,
                              int profundidad, boolean completo) {
        if (nodo == null) return;
        int niveles = arbol.altura();
        int x = xs[indice(inorden, nodo.dato.getFolio())];
        int y = yDe(profundidad, niveles);
        String texto = nodo.dato.getFolio();
        if (!completo && texto.length() > 4) texto = texto.substring(texto.length() - 4);
        FontMetrics fm = g.getFontMetrics();
        int w = fm.stringWidth(texto) + 16;
        int h = 22;
        g.setColor(new Color(33, 110, 180));
        g.fillRoundRect(x - w / 2, y - h / 2, w, h, h, h);
        g.setColor(Color.WHITE);
        g.drawString(texto, x - fm.stringWidth(texto) / 2, y + fm.getAscent() / 2 - 1);
        dibujarNodos(g, nodo.izq, inorden, profundidad + 1, completo);
        dibujarNodos(g, nodo.der, inorden, profundidad + 1, completo);
    }
}
