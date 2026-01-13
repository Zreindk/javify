/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vo;

/**
 *
 * @author fjavi
 */
public class Estilo {
    
    private int identificador;
    private String nombre, imagen, descripcion;
    
    public Estilo(){
        
    }
    
    public Estilo(int id, String nombre, String imagen, String descripcion) {
        this.identificador = id;
        this.nombre = nombre;
        this.imagen = imagen;
        this.descripcion = descripcion;
    }
    
    public int getIdentificador(){
        return this.identificador;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getNombre(){
        return this.nombre;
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

    public void setIdentificador(int id) {
       this.identificador = id;
    }
    
}
