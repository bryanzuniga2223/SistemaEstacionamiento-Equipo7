package modelo;

public abstract class MovimientoEstacionamiento implements Comparable<MovimientoEstacionamiento> {

    protected String idMovimiento;
    protected String fechaHora;
    protected double monto;
    protected String folioBoletoOrigen;

    public MovimientoEstacionamiento(String idMovimiento, String fechaHora,
                                     double monto, String folioBoletoOrigen) {
        this.idMovimiento = idMovimiento;
        this.fechaHora = fechaHora;
        this.monto = monto;
        this.folioBoletoOrigen = folioBoletoOrigen;
    }

    public String getIdMovimiento() { return idMovimiento; }
    public String getFechaHora() { return fechaHora; }
    public double getMonto() { return monto; }
    public String getFolioBoletoOrigen() { return folioBoletoOrigen; }

    public abstract String getTipo();

    @Override
    public int compareTo(MovimientoEstacionamiento otro) {
        int c = this.fechaHora.compareTo(otro.fechaHora);
        if (c != 0) return c;
        return this.idMovimiento.compareTo(otro.idMovimiento);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MovimientoEstacionamiento)) return false;
        MovimientoEstacionamiento otro = (MovimientoEstacionamiento) obj;
        if (idMovimiento == null) return otro.idMovimiento == null;
        return idMovimiento.equals(otro.idMovimiento);
    }

    @Override
    public int hashCode() {
        return idMovimiento == null ? 0 : idMovimiento.hashCode();
    }

    @Override
    public String toString() {
        return "ID: " + idMovimiento + " | " + getTipo() + " | " + fechaHora
                + " | Monto: $" + monto + " | Folio origen: " + folioBoletoOrigen;
    }

    public String toArchivo() {
        return "MOVIMIENTO|" + getTipo() + "|" + idMovimiento + "|" + fechaHora
                + "|" + monto + "|" + folioBoletoOrigen + "|" + detalleArchivo();
    }

    protected abstract String detalleArchivo();

    public static MovimientoEstacionamiento fromArchivo(String linea) {
        String[] p = linea.split("\\|", -1);
        if (p.length < 7) return null;
        double monto;
        try { monto = Double.parseDouble(p[4]); } catch (NumberFormatException e) { monto = 0; }
        String destino = p.length > 6 ? p[6] : "";
        if ("RegistroEntradaAbono".equals(p[1])) return new RegistroEntradaAbono(p[2], p[3], monto, p[5]);
        if ("ConsultaTarifaSaldo".equals(p[1])) return new ConsultaTarifaSaldo(p[2], p[3], monto, p[5]);
        if ("CobroSalida".equals(p[1])) return new CobroSalida(p[2], p[3], monto, p[5]);
        if ("TransferenciaCajonSaldo".equals(p[1])) return new TransferenciaCajonSaldo(p[2], p[3], monto, p[5], destino);
        return null;
    }
}
