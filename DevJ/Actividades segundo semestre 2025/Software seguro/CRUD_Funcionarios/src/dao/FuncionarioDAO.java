package dao;

import modelo.Funcionario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public void insertar(Funcionario f) {
        String sql = "INSERT INTO funcionarios (nombres, apellidos, direccion, telefono, id_tipo_identificacion, numero_identificacion, id_estado_civil, sexo, fecha_nacimiento) VALUES (?, ?, ?, ?, 1, ?, 1, 'M', '2000-01-01')";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getNombres());
            ps.setString(2, f.getApellidos());
            ps.setString(3, f.getDireccion());
            ps.setString(4, f.getTelefono());
            ps.setString(5, f.getNumeroIdentificacion());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT id_funcionario, nombres, apellidos, direccion, telefono, numero_identificacion FROM funcionarios";
        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setDireccion(rs.getString("direccion"));
                f.setTelefono(rs.getString("telefono"));
                f.setNumeroIdentificacion(rs.getString("numero_identificacion"));
                lista.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM funcionarios WHERE id_funcionario = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

    public void actualizar(Funcionario f) {
        String sql = "UPDATE funcionarios SET nombres=?, apellidos=?, direccion=?, telefono=?, numero_identificacion=? WHERE id_funcionario=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getNombres());
            ps.setString(2, f.getApellidos());
            ps.setString(3, f.getDireccion());
            ps.setString(4, f.getTelefono());
            ps.setString(5, f.getNumeroIdentificacion());
            ps.setInt(6, f.getIdFuncionario());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }
}
