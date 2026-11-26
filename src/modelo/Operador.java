package modelo;

public class Operador extends Persona implements Comparable<Operador> {

    private String rfc;
    private String turno;
    private String casetaAsignada;
    private double salario;

    public Operador(String rfc, String nombre, String apellidos, String telefono,
                    String correo, String turno, String casetaAsignada, double salario) {
        super(nombre, apellidos, telefono, correo);
        this.rfc = rfc;
        this.turno = turno;
        this.casetaAsignada = casetaAsignada;
        this.salario = salario;
    }

    @Override
    public String getClave() { return rfc; }

    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public String getCasetaAsignada() { return casetaAsignada; }
    public void setCasetaAsignada(String casetaAsignada) { this.casetaAsignada = casetaAsignada; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    @Override
    public int compareTo(Operador otro) {
        return this.rfc.compareTo(otro.rfc);
    }

    @Override
    public String toString() {
        return "RFC: " + rfc + " | " + nombreCompleto() + " | Tel: " + telefono
                + " | Correo: " + correo + " | Turno: " + turno
                + " | Caseta: " + casetaAsignada + " | Salario: $" + salario;
    }

    public String toArchivo() {
        return "OPERADOR|" + rfc + "|" + nombre + "|" + apellidos + "|" + telefono
                + "|" + correo + "|" + turno + "|" + casetaAsignada + "|" + salario;
    }

    public static Operador fromArchivo(String linea) {
        String[] p = linea.split("\\|", -1);
        if (p.length < 9) return null;
        double sal;
        try { sal = Double.parseDouble(p[8]); } catch (NumberFormatException e) { sal = 0; }
        return new Operador(p[1], p[2], p[3], p[4], p[5], p[6], p[7], sal);
    }
}
