/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vo;

/**
 *
 * @author fjavi
 */
public class Artista {

    private int identificador;
    private String nombre, imagen, imagenFondo, descripcion;   
    private Estilo estilo;
    
    public Artista(){
        
    }
    
    public Artista(int id, String nombre, String imagen, String imagenFondo, String descripcion, Estilo estilo){
        this.identificador = id;
        this.nombre = nombre;
        this.imagen = imagen;
        this.imagenFondo = imagenFondo;
        this.descripcion = descripcion;
        this.estilo = estilo;
    }
    
    public int getIdentificador(){
        return this.identificador;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getImagenFondo(){
        return this.imagenFondo;
    }
    
    public void setImagenFondo(String imagenFondo){
        this.imagenFondo = imagenFondo;
    }
    
    public String getImagen(){
        return this.imagen;
    }
    
    public void setImagen(String imagen){
        this.imagen = imagen;
    }
    
    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public Estilo getEstilo(){
        return this.estilo;
    }
    
    public void setEstilo(Estilo estilo){
        this.estilo = estilo;
    }

}
