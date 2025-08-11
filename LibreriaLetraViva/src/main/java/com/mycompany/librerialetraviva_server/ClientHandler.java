/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librerialetraviva_server;

/**
 *
 * @author porto
 */
import java.io.*;
import java.net.Socket;
import java.util.List;
import com.mycompany.librerialetraviva_shared.Libro;

public class ClientHandler extends Thread {

    private Socket clientSocket;
    private LibroController libroController = new LibroController();

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try (PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true); BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("El cliente solicito" + inputLine);
                String response = processRequest(inputLine);
                out.println(response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private String processRequest(String request) {
        if (request.startsWith("GET_LIBRO")) {
            List<Libro> libro = libroController.obtenerLibros();
            return libroToString(libro);
        } else if (request.startsWith("INSERT_LIBRO")) {
            Libro libro = parseLibro(request.substring("INSERT_LIBRO:".length()));
            if (libroController.insertarLibro(libro)) {
                return "Libro insertado correctamente";
            } else {
                return "Error al insertar Libro";
            }
        } else if (request.startsWith("UPDATE_LIBRO")) {
            Libro libro = parseLibro(request.substring("UPDATE_LIBRO:".length()));
            if (libroController.actualizarPersona(libro)) {
                return "Libro actualizado correctamente";
            } else {
                return "Error al actualizar el libro";
            }
        } else if (request.startsWith("DELETE_LIBRO")) {
            try {
                String[] parts = request.split(":");
                int id = Integer.parseInt(parts[1].trim());
                if (libroController.eliminarLibro(id)) {
                    return "Libro eliminado correctamente";
                } else {
                    return "Error al eliminar el libro";
                }
            } catch (NumberFormatException e) {
                return "Error al procesar la eliminacion";
            }
        }
        return "Peticion no reconocida";
    }

    private Libro parseLibro(String data) {
        String[] parts = data.split(",");
        try {
            return new Libro(
                    Integer.parseInt(parts[0].trim()), parts[1].trim(), parts[2].trim(), parts[3].trim(), parts[4].trim(), java.sql.Date.valueOf(parts[5].trim()), Double.parseDouble(parts[6].trim()), Integer.parseInt(parts[7].trim()), parts[8].trim(), parts[9].trim()
            );
        } catch (Exception e) {
            System.out.println("Error al parsear libro: " + e.getMessage());
            return null;
        }
    }

    private String libroToString(List<Libro> listaLibros) {
        StringBuilder result = new StringBuilder();
        for (Libro libros : listaLibros) {
            result.append(libros.getId_libro()).append(",").append(libros.getIsbn()).append(",").append(libros.getTitulo()).append(",").append(libros.getAutor()).append(",").append(libros.getEditorial()).append(",").append(libros.getFecha_publicacion()).append(",").append(libros.getPrecio()).append(",").append(libros.getStock()).append(",").append(libros.getCategoria()).append(",").append(libros.getDescripcion()).append(";");
        }
        return result.toString();
    }
}
