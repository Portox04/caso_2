/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librerialetraviva_server;

/**
 *
 * @author porto
 */
import com.mycompany.librerialetraviva_shared.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    public List<Libro> obtenerLibros() {
        List<Libro> personas = new ArrayList<>();
        String query = "SELECT id_libro,isbn, titulo, autor,editorial, fecha_publicacion, precio, stock, categoria, descripcion FROM libro";
        try (Connection conn = Conexion.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                personas.add(new Libro(
                        rs.getInt("id_libro"),
                        rs.getNString("isbn"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("editorial"),
                        rs.getDate("fecha_publicacion"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"),
                        rs.getString("categoria"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return personas;
    }

    public boolean insertarPersona(Libro libro) {
        String query = "INSERT INTO persona (id_libro,isbn, titulo, autor,editorial, fecha_publicacion, precio, stock, categoria, descripcion) VALUES (?, ?, ?, ?, ?,?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, libro.getId_libro());
            pstmt.setString(2, libro.getIsbn());
            pstmt.setString(3, libro.getTitulo());
            pstmt.setString(4, libro.getAutor());
            pstmt.setString(5, libro.getEditorial());
            try {
                pstmt.setDate(6, libro.getFecha_publicacion());
            } catch (IllegalArgumentException e) {
                System.out.println("Error en el formato de la fecha: " + libro.getFecha_publicacion());
                return false;
            }
            pstmt.setDouble(7, libro.getPrecio());
            pstmt.setInt(8, libro.getStock());
            pstmt.setString(9, libro.getCategoria());
            pstmt.setString(10, libro.getDescripcion());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizarLibro(Libro libro) {
        String query = "UPDATE libro SET isbn = ?, titulo = ?, autor = ?, editorial = ?, fecha_publicacion = ? , precio = ?, stock = ?, categoria = ?, descripcion = ?  WHERE id_libro = ?";
        try (Connection conn = Conexion.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, libro.getIsbn());
            pstmt.setString(2, libro.getTitulo());
            pstmt.setString(3, libro.getAutor());
            pstmt.setString(4, libro.getEditorial());
            pstmt.setDate(5, libro.getFecha_publicacion());
            pstmt.setDouble(6, libro.getPrecio());
            pstmt.setInt(7, libro.getStock());
            pstmt.setString(8, libro.getCategoria());
            pstmt.setString(9, libro.getDescripcion());
            pstmt.setInt(10, libro.getId_libro());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarLibro(int id) {
        String query = "DELETE FROM libro WHERE id_libro = ?";
        try (Connection conn = Conexion.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
