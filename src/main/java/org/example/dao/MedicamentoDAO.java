package org.example.dao;

import org.example.db.Conexion;
import org.example.modelo.Medicamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla "medicamento".
 */
public class MedicamentoDAO {

    /** Devuelve todos los medicamentos ordenados por id. */
    public List<Medicamento> listar() throws SQLException {
        String sql = "SELECT id, nombre, principio_activo, uso, forma, vencimiento "
                + "FROM medicamento ORDER BY id";
        List<Medicamento> lista = new ArrayList<>();

        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Medicamento(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("principio_activo"),
                        rs.getString("uso"),
                        rs.getString("forma"),
                        rs.getDate("vencimiento").toLocalDate()
                ));
            }
        }
        return lista;
    }

    /** Inserta un medicamento nuevo. */
    public void agregar(Medicamento m) throws SQLException {
        // TODO: Implementar INSERT con PreparedStatement (seguir el patrón de listar()):
        //  INSERT INTO medicamento (nombre, principio_activo, uso, forma, vencimiento) VALUES (?, ?, ?, ?, ?)
        //  - Para la fecha usar ps.setDate(5, java.sql.Date.valueOf(m.getVencimiento())).
        //  - El id lo genera la base (SERIAL); no se envía.
    }

    /** Actualiza un medicamento existente identificado por su id. */
    public void modificar(Medicamento m) throws SQLException {
        // TODO: Implementar UPDATE con PreparedStatement:
        //  UPDATE medicamento SET nombre=?, principio_activo=?, uso=?, forma=?, vencimiento=? WHERE id=?
        //  - Usar m.getId() en el WHERE.
        //  - Opcional: si executeUpdate() devuelve 0, lanzar una excepción (no existe el id).
    }

    /** Elimina el medicamento con el id indicado. */
    public void eliminar(int id) throws SQLException {
        // TODO: Implementar DELETE con PreparedStatement:
        //  DELETE FROM medicamento WHERE id=?
    }
}
