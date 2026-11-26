package modelo;

public class Conductor extends Persona implements Comparable<Conductor> {

    private String curp;
    private String tipoCliente;
    private String licencia;
    private String fechaRegistro;

    public Conductor(String curp, String nombre, String apellidos, String telefono,
                     String correo, String tipoCliente, String licencia, String fechaRegistro) {
        super(nombre, apellidos, telefono, correo);
        this.curp = curp;
        this.tipoCliente = tipoCliente;
        this.licencia = licencia;
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String getClave() { return curp; }

    public String getCurp() { return curp; }
    public void setCurp(String curp) { this.curp = curp; }
    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }
    public String getLicencia() { return licencia; }
    public void setLicencia(String licencia) { this.licencia = licencia; }
    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public int getPrioridad() {
        if (tipoCliente == null) return 3;
        if (tipoCliente.startsWith("Discapacidad")) return 1;
        if (tipoCliente.startsWith("Pensión")) return 2;
        return 3;
    }

    @Override
    public int compareTo(Conductor otro) {
        return this.curp.compareTo(otro.curp);
    }

    @Override
    public String toString() {
        return "CURP: " + curp + " | " + nombreCompleto() + " | Tel: " + telefono
                + " | Correo: " + correo + " | Tipo: " + tipoCliente
                + " | Licencia: " + licencia + " | Registro: " + fechaRegistro;
    }

    public String toArchivo() {
        return "CONDUCTOR|" + curp + "|" + nombre + "|" + apellidos + "|" + telefono
                + "|" + correo + "|" + tipoCliente + "|" + licencia + "|" + fechaRegistro;
    }

    public static Conductor fromArchivo(String linea) {
        String[] p = linea.split("\\|", -1);
        if (p.length < 9) return null;
        return new Conductor(p[1], p[2], p[3], p[4], p[5], p[6], p[7], p[8]);
    }
}
