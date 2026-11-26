package modelo;

public class TransferenciaCajonSaldo extends MovimientoEstacionamiento {

    private String folioBoletoDestino;

    public TransferenciaCajonSaldo(String id, String fechaHora, double monto,
                                   String folioOrigen, String folioDestino) {
        super(id, fechaHora, monto, folioOrigen);
        this.folioBoletoDestino = folioDestino;
    }

    public String getFolioBoletoDestino() { return folioBoletoDestino; }

    @Override public String getTipo() { return "TransferenciaCajonSaldo"; }
    @Override protected String detalleArchivo() { return folioBoletoDestino; }

    @Override public String toString() {
        return super.toString() + " | Folio destino: " + folioBoletoDestino;
    }
}
