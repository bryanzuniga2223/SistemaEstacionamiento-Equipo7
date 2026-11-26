package modelo;

public class PensionMensual extends BoletoEstacionamiento {

    private String fechaVencimiento;
    private double cuotaMensual;

    public PensionMensual(String folio, String curpConductor, String rfcOperador,
                          String placasVehiculo, String marcaModelo, int nivelCajon,
                          double saldoAbonado, String estado,
                          String fechaVencimiento, double cuotaMensual) {
        super(folio, curpConductor, rfcOperador, placasVehiculo, marcaModelo,
                nivelCajon, saldoAbonado, estado);
        this.fechaVencimiento = fechaVencimiento;
        this.cuotaMensual = cuotaMensual;
    }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public double getCuotaMensual() { return cuotaMensual; }
    public void setCuotaMensual(double cuotaMensual) { this.cuotaMensual = cuotaMensual; }

    @Override
    public String getModalidad() { return "PensionMensual"; }

    @Override
    protected String detalleArchivo() {
        return fechaVencimiento + "|" + cuotaMensual;
    }

    @Override
    public String toString() {
        return super.toString() + " | Vence: " + fechaVencimiento + " | Cuota: $" + cuotaMensual;
    }
}
