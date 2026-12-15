package cl.duoc.vetcare.model;

public abstract class Mascota implements Atendible {
    private int idMascota;
    private String nombre;
    private int edad;
    private double peso;
    private Dueno dueno;

    public Mascota(int idMascota, String nombre, int edad, double peso, Dueno dueno) {
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.dueno = dueno;
    }

    public double calcularCostoConsulta(double porcentajeDescuento) {
        double base = calcularCostoConsulta();
        return base - (base * (porcentajeDescuento / 100.0));
    }

    public abstract String getTipoMascota();
    public abstract String getDetalleEspecifico();

    public int getIdMascota() { return idMascota; }
    public void setIdMascota(int idMascota) { this.idMascota = idMascota; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public Dueno getDueno() { return dueno; }
    public void setDueno(Dueno dueno) { this.dueno = dueno; }

    public String getNombreDueno() { return dueno != null ? dueno.getNombre() : ""; }
    public double getCostoEstimado() { return calcularCostoConsulta(); }
}
