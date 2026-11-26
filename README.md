# Sistema 7 - Estacionamiento

Proyecto Final de Estructuras de Datos I — Equipo 7
Universidad de Guadalajara, Centro Universitario de Tonalá

**Integrantes:**
- Gonzalez Nuñez Isai
- Zuñiga De Leon Bryan

## Descripción
Sistema de gestión de estacionamiento en Java Swing con estructuras de datos dinámicas
propias basadas en nodos y genéricas (sin java.util ni bases de datos):
- Listas circulares ordenadas (operadores, conductores, boletos, movimientos)
- Cola de prioridad (control de acceso en caseta)
- Pila acotada a 10 (deserción / reversión de movimientos)
- Árbol BST (boletos del cliente) y grafo dirigido ponderado (transferencias), dibujados en JPanel

## Requisitos
- JDK 25 (o la versión configurada en Properties → Sources)
- Apache NetBeans

## Cómo compilar y ejecutar
1. En NetBeans: File → Open Project → seleccionar la carpeta `SistemaEstacionamiento`.
2. Run → Clean and Build Project (Shift + F11).
3. Run → Run Project (F6).
- Clase principal: `vista.VentanaPrincipal`

## Datos
Los archivos de la carpeta `datos/` (operadores.txt, conductores.txt, boletos.txt,
movimientos_estacionamiento.txt) se cargan al abrir la aplicación y se guardan al cerrarla.

## Estructura
- `src/estructuras` — Nodo, ListaCircularOrdenada, Pila, Cola, ColaPrioridad, ArbolBST, Grafo
- `src/modelo` — Jerarquías de herencia (Persona, BoletoEstacionamiento, MovimientoEstacionamiento)
- `src/persistencia` — Lectura/escritura de archivos
- `src/vista` — Interfaz gráfica (VentanaPrincipal y lienzos del árbol y grafo)