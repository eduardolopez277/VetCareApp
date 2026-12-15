package cl.duoc.vetcare.model;

public class Dueno {
    private int idDueno;
    private String rut;
    private String nombre;
    private String telefono;

    public Dueno(int idDueno, String rut, String nombre, String telefono) {
        this.idDueno = idDueno;
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getIdDueno() { return idDueno; }
    public void setIdDueno(int idDueno) { this.idDueno = idDueno; }
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}
