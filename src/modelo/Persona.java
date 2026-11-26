package modelo;

public abstract class Persona {

    protected String nombre;
    protected String apellidos;
    protected String telefono;
    protected String correo;

    public Persona(String nombre, String apellidos, String telefono, String correo) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String nombreCompleto() {
        return nombre + " " + apellidos;
    }

    public abstract String getClave();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Persona otra = (Persona) obj;
        String clave = getClave();
        String claveOtra = otra.getClave();
        if (clave == null) return claveOtra == null;
        return clave.equals(claveOtra);
    }

    @Override
    public int hashCode() {
        String clave = getClave();
        return clave == null ? 0 : clave.hashCode();
    }

    @Override
    public String toString() {
        return nombreCompleto() + " | Tel: " + telefono + " | Correo: " + correo;
    }
}
