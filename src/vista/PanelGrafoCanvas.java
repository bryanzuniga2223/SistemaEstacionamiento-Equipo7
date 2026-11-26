package vista;

import estructuras.Grafo;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.awt.geom.QuadCurve2D;
import javax.swing.JPanel;

public class PanelGrafoCanvas extends JPanel {

    private Grafo<String> grafo;
    private String[] folios;
    private int[] xs;
    private int[] ys;
    private static final int NW = 64;
    private static final int NH = 24;

    public PanelGrafoCanvas() {
        setBackground(Color.WHITE);
    }

    public void setGrafo(Grafo<String> grafo) {
        this.grafo = grafo;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        if (grafo == null || grafo.numVertices() == 0) {
            g2.setColor(Color.GRAY);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2.drawString("Sin grafo - registra una transferencia para verlo.", 10, 22);
            return;
        }
        calcularPosiciones();
        g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
        dibujarAristas(g2);
        g2.setFont(new Font("SansSerif", Font.BOLD, 10));
        FontMetrics fm = g2.getFontMetrics();
        for (int k = 0; k < folios.length; k++) {
            g2.setColor(new Color(20, 140, 90));
            g2.fillOval(xs[k] - NW / 2, ys[k] - NH / 2, NW, NH);
            g2.setColor(Color.WHITE);
            String t = etiqueta(folios[k]);
            g2.drawString(t, xs[k] - fm.stringWidth(t) / 2, ys[k] + fm.getAscent() / 2 - 1);
        }
    }

    private String etiqueta(String folio) {
        return folio.length() > 4 ? "..." + folio.substring(folio.length() - 4) : folio;
    }

    private void calcularPosiciones() {
        int n = grafo.numVertices();
        folios = new String[n];
        Grafo.Vertice<String> v = grafo.getVertices();
        int i = 0;
        while (v != null) {
            folios[i++] = v.dato;
            v = v.siguiente;
        }
        for (int a = 1; a < n; a++) {
            String clave = folios[a];
            int b = a - 1;
            while (b >= 0 && folios[b].compareTo(clave) > 0) {
                folios[b + 1] = folios[b];
                b--;
            }
            folios[b + 1] = clave;
        }
        xs = new int[n];
        ys = new int[n];
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int rx = Math.max(10, getWidth() / 2 - NW / 2 - 40);
        int ry = Math.max(10, getHeight() / 2 - NH / 2 - 14);
        for (int k = 0; k < n; k++) {
            if (n == 1) {
                xs[k] = cx;
                ys[k] = cy;
            } else {
                double ang = 2 * Math.PI * k / n - Math.PI / 2;
                xs[k] = cx + (int) Math.round(rx * Math.cos(ang));
                ys[k] = cy + (int) Math.round(ry * Math.sin(ang));
            }
        }
    }

    private int indice(String folio) {
        for (int k = 0; k < folios.length; k++) {
            if (folios[k].equals(folio)) return k;
        }
        return -1;
    }

    private boolean existeArista(String origen, String destino) {
        Grafo.Vertice<String> v = grafo.getVertices();
        while (v != null) {
            if (v.dato.equals(origen)) {
                Grafo.Arista<String> a = v.aristas;
                while (a != null) {
                    if (a.destino.equals(destino)) return true;
                    a = a.siguiente;
                }
            }
            v = v.siguiente;
        }
        return false;
    }

    private double[] borde(int k, double haciaX, double haciaY) {
        double dx = haciaX - xs[k];
        double dy = haciaY - ys[k];
        double a = NW / 2.0;
        double b = NH / 2.0;
        double d = Math.sqrt((dx * dx) / (a * a) + (dy * dy) / (b * b));
        if (d == 0) return new double[]{xs[k], ys[k]};
        return new double[]{xs[k] + dx / d, ys[k] + dy / d};
    }

    private void dibujarAristas(Graphics2D g) {
        Grafo.Vertice<String> v = grafo.getVertices();
        while (v != null) {
            Grafo.Arista<String> a = v.aristas;
            while (a != null) {
                int io = indice(v.dato);
                int id = indice(a.destino);
                if (io >= 0 && id >= 0 && io != id) dibujarArista(g, io, id, a.peso);
                a = a.siguiente;
            }
            v = v.siguiente;
        }
    }

    private void dibujarArista(Graphics2D g, int io, int id, double peso) {
        boolean doble = existeArista(folios[id], folios[io]);
        double mx = (xs[io] + xs[id]) / 2.0;
        double my = (ys[io] + ys[id]) / 2.0;
        double dx = xs[id] - xs[io];
        double dy = ys[id] - ys[io];
        double len = Math.sqrt(dx * dx + dy * dy);
        if (len == 0) return;
        double off = doble ? 22 : 0;
        double cx = mx + (-dy / len) * off;
        double cy = my + (dx / len) * off;
        double[] p1 = borde(io, cx, cy);
        double[] p2 = borde(id, cx, cy);
        g.setColor(Color.DARK_GRAY);
        g.setStroke(new BasicStroke(1.4f));
        if (doble) g.draw(new QuadCurve2D.Double(p1[0], p1[1], cx, cy, p2[0], p2[1]));
        else g.drawLine((int) p1[0], (int) p1[1], (int) p2[0], (int) p2[1]);
        double ang = Math.atan2(p2[1] - cy, p2[0] - cx);
        if (!doble) ang = Math.atan2(p2[1] - p1[1], p2[0] - p1[0]);
        Path2D.Double flecha = new Path2D.Double();
        flecha.moveTo(p2[0], p2[1]);
        flecha.lineTo(p2[0] - 10 * Math.cos(ang - 0.4), p2[1] - 10 * Math.sin(ang - 0.4));
        flecha.lineTo(p2[0] - 10 * Math.cos(ang + 0.4), p2[1] - 10 * Math.sin(ang + 0.4));
        flecha.closePath();
        g.fill(flecha);
        String texto = "$" + formato(peso);
        double lx = doble ? (p1[0] + 2 * cx + p2[0]) / 4.0 : (p1[0] + p2[0]) / 2.0;
        double ly = doble ? (p1[1] + 2 * cy + p2[1]) / 4.0 : (p1[1] + p2[1]) / 2.0;
        FontMetrics fm = g.getFontMetrics();
        int tw = fm.stringWidth(texto);
        g.setColor(Color.WHITE);
        g.fillRect((int) lx - tw / 2 - 2, (int) ly - fm.getAscent() / 2 - 2, tw + 4, fm.getHeight() - 2);
        g.setColor(new Color(150, 40, 40));
        g.drawString(texto, (int) lx - tw / 2, (int) ly + fm.getAscent() / 2 - 1);
    }

    private String formato(double d) {
        if (d == Math.rint(d)) return String.valueOf((long) d);
        return String.valueOf(d);
    }
}
