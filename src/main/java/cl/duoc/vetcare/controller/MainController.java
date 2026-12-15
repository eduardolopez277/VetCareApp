package cl.duoc.vetcare.controller;

import cl.duoc.vetcare.dao.MascotaDAOImpl;
import cl.duoc.vetcare.model.Mascota;
import cl.duoc.vetcare.repository.MascotaRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.SQLException;

public class MainController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, Integer> colId;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, String> colTipo;
    @FXML private TableColumn<Mascota, String> colDetalle;
    @FXML private TableColumn<Mascota, Integer> colEdad;
    @FXML private TableColumn<Mascota, Double> colPeso;
    @FXML private TableColumn<Mascota, String> colDueno;
    @FXML private TableColumn<Mascota, Double> colCosto;
    @FXML private Label lblEstado;
    @FXML private Label lblTotalIngresos;

    private final MascotaRepository repository = new MascotaRepository(new MascotaDAOImpl());
    private final ObservableList<Mascota> listaObservable = FXCollections.observableArrayList();
    private FilteredList<Mascota> listaFiltrada;

    @FXML
    public void initialize() {
        configurarColumnas();
        configurarFiltroTiempoReal();
        cargarDatos();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idMascota"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoMascota"));
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalleEspecifico"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoEstimado"));
    }

    private void configurarFiltroTiempoReal() {
        listaFiltrada = new FilteredList<>(listaObservable, p -> true);
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            listaFiltrada.setPredicate(m -> {
                if (newVal == null || newVal.isBlank()) return true;
                String filtro = newVal.toLowerCase();
                return m.getNombre().toLowerCase().contains(filtro)
                    || m.getTipoMascota().toLowerCase().contains(filtro)
                    || m.getNombreDueno().toLowerCase().contains(filtro);
            });
        });
        tablaMascotas.setItems(listaFiltrada);
    }

    public void cargarDatos() {
        try {
            listaObservable.setAll(repository.obtenerTodas());
            lblTotalIngresos.setText(String.format("Total Estimado Consultas: $%.0f", repository.calcularIngresosTotalesEstimados()));
            lblEstado.setText("Registros cargados: " + listaObservable.size());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar los datos: " + e.getMessage());
        }
    }

    @FXML
    private void handleNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void handleEditar() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione una mascota de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionada);
    }

    @FXML
    private void handleEliminar() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione una mascota para eliminar.");
            return;
        }
        try {
            if (repository.eliminar(seleccionada)) {
                cargarDatos();
                lblEstado.setText("Mascota eliminada correctamente.");
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
        }
    }

    @FXML
    private void handleVerProtocolo() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione una mascota para ver su protocolo polimórfico.");
            return;
        }
        mostrarAlerta(Alert.AlertType.INFORMATION, "Protocolo de Atención (" + seleccionada.getTipoMascota() + ")",
                seleccionada.obtenerProtocoloAtencion() + "\nCosto base: $" + seleccionada.calcularCostoConsulta()
                + "\nCosto con 10% dcto: $" + seleccionada.calcularCostoConsulta(10));
    }

    private void abrirFormulario(Mascota mascotaEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/vetcare/view/FormularioView.fxml"));
            Parent root = loader.load();
            FormularioController controller = loader.getController();
            controller.inicializarDatos(repository, mascotaEditar, this);

            Stage stage = new Stage();
            stage.setTitle(mascotaEditar == null ? "Nueva Mascota" : "Editar Mascota");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Interfaz", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
