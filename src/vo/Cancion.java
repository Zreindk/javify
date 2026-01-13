/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vo;

/**
 *
 * @author fjavi
 */
public class Cancion {

    private int identificador;
    private String nombre, linkCancion, imagen;

    private Artista artista;

    public Cancion() {

    }

    public Cancion(int id, String nombre, String linkCancion, String imagen, Artista artista) {
        this.identificador = id;
        this.nombre = nombre;
        this.linkCancion = linkCancion;
        this.artista = artista;
        this.imagen = imagen;
    }

    public int getIdentificador() {
        return this.identificador;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLinkCancion() {
        return this.linkCancion;
    }

    public void setLinkCancion(String linkCancion) {
        this.linkCancion = linkCancion;
    }

    public Artista getArtista() {
        return this.artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }
    
    public String getImagen(){
        return this.imagen;
    }
    
    public void setImagen(String imagen){
        this.imagen = imagen;
    }

}
