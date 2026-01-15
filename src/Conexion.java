

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import vo.Artista;
import vo.Cancion;
import vo.Estilo;

/**
 *
 * @author fjavier
 */
public class Conexion {

    private Connection conexion;

    /**
     * Constructor que nos permite conectarnos directamente a nuestra BBDD
     */
    public Conexion() {
        conectar();
    }

    /**
     * Método para establecer la conexión con el servidor
     */
    public void conectar() {

        try {
            // 192.168.1.31
            // "jdbc:mysql://sql.freedb.tech:3306/freedb_prueba_dam_fj?user=freedb_fjavierodrigo_prueba&password=%25vMuAN*rA@Evy2F";
            // "jdbc:mysql://10.11.199.64:3306/musica_db?user=root&password=mysql_123"
            conexion = DriverManager.getConnection("jdbc:mysql://sql.freedb.tech:3306/freedb_prueba_dam_fj?user=freedb_fjavierodrigo_prueba&password=%25vMuAN*rA@Evy2F");

        } catch (SQLException ex) {
            System.err.println("Error al conectar: " + ex);
        }

    }

    /**
     * Utilizamos este método para devolver el estilo asociado a un nombre
     *
     * @param nombre
     * @return
     */
    public Estilo devolverEstilo(String nombre) {

        Estilo estilo = new Estilo();
        String consulta = "select * from estilos where nombre = '%s'";
        consulta = String.format(consulta, nombre);
        try {
            // Creamos un objeto de tipo sentencia (Statement)
            Statement sentencia = conexion.createStatement();

            // Ejecutamos la consulta y la guardamos dentro de un ResultSet
            ResultSet resultados = sentencia.executeQuery(consulta);
            while (resultados.next()) {
                estilo.setNombre(resultados.getString("nombre"));
                estilo.setDescripcion(resultados.getString("descripcion"));
                estilo.setImagen(resultados.getString("imagen"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return estilo;

    }

    /**
     * Utilizamos este método para devolver el estilo asociado a un
     * identificador
     *
     * @param id
     * @return
     */
    public Estilo devolverEstiloPorId(int id) {

        Estilo estilo = new Estilo();
        String consulta = "select * from estilos where id = %s";
        consulta = String.format(consulta, id);
        try {
            // Creamos un objeto de tipo sentencia (Statement)
            Statement sentencia = conexion.createStatement();

            // Ejecutamos la consulta y la guardamos dentro de un ResultSet
            ResultSet resultados = sentencia.executeQuery(consulta);
            while (resultados.next()) {
                estilo.setIdentificador(resultados.getInt("id"));
                estilo.setNombre(resultados.getString("nombre"));
                estilo.setDescripcion(resultados.getString("descripcion"));
                estilo.setImagen(resultados.getString("imagen"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return estilo;

    }

    /**
     * Utilizamos este método para devolver el artista asociado a un
     * nombre
     *
     * @param nombre
     * @return
     */
    public Artista devolverArtistaPorNombre(String nombre) {

        Artista artista = new Artista();
        String consulta = "select * from grupos_artistas where nombre = '%s'";
        consulta = String.format(consulta, nombre);
        try {
            // Creamos un objeto de tipo sentencia (Statement)
            Statement sentencia = conexion.createStatement();

            // Ejecutamos la consulta y la guardamos dentro de un ResultSet
            ResultSet resultados = sentencia.executeQuery(consulta);
            while (resultados.next()) {
                artista.setNombre(resultados.getString("nombre"));
                artista.setDescripcion(resultados.getString("descripcion"));
                artista.setImagen(resultados.getString("imagen"));
                artista.setImagenFondo(resultados.getString("imagen_fondo"));
                Estilo estilo = devolverEstiloPorId(resultados.getInt("estilo_id"));
                artista.setEstilo(estilo);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return artista;

    }

    
    /**
     * Utilizamos este método para devolver la canción asociado a un
     * nombre de artista
     *
     * @param nombreArtista
     * @return
     */
    public Cancion obtenerCancion(String nombreArtista) {
        Cancion cancion = new Cancion();
        Artista artista = new Artista();
        String consulta = "select c.nombre,\n" +
                            "c.imagen as imagen_can,\n" +
                            "c.link_cancion\n" +
                            "from cancion c \n" +
                            "join grupos_artistas ga on\n" +
                            "c.grupo_artista_id = ga.id \n" +
                            "where ga.nombre = '%s';";
        consulta = String.format(consulta, nombreArtista);
        try {
            // Creamos un objeto de tipo sentencia (Statement)
            Statement sentencia = conexion.createStatement();

            // Ejecutamos la consulta y la guardamos dentro de un ResultSet
            ResultSet resultados = sentencia.executeQuery(consulta);
            while (resultados.next()) {
                cancion.setNombre(resultados.getString("nombre"));
                artista = devolverArtistaPorNombre(nombreArtista);
                cancion.setLinkCancion(resultados.getString("link_cancion"));
                cancion.setArtista(artista);
                cancion.setImagen(resultados.getString("imagen_can"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cancion;
    }
}
