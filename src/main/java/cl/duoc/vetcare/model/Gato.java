package cl.duoc.vetcare.model;

public class Gato extends Mascota {
    private String estiloVida;

    public Gato(int idMascota, String nombre, int edad, double peso, Dueno dueno, String estiloVida) {
        super(idMascota, nombre, edad, peso, dueno);
        this.estiloVida = estiloVida;
    }

    @Override
    public double calcularCostoConsulta() {
        return 18000 + (getEdad() > 7 ? 4000 : 0);
    }

    @Override
    public String obtenerProtocoloAtencion() {
        return "Protocolo manejo libre de estrés felino (" + estiloVida + ").";
    }

    @Override
    public String getTipoMascota() { return "GATO"; }

    @Override
    public String getDetalleEspecifico() { return estiloVida; }

    public void setEstiloVida(String estiloVida) { this.estiloVida = estiloVida; }
}
