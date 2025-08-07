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
import java.util.List;

public class LibroController {
    private LibroDAO libroDAO = new LibroDAO();
    
    public List<Libro> obtenerLibros(){
        return libroDAO.obtenerLibros();
    }
    
    public boolean insertarLibro(Libro libro){
        return libroDAO.insertarPersona(libro);
    }
    
    public boolean actualizarPersona(Libro libro){
        return libroDAO.actualizarLibro(libro);
    }
    
    public boolean eliminarLibro(int id){
        return libroDAO.eliminarLibro(id);
    }
}
