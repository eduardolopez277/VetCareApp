package cl.duoc.vetcare.model;

public class Perro extends Mascota {
    private String raza;

    public Perro(int idMascota, String nombre, int edad, double peso, Dueno dueno, String raza) {
        super(idMascota, nombre, edad, peso, dueno);
        this.raza = raza;
    }

    @Override
    public double calcularCostoConsulta() {
        return 15000 + (getPeso() > 20 ? 5000 : 2000);
    }

    @Override
    public String obtenerProtocoloAtencion() {
        return "Control canino general, revisión dental y vacunas anuales (Raza: " + raza + ").";
    }

    @Override
    public String getTipoMascota() { return "PERRO"; }

    @Override
    public String getDetalleEspecifico() { return raza; }

    public void setRaza(String raza) { this.raza = raza; }
}
