/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librerialetraviva_cliente;

/**
 *
 * @author porto
 */

import javax.swing.*;
import java.awt.*;
        
        
public class LibreriaCliente extends JFrame{
        
    private JButton btnRegistro, btnConsulta, btnEdit, btnHistorial, btnSalir;
    
    public ClientWindows(){
        
        super("Ventana Principal");
        
        setSize(400,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        JLabel lblBienvenida = new JLabel("Bienvenido a la Libreria Digital ");
        lblBienvenida.setBounds(70, 20, 300, 25);
        add(lblBienvenida);
        
        btnRegistro = new JButton("Registrar Libro");
        btnRegistro.setBounds(120, 60, 150, 30);
        add(btnRegistro);

        btnConsulta = new JButton("Consultar Libro");
        btnConsulta.setBounds(120, 100, 150, 30);
        add(btnConsulta);

        btnEdit = new JButton("Editar o eliminar Libro");
        btnEdit.setBounds(120, 140, 150, 30);
        add(btnEdit);

        btnHistorial = new JButton("Historial de eventos");
        btnHistorial.setBounds(120, 180, 150, 30);
        add(btnHistorial);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(120, 230, 150, 30);
        add(btnSalir);
    }
}
