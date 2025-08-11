/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librerialetraviva_cliente;

/**
 *
 * @author Erick
 */
import com.mycompany.librerialetraviva_shared.Libro;
import java.awt.*;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class editLibroWindows extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private ClientController clientController = new ClientController();

    public editLibroWindows(JFrame owner) {
        super("Gestion de Libros");

        setLayout(new BorderLayout());

        setSize(900, 400);
        setLocationRelativeTo(owner);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"ID", "ISBN", "Título", "Autor", "Editorial", "Fecha Publicación", "Precio", "Stock", "Categoría", "Descripción"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar Lista");
        JButton btnCerrar = new JButton("Cerrar");

        btnEditar.addActionListener(e -> actualizarLibro());
        btnEliminar.addActionListener(e -> eliminarLibro());
        btnActualizar.addActionListener(e -> cargarDatos());
        btnCerrar.addActionListener(e -> dispose());

        buttonPanel.add(btnEditar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnCerrar);

        add(buttonPanel, BorderLayout.SOUTH);

        cargarDatos();
    }

    private void cargarDatos() {
        tableModel.setRowCount(0);
        try {
            List<Libro> libros = clientController.cargarDatos();
            for (Libro libro : libros) {
                tableModel.addRow(new Object[]{libro.getId_libro(), libro.getIsbn(), libro.getTitulo(), libro.getAutor(), libro.getEditorial(), libro.getFecha_publicacion(), libro.getPrecio(), libro.getStock(), libro.getCategoria(), libro.getDescripcion()});
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos del servidor.");
        }
    }

    private void actualizarLibro() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            Libro libroExistente = obtenerDatosFormulario(id);
            if (libroExistente != null) {
                try {
                    if (clientController.actualizarLibro(libroExistente)) {
                        JOptionPane.showMessageDialog(this, "Libro actualizado con exito.");
                        cargarDatos();
                    } else {
                        JOptionPane.showMessageDialog(this, "Error al actualizar libro.");
                    }
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Error de comunicacion con el servidor.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un libro para actualizar.");
        }
    }

    private void eliminarLibro() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            int confirm = JOptionPane.showConfirmDialog(this, "Seguro de eliminar libro?", "Confirme la eliminacion", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    if (clientController.eliminarLibro(id)) {
                        JOptionPane.showMessageDialog(this, "Libro eliminado con exito.");
                        cargarDatos();
                    } else {
                        JOptionPane.showMessageDialog(this, "Error al eliminar libro.");
                    }
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Error de comunicacion con el servidor.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un libro para eliminar.");
        }
    }

    private Libro obtenerDatosFormulario(Integer id) {
        JTextField isbnField = new JTextField();
        JTextField tituloField = new JTextField();
        JTextField autorField = new JTextField();
        JTextField editorialField = new JTextField();
        JTextField fechaField = new JTextField("YYYY-MM-DD");
        JTextField precioField = new JTextField();
        JTextField stockField = new JTextField();
        JTextField categoriaField = new JTextField();
        JTextField descripcionField = new JTextField();

        if (id != null) {
            isbnField.setText(tableModel.getValueAt(table.getSelectedRow(), 1).toString());
            tituloField.setText(tableModel.getValueAt(table.getSelectedRow(), 2).toString());
            autorField.setText(tableModel.getValueAt(table.getSelectedRow(), 3).toString());
            editorialField.setText(tableModel.getValueAt(table.getSelectedRow(), 4).toString());
            fechaField.setText(tableModel.getValueAt(table.getSelectedRow(), 5).toString());
            precioField.setText(tableModel.getValueAt(table.getSelectedRow(), 6).toString());
            stockField.setText(tableModel.getValueAt(table.getSelectedRow(), 7).toString());
            categoriaField.setText(tableModel.getValueAt(table.getSelectedRow(), 8).toString());
            descripcionField.setText(tableModel.getValueAt(table.getSelectedRow(), 9).toString());
        }

        Object[] message = {"ISBN:", isbnField, "Titulo:", tituloField, "Autor:", autorField, "Editorial:", editorialField, "Fecha de Publicacion (YYYY-MM-DD):", fechaField, "Precio:", precioField, "Stock:", stockField, "Categoria:", categoriaField, "Descripcion:", descripcionField};
        int option = JOptionPane.showConfirmDialog(this, message, "Editar Libro", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                return new Libro(id, isbnField.getText(), tituloField.getText(), autorField.getText(), editorialField.getText(), Date.valueOf(fechaField.getText()), Double.parseDouble(precioField.getText()), Integer.parseInt(stockField.getText()), categoriaField.getText(), descripcionField.getText()
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Formato incorrecto. Verifique la fecha y los números.");
            }
        }
        return null;
    }
}
