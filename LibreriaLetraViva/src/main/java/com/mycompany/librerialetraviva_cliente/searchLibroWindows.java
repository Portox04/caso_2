/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librerialetraviva_cliente;

/**
 *
 * @author porto
 */
import com.mycompany.librerialetraviva_shared.Libro;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class searchLibroWindows extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private ClientController clientController = new ClientController();

    public searchLibroWindows(JFrame owner) {
        super("Consultar Libros");

        setLayout(new BorderLayout());
        String[] columnNames = {"ID", "ISBN", "Título", "Autor", "Editorial", "Fecha", "Precio", "Stock", "Categoría", "Descripción"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JButton btnRecargar = new JButton("Recargar");
        add(btnRecargar, BorderLayout.SOUTH);

        btnRecargar.addActionListener(e -> cargarLibros());
        cargarLibros();

        setSize(900, 400);
        setLocationRelativeTo(owner);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void cargarLibros() {
        try {
            List<Libro> libros = clientController.cargarDatos();
            tableModel.setRowCount(0);
            for (Libro l : libros) {
                tableModel.addRow(new Object[]{l.getId_libro(),l.getIsbn(),l.getTitulo(),l.getAutor(),l.getEditorial(), l.getFecha_publicacion(),l.getPrecio(),l.getStock(),l.getCategoria(),l.getDescripcion()});
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al obtener libros del servidor.");
        }
    }
}
