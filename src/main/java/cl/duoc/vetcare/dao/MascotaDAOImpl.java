package cl.duoc.vetcare.dao;

import cl.duoc.vetcare.config.ConexionDB;
import cl.duoc.vetcare.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAOImpl implements MascotaDAO {

    @Override
    public List<Mascota> listarTodas() throws SQLException {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT m.*, d.rut, d.nombre AS nombre_dueno, d.telefono " +
                     "FROM mascotas m INNER JOIN duenos d ON m.id_dueno = d.id_dueno";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Dueno d = new Dueno(
                    rs.getInt("id_dueno"),
                    rs.getString("rut"),
                    rs.getString("nombre_dueno"),
                    rs.getString("telefono")
                );
                String tipo = rs.getString("tipo_mascota");
                Mascota m;
                if ("PERRO".equals(tipo)) {
                    m = new Perro(rs.getInt("id_mascota"), rs.getString("nombre"),
                            rs.getInt("edad"), rs.getDouble("peso"), d, rs.getString("detalle_especifico"));
                } else {
                    m = new Gato(rs.getInt("id_mascota"), rs.getString("nombre"),
                            rs.getInt("edad"), rs.getDouble("peso"), d, rs.getString("detalle_especifico"));
                }
                lista.add(m);
            }
        }
        return lista;
    }

    @Override
    public List<Dueno> listarDuenos() throws SQLException {
        List<Dueno> duenos = new ArrayList<>();
        String sql = "SELECT * FROM duenos";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                duenos.add(new Dueno(rs.getInt("id_dueno"), rs.getString("rut"),
                        rs.getString("nombre"), rs.getString("telefono")));
            }
        }
        return duenos;
    }

    @Override
    public boolean insertar(Mascota m) throws SQLException {
        String sql = "INSERT INTO mascotas (nombre, edad, peso, tipo_mascota, detalle_especifico, id_dueno) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setInt(2, m.getEdad());
            ps.setDouble(3, m.getPeso());
            ps.setString(4, m.getTipoMascota());
            ps.setString(5, m.getDetalleEspecifico());
            ps.setInt(6, m.getDueno().getIdDueno());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(Mascota m) throws SQLException {
        String sql = "UPDATE mascotas SET nombre=?, edad=?, peso=?, tipo_mascota=?, detalle_especifico=?, id_dueno=? WHERE id_mascota=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setInt(2, m.getEdad());
            ps.setDouble(3, m.getPeso());
            ps.setString(4, m.getTipoMascota());
            ps.setString(5, m.getDetalleEspecifico());
            ps.setInt(6, m.getDueno().getIdDueno());
            ps.setInt(7, m.getIdMascota());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int idMascota) throws SQLException {
        String sql = "DELETE FROM mascotas WHERE id_mascota=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMascota);
            return ps.executeUpdate() > 0;
        }
    }
}
