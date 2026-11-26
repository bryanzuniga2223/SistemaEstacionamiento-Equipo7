package persistencia;

import estructuras.ListaCircularOrdenada;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import modelo.BoletoEstacionamiento;
import modelo.Conductor;
import modelo.MovimientoEstacionamiento;
import modelo.Operador;

public class GestorArchivos {

    public static final String DIR = "datos";
    public static final String F_OPERADORES = DIR + "/operadores.txt";
    public static final String F_CONDUCTORES = DIR + "/conductores.txt";
    public static final String F_BOLETOS = DIR + "/boletos.txt";
    public static final String F_MOVIMIENTOS = DIR + "/movimientos_estacionamiento.txt";

    private static void asegurarDir() {
        File d = new File(DIR);
        if (!d.exists()) d.mkdirs();
    }

    private static void escribir(String archivo, String contenido) throws IOException {
        asegurarDir();
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))) {
            bw.write(contenido);
        }
    }

    public static void guardarOperadores(ListaCircularOrdenada<Operador> lista) throws IOException {
        StringBuilder sb = new StringBuilder();
        Operador[] arr = lista.toArreglo(Operador.class);
        for (int i = 0; i < arr.length; i++) sb.append(arr[i].toArchivo()).append("\n");
        escribir(F_OPERADORES, sb.toString());
    }

    public static void guardarConductores(ListaCircularOrdenada<Conductor> lista) throws IOException {
        StringBuilder sb = new StringBuilder();
        Conductor[] arr = lista.toArreglo(Conductor.class);
        for (int i = 0; i < arr.length; i++) sb.append(arr[i].toArchivo()).append("\n");
        escribir(F_CONDUCTORES, sb.toString());
    }

    public static void guardarBoletos(ListaCircularOrdenada<BoletoEstacionamiento> lista) throws IOException {
        StringBuilder sb = new StringBuilder();
        BoletoEstacionamiento[] arr = lista.toArreglo(BoletoEstacionamiento.class);
        for (int i = 0; i < arr.length; i++) sb.append(arr[i].toArchivo()).append("\n");
        escribir(F_BOLETOS, sb.toString());
    }

    public static void guardarMovimientos(ListaCircularOrdenada<MovimientoEstacionamiento> lista) throws IOException {
        StringBuilder sb = new StringBuilder();
        MovimientoEstacionamiento[] arr = lista.toArreglo(MovimientoEstacionamiento.class);
        for (int i = 0; i < arr.length; i++) sb.append(arr[i].toArchivo()).append("\n");
        escribir(F_MOVIMIENTOS, sb.toString());
    }

    public static void guardarTodo(ListaCircularOrdenada<Operador> ops,
            ListaCircularOrdenada<Conductor> cons,
            ListaCircularOrdenada<BoletoEstacionamiento> bols,
            ListaCircularOrdenada<MovimientoEstacionamiento> movs) throws IOException {
        guardarOperadores(ops);
        guardarConductores(cons);
        guardarBoletos(bols);
        guardarMovimientos(movs);
    }

    private static String[] leerLineas(String archivo) throws IOException {
        File f = new File(archivo);
        if (!f.exists()) return new String[0];
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().length() > 0) sb.append(linea).append("\n");
            }
        }
        if (sb.length() == 0) return new String[0];
        return sb.toString().split("\n");
    }

    public static void cargarOperadores(ListaCircularOrdenada<Operador> lista) throws IOException {
        String[] lineas = leerLineas(F_OPERADORES);
        for (int i = 0; i < lineas.length; i++) {
            Operador o = Operador.fromArchivo(lineas[i]);
            if (o != null) lista.insertar(o);
        }
    }

    public static void cargarConductores(ListaCircularOrdenada<Conductor> lista) throws IOException {
        String[] lineas = leerLineas(F_CONDUCTORES);
        for (int i = 0; i < lineas.length; i++) {
            Conductor c = Conductor.fromArchivo(lineas[i]);
            if (c != null) lista.insertar(c);
        }
    }

    public static void cargarBoletos(ListaCircularOrdenada<BoletoEstacionamiento> lista) throws IOException {
        String[] lineas = leerLineas(F_BOLETOS);
        for (int i = 0; i < lineas.length; i++) {
            BoletoEstacionamiento b = BoletoEstacionamiento.fromArchivo(lineas[i]);
            if (b != null) lista.insertar(b);
        }
    }

    public static void cargarMovimientos(ListaCircularOrdenada<MovimientoEstacionamiento> lista) throws IOException {
        String[] lineas = leerLineas(F_MOVIMIENTOS);
        for (int i = 0; i < lineas.length; i++) {
            MovimientoEstacionamiento m = MovimientoEstacionamiento.fromArchivo(lineas[i]);
            if (m != null) lista.insertar(m);
        }
    }

    public static void cargarTodo(ListaCircularOrdenada<Operador> ops,
            ListaCircularOrdenada<Conductor> cons,
            ListaCircularOrdenada<BoletoEstacionamiento> bols,
            ListaCircularOrdenada<MovimientoEstacionamiento> movs) throws IOException {
        cargarOperadores(ops);
        cargarConductores(cons);
        cargarBoletos(bols);
        cargarMovimientos(movs);
    }
}
