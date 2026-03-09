/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import Modelo.Libro;
import Config.Conexion;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author davmo
 */
public class LibroDao {
    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    
    public List<Libro> listar() {
           List<Libro> lista = new ArrayList<>();
           
        String sql = "SELECT * FROM libros";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Libro lib = new Libro();
                lib.setId(rs.getInt("id"));
                lib.setTitulo(rs.getString("titulo"));
                lib.setDescripcion(rs.getString("descripcion"));
                lib.setUrlImagen(rs.getString("url_imagen"));
                lista.add(lib);
            }
        } catch (Exception e) { e.printStackTrace(); }//--
        return lista;
    }
    
    public void agregar(Libro l) {
        String sql = "INSERT INTO libros(titulo, descripcion, url_imagen) VALUES(?,?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, l.getTitulo());
            ps.setString(2, l.getDescripcion());
            ps.setString(3, l.getUrlImagen());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }//---
    }
    
    public void eliminar(int id) {
        String sql = "DELETE FROM libros WHERE id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }//---
    }
    
    public Libro listarId(int id) {
        Libro lib = new Libro();
        String sql = "SELECT * FROM libros WHERE id=" + id;
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                lib.setId(rs.getInt("id"));
                lib.setTitulo(rs.getString("titulo"));
                lib.setDescripcion(rs.getString("descripcion"));
                lib.setUrlImagen(rs.getString("url_imagen"));
            }
        } catch (Exception e) { e.printStackTrace(); }//---
        return lib;
    }
    
    public void actualizar(Libro l) {
        String sql = "UPDATE libros SET titulo=?, descripcion=?, url_imagen=? WHERE id=?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, l.getTitulo());
            ps.setString(2, l.getDescripcion());
            ps.setString(3, l.getUrlImagen());
            ps.setInt(4, l.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }//---
    }
}//R......
