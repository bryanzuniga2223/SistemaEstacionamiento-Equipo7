package modelo;

public class RegistroEntradaAbono extends MovimientoEstacionamiento {

    public RegistroEntradaAbono(String id, String fechaHora, double monto, String folioOrigen) {
        super(id, fechaHora, monto, folioOrigen);
    }

    @Override public String getTipo() { return "RegistroEntradaAbono"; }
    @Override protected String detalleArchivo() { return ""; }
}
