package cl.duoc.vetcare.controller;

import cl.duoc.vetcare.model.*;
import cl.duoc.vetcare.repository.MascotaRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.sql.SQLException;

public class FormularioController {
    @FXML private Label lblTitulo;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtDetalle;
    @FXML private TextField txtEdad;
    @FXML private TextField txtPeso;
    @FXML private ComboBox<Dueno> cmbDueno;

    private MascotaRepository repository;
    private Mascota mascotaActual;
    private MainController mainController;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("PERRO", "GATO");
    }

    public void inicializarDatos(MascotaRepository repo, Mascota mascota, MainController mainCtrl) {
        this.repository = repo;
        this.mascotaActual = mascota;
        this.mainController = mainCtrl;

        try {
            cmbDueno.getItems().setAll(repository.obtenerDuenos());
        } catch (SQLException e) {
            mostrarError("Error cargando dueños: " + e.getMessage());
        }

        if (mascota != null) {
            lblTitulo.setText("Editar Mascota #" + mascota.getIdMascota());
            txtNombre.setText(mascota.getNombre());
            cmbTipo.setValue(mascota.getTipoMascota());
            txtDetalle.setText(mascota.getDetalleEspecifico());
            txtEdad.setText(String.valueOf(mascota.getEdad()));
            txtPeso.setText(String.valueOf(mascota.getPeso()));
            cmbDueno.getItems().stream()
                .filter(d -> d.getIdDueno() == mascota.getDueno().getIdDueno())
                .findFirst().ifPresent(cmbDueno::setValue);
        }
    }

    @FXML
    private void handleGuardar() {
        if (txtNombre.getText() == null || txtNombre.getText().isBlank()) {
            mostrarError("El nombre de la mascota es obligatorio.");
            return;
        }
        if (txtNombre.getText().trim().length() < 2) {
            mostrarError("El nombre de la mascota debe tener al menos 2 caracteres.");
            return;
        }
        if (cmbTipo.getValue() == null) {
            mostrarError("Debe seleccionar una especie (PERRO o GATO).");
            return;
        }
        if (txtDetalle.getText() == null || txtDetalle.getText().isBlank()) {
            mostrarError("Debe ingresar la raza (para perro) o estilo de vida (para gato).");
            return;
        }
        if (cmbDueno.getValue() == null) {
            mostrarError("Debe seleccionar un dueño responsable.");
            return;
        }

        int edad;
        double peso;
        try {
            edad = Integer.parseInt(txtEdad.getText().trim());
            if (edad < 0 || edad > 40) {
                mostrarError("La edad debe estar entre 0 y 40 años.");
                return;
            }
        } catch (NumberFormatException e) {
            mostrarError("La edad debe ser un número entero válido.");
            return;
        }

        try {
            peso = Double.parseDouble(txtPeso.getText().trim());
            if (peso <= 0 || peso > 150) {
                mostrarError("El peso debe ser un número positivo mayor a 0.");
                return;
            }
        } catch (NumberFormatException e) {
            mostrarError("El peso debe ser un número decimal válido (ej: 12.5).");
            return;
        }

        int id = (mascotaActual != null) ? mascotaActual.getIdMascota() : 0;
        Mascota nueva;
        if ("PERRO".equals(cmbTipo.getValue())) {
            nueva = new Perro(id, txtNombre.getText().trim(), edad, peso, cmbDueno.getValue(), txtDetalle.getText().trim());
        } else {
            nueva = new Gato(id, txtNombre.getText().trim(), edad, peso, cmbDueno.getValue(), txtDetalle.getText().trim());
        }

        try {
            if (repository.guardar(nueva)) {
                mainController.cargarDatos();
                cerrarVentana();
            }
        } catch (SQLException e) {
            mostrarError("Error de base de datos al guardar: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }

    private void mostrarError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validación de Formulario");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
