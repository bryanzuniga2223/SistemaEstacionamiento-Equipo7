package modelo;

public class BoletoPorHora extends BoletoEstacionamiento {

    private String horaEntrada;
    private double tarifaHora;

    public BoletoPorHora(String folio, String curpConductor, String rfcOperador,
                         String placasVehiculo, String marcaModelo, int nivelCajon,
                         double saldoAbonado, String estado,
                         String horaEntrada, double tarifaHora) {
        super(folio, curpConductor, rfcOperador, placasVehiculo, marcaModelo,
                nivelCajon, saldoAbonado, estado);
        this.horaEntrada = horaEntrada;
        this.tarifaHora = tarifaHora;
    }

    public String getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(String horaEntrada) { this.horaEntrada = horaEntrada; }
    public double getTarifaHora() { return tarifaHora; }
    public void setTarifaHora(double tarifaHora) { this.tarifaHora = tarifaHora; }

    @Override
    public String getModalidad() { return "BoletoPorHora"; }

    @Override
    protected String detalleArchivo() {
        return horaEntrada + "|" + tarifaHora;
    }

    @Override
    public String toString() {
        return super.toString() + " | Entrada: " + horaEntrada + " | Tarifa/h: $" + tarifaHora;
    }
}
