package cl.duoc.vetcare.repository;

import cl.duoc.vetcare.dao.MascotaDAO;
import cl.duoc.vetcare.model.Dueno;
import cl.duoc.vetcare.model.Mascota;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MascotaRepository {
    private final MascotaDAO dao;
    private final List<Mascota> cacheMascotas;

    public MascotaRepository(MascotaDAO dao) {
        this.dao = dao;
        this.cacheMascotas = new ArrayList<>();
    }

    public List<Mascota> obtenerTodas() throws SQLException {
        cacheMascotas.clear();
        cacheMascotas.addAll(dao.listarTodas());
        return new ArrayList<>(cacheMascotas);
    }

    public List<Dueno> obtenerDuenos() throws SQLException {
        return dao.listarDuenos();
    }

    public boolean guardar(Mascota m) throws SQLException {
        boolean ok = (m.getIdMascota() == 0) ? dao.insertar(m) : dao.actualizar(m);
        if (ok) obtenerTodas();
        return ok;
    }

    public boolean eliminar(Mascota m) throws SQLException {
        boolean ok = dao.eliminar(m.getIdMascota());
        if (ok) cacheMascotas.remove(m);
        return ok;
    }

    public double calcularIngresosTotalesEstimados() {
        double total = 0;
        for (Mascota m : cacheMascotas) {
            total += m.calcularCostoConsulta();
        }
        return total;
    }
}
