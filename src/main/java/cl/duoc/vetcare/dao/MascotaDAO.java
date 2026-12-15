package cl.duoc.vetcare.dao;

import cl.duoc.vetcare.model.Dueno;
import cl.duoc.vetcare.model.Mascota;
import java.sql.SQLException;
import java.util.List;

public interface MascotaDAO {
    List<Mascota> listarTodas() throws SQLException;
    List<Dueno> listarDuenos() throws SQLException;
    boolean insertar(Mascota mascota) throws SQLException;
    boolean actualizar(Mascota mascota) throws SQLException;
    boolean eliminar(int idMascota) throws SQLException;
}
