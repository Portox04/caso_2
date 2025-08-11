/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librerialetraviva_cliente;

import com.mycompany.librerialetraviva_shared.Libro;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Erick
 */
public class ClientController {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    public List<Libro> cargarDatos() throws IOException {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT); PrintWriter out = new PrintWriter(socket.getOutputStream(), true); BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out.println("GET_LIBRO");
            String response = in.readLine();
            return parseLibros(response);
        }
    }

    public boolean insertarLibro(Libro libro) throws IOException {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT); PrintWriter out = new PrintWriter(socket.getOutputStream(), true); BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out.println("INSERT_LIBRO:" + libroToString(libro));
            String response = in.readLine();
            if (response == null) {
                System.err.println("No hubo respuesta del servidor.");
                return false;
            }
            return response.equals("Libro insertado correctamente");
        }
    }

    public boolean actualizarLibro(Libro libro) throws IOException {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT); PrintWriter out = new PrintWriter(socket.getOutputStream(), true); BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out.println("UPDATE_LIBRO:" + libroToString(libro));
            String response = in.readLine();
            return response.equals("Libro actualizado correctamente");
        }
    }

    public boolean eliminarLibro(int id) throws IOException {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT); PrintWriter out = new PrintWriter(socket.getOutputStream(), true); BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out.println("DELETE_LIBRO:" + id);
            String response = in.readLine();
            if (response == null) {
                System.err.println("No hubo respuesta del servidor para DELETE_LIBRO:" + id);
                return false;
            }
            return response.equals("Libro eliminado correctamente");
        }
    }

    private List<Libro> parseLibros(String data) {
        List<Libro> libros = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            return libros;
        }
        String[] personaStrings = data.split(";");
        for (String personaString : personaStrings) {
            String[] parts = personaString.split(",");
            if (parts.length == 10) {
                libros.add(new Libro(Integer.parseInt(parts[0]), parts[1], parts[2], parts[3], parts[4], Date.valueOf(parts[5]), Double.parseDouble(parts[6]), Integer.parseInt(parts[7]), parts[8], parts[9]));
            }
        }
        return libros;
    }

    private String libroToString(Libro libro) {
        return libro.getId_libro() + "," + libro.getIsbn() + "," + libro.getTitulo() + "," + libro.getAutor() + "," + libro.getEditorial() + ","+ libro.getFecha_publicacion() + "," + libro.getPrecio() + "," + libro.getStock() + "," + libro.getCategoria() + "," + libro.getDescripcion();
    }

}
