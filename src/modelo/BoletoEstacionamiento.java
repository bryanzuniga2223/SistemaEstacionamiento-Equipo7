package modelo;

public abstract class BoletoEstacionamiento implements Comparable<BoletoEstacionamiento> {

    protected String folio;
    protected String curpConductor;
    protected String rfcOperador;
    protected String placasVehiculo;
    protected String marcaModelo;
    protected int nivelCajon;
    protected double saldoAbonado;
    protected String estado;

    public BoletoEstacionamiento(String folio, String curpConductor, String rfcOperador,
                                 String placasVehiculo, String marcaModelo, int nivelCajon,
                                 double saldoAbonado, String estado) {
        this.folio = folio;
        this.curpConductor = curpConductor;
        this.rfcOperador = rfcOperador;
        this.placasVehiculo = placasVehiculo;
        this.marcaModelo = marcaModelo;
        this.nivelCajon = nivelCajon;
        this.saldoAbonado = saldoAbonado;
        this.estado = estado;
    }

    public String getFolio() { return folio; }
    public String getCurpConductor() { return curpConductor; }
    public String getRfcOperador() { return rfcOperador; }
    public String getPlacasVehiculo() { return placasVehiculo; }
    public void setPlacasVehiculo(String placasVehiculo) { this.placasVehiculo = placasVehiculo; }
    public String getMarcaModelo() { return marcaModelo; }
    public void setMarcaModelo(String marcaModelo) { this.marcaModelo = marcaModelo; }
    public int getNivelCajon() { return nivelCajon; }
    public void setNivelCajon(int nivelCajon) { this.nivelCajon = nivelCajon; }
    public double getSaldoAbonado() { return saldoAbonado; }
    public void setSaldoAbonado(double saldoAbonado) { this.saldoAbonado = saldoAbonado; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public abstract String getModalidad();

    @Override
    public int compareTo(BoletoEstacionamiento otro) {
        return this.folio.compareTo(otro.folio);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BoletoEstacionamiento)) return false;
        BoletoEstacionamiento otro = (BoletoEstacionamiento) obj;
        if (folio == null) return otro.folio == null;
        return folio.equals(otro.folio);
    }

    @Override
    public int hashCode() {
        return folio == null ? 0 : folio.hashCode();
    }

    @Override
    public String toString() {
        return "Folio: " + folio + " | " + getModalidad() + " | CURP: " + curpConductor
                + " | RFC: " + rfcOperador + " | Placas: " + placasVehiculo
                + " | " + marcaModelo + " | Cajon: " + nivelCajon
                + " | Saldo: $" + saldoAbonado + " | Estado: " + estado;
    }

    public String toArchivo() {
        return "BOLETO|" + getModalidad() + "|" + folio + "|" + curpConductor + "|"
                + rfcOperador + "|" + placasVehiculo + "|" + marcaModelo + "|"
                + nivelCajon + "|" + saldoAbonado + "|" + estado + "|"
                + detalleArchivo();
    }

    protected abstract String detalleArchivo();

    public static BoletoEstacionamiento fromArchivo(String linea) {
        String[] p = linea.split("\\|", -1);
        if (p.length < 12) return null;
        int nivel;
        double saldo;
        try { nivel = Integer.parseInt(p[7]); } catch (NumberFormatException e) { nivel = 0; }
        try { saldo = Double.parseDouble(p[8]); } catch (NumberFormatException e) { saldo = 0; }
        if ("BoletoPorHora".equals(p[1])) {
            double tarifa;
            try { tarifa = Double.parseDouble(p[11]); } catch (NumberFormatException e) { tarifa = 0; }
            return new BoletoPorHora(p[2], p[3], p[4], p[5], p[6], nivel, saldo, p[9], p[10], tarifa);
        }
        if ("PensionMensual".equals(p[1])) {
            double cuota;
            try { cuota = Double.parseDouble(p[11]); } catch (NumberFormatException e) { cuota = 0; }
            return new PensionMensual(p[2], p[3], p[4], p[5], p[6], nivel, saldo, p[9], p[10], cuota);
        }
        return null;
    }
}
