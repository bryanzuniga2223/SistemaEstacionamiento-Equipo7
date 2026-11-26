package modelo;

public class ConsultaTarifaSaldo extends MovimientoEstacionamiento {

    public ConsultaTarifaSaldo(String id, String fechaHora, double monto, String folioOrigen) {
        super(id, fechaHora, monto, folioOrigen);
    }

    @Override public String getTipo() { return "ConsultaTarifaSaldo"; }
    @Override protected String detalleArchivo() { return ""; }
}
