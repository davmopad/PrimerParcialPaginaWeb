/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author davmo
 */
public class Libro {
    private int id;
    private String titulo;
    private String descripcion;
    private String urlImagen;

    public Libro() {
    }
    
    public Libro(int id, String titulo, String descripcion, String urlImagen) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.urlImagen = urlImagen;
    }
    
    public int getId() {
        return id; }
    public void setId(int id) {
        this.id = id; }

    public String getTitulo() {
        return titulo; }
    public void setTitulo(String titulo) {
        this.titulo = titulo; }

    public String getDescripcion() {
        return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion; }

    public String getUrlImagen() {
        return urlImagen; }
    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen; }
    
    //R......
}
