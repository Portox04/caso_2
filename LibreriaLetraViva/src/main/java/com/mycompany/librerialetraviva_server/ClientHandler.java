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
            Libro libro = parseLibro(request.substring(15)); // Asume que la petición tiene el formato "INSERT_PERSONA:nombre,apellido,..."
            if (libroController.insertarLibro(libro)) {
                return "Libro insertado correctamente";
            } else {
                return "Error al insertar Libro";
            }
        } else if (request.startsWith("UPDATE_LIBRO")) {
            Libro libro = parseLibro(request.substring(15));
            if (libroController.actualizarPersona(libro)) {
                return "Libro actualizado correctamente";
            } else {
                return "Error al actualizar el libro";
            }
        } else if (request.startsWith("DELETE_LIBRO")) {
            int id = Integer.parseInt(request.substring(15)); // Asume que la petición tiene el formato "DELETE_PERSONA:id"
            if (libroController.eliminarLibro(id)) {
                return "Libro eliminado correctamente";
            } else {
                return "Error al eliminar el libro";
            }
        }
        return "Petición no reconocida";
    }

    private Libro parseLibro(String data) {
        String[] parts = data.split(",");
        try {
            return new Libro(Integer.parseInt(parts[0]), parts[1], parts[2], parts[3], parts[4], parts[5], Double.parseDouble(parts[6]), Integer.parseInt(parts[7]), parts[8], parts[9]);
        } catch (Exception e) {
            System.out.println("Error al parsear persona: " + e.getMessage());
            return null;
        }

    }

    private String libroToString(List<Libro> libro) {
        StringBuilder result = new StringBuilder();
        for (Libro libro : libros) {
            result.append(libro.getId()).append(",").append(libro.getNombre()).append(",").append(libro.getApellido()).append(",").append(persona.getFechaNacimiento()).append(",").append(persona.getDireccion()).append(",").append(persona.getTelefono()).append(";");
        }
        return result.toString();
    }
}
