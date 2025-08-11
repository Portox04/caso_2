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
import java.awt.*;
import java.sql.Date;

public class addLibroWindows extends JFrame {

    private JTextField txtIsbn;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtEditorial;
    private JTextField txtFechaPublicacion;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtCategoria;
    private JTextField txtDescripcion;

    private ClientController clientController = new ClientController();

    public addLibroWindows(JFrame owner) {
        super("Agregar Libro");

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtIsbn = new JTextField(20);
        txtTitulo = new JTextField(20);
        txtAutor = new JTextField(20);
        txtEditorial = new JTextField(20);
        txtFechaPublicacion = new JTextField("YYYY-MM-DD", 20);
        txtPrecio = new JTextField(20);
        txtStock = new JTextField(20);
        txtCategoria = new JTextField(20);
        txtDescripcion = new JTextField(20);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("ISBN:"), gbc);
        gbc.gridx = 1;
        add(txtIsbn, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Titulo:"), gbc);
        gbc.gridx = 1;
        add(txtTitulo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Autor:"), gbc);
        gbc.gridx = 1;
        add(txtAutor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Editorial:"), gbc);
        gbc.gridx = 1;
        add(txtEditorial, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(new JLabel("Fecha de publicacion (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        add(txtFechaPublicacion, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        add(new JLabel("Precio:"), gbc);
        gbc.gridx = 1;
        add(txtPrecio, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        add(new JLabel("Stock:"), gbc);
        gbc.gridx = 1;
        add(txtStock, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        add(new JLabel("Categoria:"), gbc);
        gbc.gridx = 1;
        add(txtCategoria, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        add(new JLabel("Descripcion:"), gbc);
        gbc.gridx = 1;
        add(txtDescripcion, gbc);

        JPanel buttonPanel = new JPanel();
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardarLibro());
        btnCancelar.addActionListener(e -> dispose());

        buttonPanel.add(btnCancelar);
        buttonPanel.add(btnGuardar);

        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        add(buttonPanel, gbc);

        pack();
        setLocationRelativeTo(owner);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void guardarLibro() {
        try {
            Libro nuevoLibro = new Libro(
                    0,
                    txtIsbn.getText(),
                    txtTitulo.getText(),
                    txtAutor.getText(),
                    txtEditorial.getText(),
                    Date.valueOf(txtFechaPublicacion.getText()),
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtStock.getText()),
                    txtCategoria.getText(),
                    txtDescripcion.getText()
            );

            if (clientController.insertarLibro(nuevoLibro)) {
                JOptionPane.showMessageDialog(this, "Libro agregado con exito.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar libro.");
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha incorrecto. Use YYYY-MM-DD.");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error de comunicacion con el servidor.");
        }
    }
}
