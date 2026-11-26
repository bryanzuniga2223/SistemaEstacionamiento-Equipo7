package modelo;

public class CobroSalida extends MovimientoEstacionamiento {

    public CobroSalida(String id, String fechaHora, double monto, String folioOrigen) {
        super(id, fechaHora, monto, folioOrigen);
    }

    @Override public String getTipo() { return "CobroSalida"; }
    @Override protected String detalleArchivo() { return ""; }
}
