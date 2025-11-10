package vista;

import dao.FuncionarioDAO;
import modelo.Funcionario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FrmFuncionarios extends JFrame {
    private JPanel panelMain;
    private JTextField txtId;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JTextField txtNumeroIdentificacion;
    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnListar;
    private JTable tablaFuncionarios;


    private FuncionarioDAO dao = new FuncionarioDAO();

    public FrmFuncionarios() {
        setTitle("Gestión de Funcionarios");
        setContentPane(panelMain);
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Funcionario f = new Funcionario();
                f.setNombres(txtNombres.getText());
                f.setApellidos(txtApellidos.getText());
                f.setDireccion(txtDireccion.getText());
                f.setTelefono(txtTelefono.getText());
                f.setNumeroIdentificacion(txtNumeroIdentificacion.getText());
                dao.insertar(f);
                JOptionPane.showMessageDialog(null, "Funcionario agregado correctamente");
                limpiarCampos();
                listar();
            }
        });

        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Seleccione un funcionario de la tabla");
                    return;
                }
                Funcionario f = new Funcionario();
                f.setIdFuncionario(Integer.parseInt(txtId.getText()));
                f.setNombres(txtNombres.getText());
                f.setApellidos(txtApellidos.getText());
                f.setDireccion(txtDireccion.getText());
                f.setTelefono(txtTelefono.getText());
                f.setNumeroIdentificacion(txtNumeroIdentificacion.getText());
                dao.actualizar(f);
                JOptionPane.showMessageDialog(null, "Funcionario actualizado");
                limpiarCampos();
                listar();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Seleccione un funcionario para eliminar");
                    return;
                }
                int id = Integer.parseInt(txtId.getText());
                dao.eliminar(id);
                JOptionPane.showMessageDialog(null, "Funcionario eliminado");
                limpiarCampos();
                listar();
            }
        });

        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listar();
            }
        });

        tablaFuncionarios.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaFuncionarios.getSelectedRow();
            if (fila != -1) {
                txtId.setText(tablaFuncionarios.getValueAt(fila, 0).toString());
                txtNombres.setText(tablaFuncionarios.getValueAt(fila, 1).toString());
                txtApellidos.setText(tablaFuncionarios.getValueAt(fila, 2).toString());
                txtDireccion.setText(tablaFuncionarios.getValueAt(fila, 3).toString());
                txtTelefono.setText(tablaFuncionarios.getValueAt(fila, 4).toString());
                txtNumeroIdentificacion.setText(tablaFuncionarios.getValueAt(fila, 5).toString());
            }
        });
    }

    private void listar() {
        List<Funcionario> lista = dao.listar();
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Dirección");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Numero Identificacion");

        for (Funcionario f : lista) {
            modelo.addRow(new Object[]{
                    f.getIdFuncionario(),
                    f.getNombres(),
                    f.getApellidos(),
                    f.getDireccion(),
                    f.getTelefono(),
                    f.getNumeroIdentificacion()
            });
        }
        tablaFuncionarios.setModel(modelo);
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtNumeroIdentificacion.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmFuncionarios().setVisible(true));
    }
}
